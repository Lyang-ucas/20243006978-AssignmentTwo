package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {
    public static final String EXTRA_SCORE = "score";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // On a short screen the six colours and the button need more space.
        if (getResources().getConfiguration().screenHeightDp < 760) {
            setContentView(R.layout.activity_player_small);
        } else {
            setContentView(R.layout.activity_player);
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        leaderboardInstance = Leaderboard.getInstance();

        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score, finalScore));
    }

    public void onclickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            et_playername.setError(getString(R.string.name_needed));
            et_playername.requestFocus();
            return;
        }

        int selected = rg_avatar.getCheckedRadioButtonId();
        if (selected == View.NO_ID) {
            Toast.makeText(this, R.string.colour_needed, Toast.LENGTH_SHORT).show();
            return;
        }

        int avatar = R.drawable.img_grey_mole;
        if (selected == R.id.rb_blue) {
            avatar = R.drawable.img_blue_mole;
        } else if (selected == R.id.rb_orange) {
            avatar = R.drawable.img_orange_mole;
        } else if (selected == R.id.rb_green) {
            avatar = R.drawable.img_green_mole;
        } else if (selected == R.id.rb_purple) {
            avatar = R.drawable.img_purple_mole;
        } else if (selected == R.id.rb_pink) {
            avatar = R.drawable.img_pink_mole;
        }

        view.setEnabled(false);
        Player player = new Player(name, AppCompatResources.getDrawable(this, avatar), finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
        // Back from the leaderboard should go straight to the menu.
        finish();
    }
}

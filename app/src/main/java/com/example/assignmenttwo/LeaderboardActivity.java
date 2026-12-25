package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        int[] avatarIds = {
                R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3, R.id.iv_leaderboard_avatar4,
                R.id.iv_leaderboard_avatar5
        };
        int[] nameIds = {
                R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3, R.id.tv_leaderboard_name4,
                R.id.tv_leaderboard_name5
        };
        int[] scoreIds = {
                R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3, R.id.tv_leaderboard_score4,
                R.id.tv_leaderboard_score5
        };

        // The remaining rows are blank until more games have been played.
        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            ImageView avatar = findViewById(avatarIds[i]);
            TextView name = findViewById(nameIds[i]);
            TextView score = findViewById(scoreIds[i]);

            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(getString(R.string.player_scored, player.getPlayerName()));
            score.setText(String.valueOf(player.getPlayerScore()));
        }
    }
}

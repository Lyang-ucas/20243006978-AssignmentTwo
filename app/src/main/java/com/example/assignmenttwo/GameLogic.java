package com.example.assignmenttwo;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000;

    private int currentScore;
    private int currentMoleIndex = -1;
    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private Runnable moleRunnable;
    private final Random random = new Random();
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning;
    private final Context context;

    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreText,
                     TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;

        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);
            mole.getImageView().setOnClickListener(v -> {
                if (isGameRunning && mole.isVisible() && mole.getIndex() == currentMoleIndex) {
                    currentScore++;
                    hideMole();
                    updateScoreText();
                }
            });
        }
    }

    public void startGame() {
        currentScore = 0;
        updateScoreText();
        isGameRunning = true;
        startMoleLoop();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }

                // Pick a different hole so the change is easy to see.
                int next;
                do {
                    next = random.nextInt(moles.size());
                } while (next == currentMoleIndex);

                hideMole();
                showMole(next);
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex != -1 && moles.get(currentMoleIndex).isVisible()) {
            moles.get(currentMoleIndex).setVisible(false);
        }
    }

    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score, currentScore));
    }

    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
    }
}

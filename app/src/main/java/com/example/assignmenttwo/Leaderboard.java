package com.example.assignmenttwo;

import java.util.ArrayList;

public class Leaderboard {
    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer) {
        // For equal scores the earlier game stays ahead.
        int position = 0;
        while (position < leaderboard.size() &&
                leaderboard.get(position).getPlayerScore() >= newPlayer.getPlayerScore()) {
            position++;
        }

        leaderboard.add(position, newPlayer);
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(MAX_LEADERBOARD_SIZE);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }
}

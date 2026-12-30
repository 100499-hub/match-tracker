package MatchTracker;

import java.util.ArrayList;

public class Player {
    private String name;
    private ArrayList<Match> matches;

    public Player(String name) {
        this.name = name;
        matches = new ArrayList<>();
    }

    public void addMatch(Match match) {
        matches.add(match);
    }

    public void printHistory() {
        if (matches.size() == 0) {
            System.out.println("No matches yet");
        } else {
            System.out.println("Match history for " + name);
            for (Match match : matches) {
                System.out.println(match);
            }
        }
    }

    public void printStats() {
        System.out.println("Wins: " + countWins());
        System.out.println("Win rate: " + String.format("%.2f", getWinRate()) + "%");
        System.out.println("Average KDA: " + String.format("%.2f", avgKDA()));
        System.out.println("Best KDA: " + String.format("%.2f", bestKDA()));
        Match best = bestMatch();
        if (best != null) {
            System.out.println("Best match: " + best);
        }
    }

    public double getWinRate() {
        if (matches.size() == 0) {
            return 0;
        } else {
            return ((double) countWins() / matches.size()) * 100;
        }

    }

    public int countWins() {
        int count = 0;
        for (Match match : matches) {
            if (match.isWin()) {
                count++;
            }
        }
        return count;
    }

    public double avgKDA() {
        double kdaSum = 0;

        if (matches.size() == 0) {
            return 0;
        } else {
            for (Match match : matches) {
                kdaSum += match.getKda();
            }
            return kdaSum / matches.size();
        }

    }

    public double bestKDA() {

        if (matches.size() == 0) {
            return 0;
        }

        else {
            double bestKda = matches.getFirst().getKda();
            for (Match match : matches) {
                if (match.getKda() > bestKda) {
                    bestKda = match.getKda();
                }
            }
            return bestKda;
        }
    }

    public Match bestMatch() {
        if (matches.size() == 0) {
            return null;
        } else {
            double finder = bestKDA();
            Match best = matches.getFirst();
            for (Match match : matches) {
                if (finder == match.getKda()) {
                    best = match;
                }
            }
            return best;
        }
    }
}
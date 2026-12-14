
import java.util.*;

class Leaderboard {

    public static void main(String[] args) {

        String[] players = { "Ravi", "arun", "Kumar", "Bala" };
        int[] scores = { 90, 95, 90, 95 };

        Integer[] index = { 0, 1, 2, 3 };

        Arrays.sort(index, (a, b) -> {

            if (scores[a] != scores[b]) {
                return scores[b] - scores[a];
            }

            return players[a].compareToIgnoreCase(players[b]);
        });

        for (int i : index) {
            System.out.println(players[i] + " " + scores[i]);
        }
    }
}


import java.util.Arrays;

public class array2{

    public static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must match");
        }

        Integer[] indices = new Integer[players.length];

        for (int i = 0; i < indices.length; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) -> {

            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }

            return players[a].compareToIgnoreCase(players[b]);
        });

        String[] temp = new String[players.length];

        for (int i = 0; i < indices.length; i++) {
            temp[i] = players[indices[i]];
        }

        System.arraycopy(temp, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"Hari", "ajay", "John", "ANAND"};
        int[] scores = {90, 95, 90, 95};

        rankPlayers(players, scores);

        System.out.println(Arrays.toString(players));
        System.out.println(Arrays.toString(scores));
    }
}

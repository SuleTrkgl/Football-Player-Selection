import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GreedyAlgorithm {

    public static Player[] selectPlayers(List<List<Player>> playersByPosition, int budget) {
        List<Player> allPlayers = new ArrayList<>();
        Map<String, Integer> positionIndexes = new LinkedHashMap<>();

        for (int i = 0; i < playersByPosition.size(); i++) {
            List<Player> players = playersByPosition.get(i);
            allPlayers.addAll(players);

            if (!players.isEmpty()) {
                positionIndexes.put(players.get(0).getPosition(), i);
            }
        }

        allPlayers.sort(Comparator
                .comparingDouble((Player player) ->
                        (double) player.getRating() / player.getPrice())
                .reversed());

        Player[] selection = new Player[playersByPosition.size()];
        int remainingBudget = budget;

        for (Player player : allPlayers) {
            int positionIndex = positionIndexes.get(player.getPosition());

            if (selection[positionIndex] == null && player.getPrice() <= remainingBudget) {
                selection[positionIndex] = player;
                remainingBudget -= player.getPrice();
            }
        }

        return selection;
    }
}

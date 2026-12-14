import java.util.Arrays;
import java.util.List;

public class DynamicProgramming {

    public static Player[] selectPlayers(List<List<Player>> playersByPosition, int budget) {
        int numberOfPositions = playersByPosition.size();
        int[][] bestRating = new int[numberOfPositions + 1][budget + 1];
        int[][] chosenPlayer = new int[numberOfPositions + 1][budget + 1];

        for (int i = 1; i <= numberOfPositions; i++) {
            Arrays.fill(chosenPlayer[i], -1);

            
            for (int money = 0; money <= budget; money++) {
                bestRating[i][money] = bestRating[i - 1][money];
            }

            
            List<Player> candidates = playersByPosition.get(i - 1);
            for (int playerIndex = 0; playerIndex < candidates.size(); playerIndex++) {
                Player player = candidates.get(playerIndex);

                for (int money = player.getPrice(); money <= budget; money++) {
                    int ratingWithPlayer =
                            bestRating[i - 1][money - player.getPrice()] + player.getRating();

                    if (ratingWithPlayer > bestRating[i][money]) {
                        bestRating[i][money] = ratingWithPlayer;
                        chosenPlayer[i][money] = playerIndex;
                    }
                }
            }
        }

        
        Player[] selection = new Player[numberOfPositions];
        int remainingBudget = budget;

        for (int i = numberOfPositions; i >= 1; i--) {
            int playerIndex = chosenPlayer[i][remainingBudget];

            if (playerIndex != -1) {
                Player player = playersByPosition.get(i - 1).get(playerIndex);
                selection[i - 1] = player;
                remainingBudget -= player.getPrice();
            }
        }

        return selection;
    }
}

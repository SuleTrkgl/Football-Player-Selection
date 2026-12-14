import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class QualityPlayerSelection {

    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "input.csv";

        try {
            Map<String, List<Player>> allPlayers =
                    PlayerDataReader.readPlayers(fileName);

            Scanner scanner = new Scanner(System.in);
            System.out.println("File is read.");

            System.out.print("Enter the amount to spend (X): ");
            int budget = scanner.nextInt();

            System.out.print("Enter the number of positions (N): ");
            int numberOfPositions = scanner.nextInt();

            System.out.print("Enter the number of players per position (K): ");
            int playersPerPosition = scanner.nextInt();

            if (budget < 0 || numberOfPositions <= 0 || playersPerPosition <= 0) {
                System.out.println("Please enter valid positive values.");
                return;
            }

            if (numberOfPositions > allPlayers.size()) {
                System.out.println("There are not enough positions in the file.");
                return;
            }

            List<List<Player>> consideredPlayers = new ArrayList<>();
            int positionCount = 0;

            for (List<Player> players : allPlayers.values()) {
                if (positionCount == numberOfPositions) {
                    break;
                }

                int limit = Math.min(playersPerPosition, players.size());
                consideredPlayers.add(new ArrayList<>(players.subList(0, limit)));
                positionCount++;
            }

            long dpStart = System.nanoTime();
            Player[] dpSelection =
                    DynamicProgramming.selectPlayers(consideredPlayers, budget);
            long dpTime = System.nanoTime() - dpStart;

            long greedyStart = System.nanoTime();
            Player[] greedySelection =
                    GreedyAlgorithm.selectPlayers(consideredPlayers, budget);
            long greedyTime = System.nanoTime() - greedyStart;

            printResult("DP results:", dpSelection, dpTime);
            printResult("Greedy results:", greedySelection, greedyTime);

        } catch (IOException exception) {
            System.out.println("Could not read input file: " + exception.getMessage());
        }
    }

    private static void printResult(String title, Player[] selection, long elapsedNanos) {
        int totalRating = 0;
        int totalPrice = 0;

        System.out.println();
        System.out.println(title);

        for (Player player : selection) {
            if (player != null) {
                totalRating += player.getRating();
                totalPrice += player.getPrice();
            }
        }

        System.out.println("Total ratings: " + totalRating);
        System.out.println("Total cost: " + totalPrice);
        System.out.printf("Running time: %.3f ms%n", elapsedNanos / 1_000_000.0);
        System.out.println("Players:");

        for (int i = 0; i < selection.length; i++) {
            if (selection[i] == null) {
                System.out.println((i + 1) + "-No player selected");
            } else {
                System.out.println((i + 1) + "-" + selection[i].getName());
            }
        }
    }
}

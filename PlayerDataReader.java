import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PlayerDataReader {

    public static Map<String, List<Player>> readPlayers(String fileName) throws IOException {
        Map<String, List<Player>> playersByPosition = new LinkedHashMap<>();

        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(fileName), StandardCharsets.UTF_8)) {

            String line = reader.readLine();
            int lineNumber = 1;

            if (line == null) {
                throw new IOException("Input file is empty.");
            }

            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] fields = line.split(",", -1);
                if (fields.length < 4) {
                    throw new IOException("Invalid CSV row at line " + lineNumber);
                }

                String name = fields[0].trim();
                String position = fields[1].trim();

                try {
                    int rating = Integer.parseInt(fields[2].trim());
                    int price = Integer.parseInt(fields[3].trim());

                    if (rating < 0 || price <= 0) {
                        throw new IOException("Rating must be non-negative and price positive at line "
                                + lineNumber);
                    }

                    Player player = new Player(name, position, rating, price);
                    playersByPosition
                            .computeIfAbsent(position, key -> new ArrayList<>())
                            .add(player);
                } catch (NumberFormatException exception) {
                    throw new IOException("Invalid rating or price at line " + lineNumber);
                }
            }
        }

        if (playersByPosition.isEmpty()) {
            throw new IOException("No players were found.");
        }

        return playersByPosition;
    }
}

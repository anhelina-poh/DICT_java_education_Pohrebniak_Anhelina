package RockPaperScissors;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@SuppressWarnings("all")
public class Rating {
    private final String fileName;
    private final Map<String, Integer> ratings;

    public Rating(String fileName) {
        this.fileName = fileName;
        this.ratings = new HashMap<>();
        loadRatings();
    }

    private void loadRatings() {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("\\s+");
                    if (parts.length >= 2) {
                        try {
                            String name = parts[0];
                            int score = Integer.parseInt(parts[1]);
                            ratings.put(name, score);
                        } catch (NumberFormatException ignored) {
                        }
                    }
                }
            }
        } catch (FileNotFoundException ignored) {
        }
    }

    public int getScore(String playerName) {
        return ratings.getOrDefault(playerName, 0);
    }
}
package com.quiz.smartquizweb;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LeaderboardService {

    private static final String FILE_NAME = "leaderboard.txt";
    private static final String DATE_FILE = "leaderboard-date.txt";

    // Automatically reset leaderboard when a new day begins
    private void resetIfNewDay() {

        String today = LocalDate.now().toString();

        try {
            Path datePath = Path.of(DATE_FILE);
            Path leaderboardPath = Path.of(FILE_NAME);

            String savedDate = "";

            if (Files.exists(datePath)) {
                savedDate = Files.readString(datePath).trim();
            }

            if (!today.equals(savedDate)) {

                // Clear previous leaderboard records
                Files.writeString(
                        leaderboardPath,
                        "",
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING
                );

                // Save today's date
                Files.writeString(
                        datePath,
                        today,
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING
                );

                System.out.println("New day! Leaderboard reset.");
            }

        } catch (IOException e) {
            System.out.println("Leaderboard reset error: " + e.getMessage());
        }
    }

    // Save player score
    public void saveScore(String name, int score, int total) {

        resetIfNewDay();

        double percentage = (score * 100.0) / total;

        String dateTime = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")
        );

        String record = name.replace("|", " ")
                + "|" + score
                + "|" + total
                + "|" + String.format(
                        java.util.Locale.US, "%.2f", percentage)
                + "|" + dateTime
                + System.lineSeparator();

        try {
            Files.writeString(
                    Path.of(FILE_NAME),
                    record,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

            System.out.println("Score saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving score: " + e.getMessage());
        }
    }

    // Read leaderboard records
    public List<String[]> getLeaderboard() {

        resetIfNewDay();

        List<String[]> records = new ArrayList<>();

        try {
            Path path = Path.of(FILE_NAME);

            if (Files.exists(path)) {

                List<String> lines = Files.readAllLines(path);

                for (String line : lines) {

                    String[] data = line.split("\\|");

                    if (data.length == 5) {
                        records.add(data);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading leaderboard: " + e.getMessage());
        }

        // Sort by score and percentage
        records.sort(
                Comparator
                        .<String[], Integer>comparing(
                                record -> Integer.parseInt(record[1])
                        )
                        .reversed()
                        .thenComparing(
                                record -> Double.parseDouble(record[3]),
                                Comparator.reverseOrder()
                        )
        );

        return records;
    }
}
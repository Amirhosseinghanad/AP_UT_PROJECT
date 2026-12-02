package storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileScoreStorage implements HighScoreStorage {
    private final Path path;

    public FileScoreStorage() {
        this("storage/score");
    }

    public FileScoreStorage(String filePath) {
        this.path = Paths.get(filePath);
    }

    public int loadHighScore() {
        if (!Files.exists(path)) {
            return 0;
        }
        try {
            String text = Files.readString(path, StandardCharsets.UTF_8).trim();
            return text.isEmpty() ? 0 : Integer.parseInt(text);
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    public void saveHighScore(int score) {
        int currentBest = loadHighScore();
        if (score <= currentBest) {
            return;
        }
        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            Files.writeString(path, Integer.toString(score), StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
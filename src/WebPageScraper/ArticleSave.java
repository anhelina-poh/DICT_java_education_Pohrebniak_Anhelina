package WebPageScraper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class ArticleSave {
    public List<String> saveArticles(List<Article> articles, String basePath) {
        List<String> savedFiles = new ArrayList<>();
        File directory = new File(basePath);
        if (!directory.exists() && !directory.mkdirs()) {
            System.out.printf("Failed to create directory: %s%n", basePath);
            return savedFiles;
        }

        for (Article article : articles) {
            String fileName = article.getFileName();
            File file = new File(directory, fileName);
            try (FileOutputStream fos = new FileOutputStream(file)) {
                fos.write(article.getContent().getBytes(StandardCharsets.UTF_8));
                savedFiles.add(fileName);
            } catch (IOException e) {
                System.out.printf("Error saving article: %s%n", fileName);
            }
        }
        return savedFiles;
    }
}

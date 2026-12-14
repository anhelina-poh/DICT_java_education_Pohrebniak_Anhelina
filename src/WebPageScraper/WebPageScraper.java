package WebPageScraper;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class WebPageScraper {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.printf("%s", "Input the URL: > ");
            String url = scanner.nextLine().trim();

            NatureParser parser = new NatureParser();
            ArticleSave saver = new ArticleSave();

            List<Article> articles = parser.parse(url, "News");
            List<String> savedFiles = saver.saveArticles(articles, ".");
            System.out.printf("Saved articles: %s%n", savedFiles);
        } catch (IOException e) {
            System.out.printf("Error accessing URL: %s%n", e.getMessage());
        }
    }
}
package WebPageScraper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class WebPageScraper {
    private final NatureParser natureParser;

    public WebPageScraper() {
        this.natureParser = new NatureParser();
    }

    public void processMultiplePages(int numberOfPages, String articleType) {
        for (int page = 1; page <= numberOfPages; page++) {
            String dirPath = "Page_" + page;
            File directory = new File(dirPath);
            if (!directory.exists() && !directory.mkdirs()) {
                System.out.printf("Failed to create directory: %s%n", dirPath);
                continue;
            }

            String url = "https://www.nature.com/nature/articles?sort=PubDate&year=2023&page=" + page;
            try {
                List<Article> articles = natureParser.parse(url, articleType);
                ArticleSave.saveArticles(articles, dirPath);
                System.out.printf("Page %d: saved %d article(s) to %s%n", page, articles.size(), dirPath);
            } catch (IOException e) {
                System.out.printf("Error processing page %d: %s%n", page, e.getMessage());
            }
        }
        System.out.printf("Saved all articles%n");
    }

    public static void main(String[] args) {
        WebPageScraper scraper = new WebPageScraper();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.printf("%s", "Input the number of pages: > ");
            int numberOfPages = Integer.parseInt(scanner.nextLine().trim());

            System.out.printf("%s", "Input the article type: > ");
            String articleType = scanner.nextLine().trim();

            if (numberOfPages <= 0) {
                System.out.printf("Number of pages must be positive.%n");
            } else {
                scraper.processMultiplePages(numberOfPages, articleType);
            }
        } catch (NumberFormatException e) {
            System.out.printf("Invalid number format.%n");
        }
    }
}
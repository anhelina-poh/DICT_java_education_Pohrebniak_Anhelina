package WebPageScraper;

import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.io.IOException;
import java.util.Scanner;

public class WebPageScraper {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.printf("%s", "Input the URL: > ");
            String url = scanner.nextLine().trim();

            if (!url.contains("imdb.com") || !url.contains("/title/")) {
                System.out.printf("Invalid movie page!%n");
                return;
            }

            Connection connection = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/125.0.0.0 Safari/537.36")
                    .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
                    .header("Accept-Language", "en-US,en;q=0.5")
                    .ignoreHttpErrors(true);
            Document doc = connection.get();

            Element metaDescription = doc.select("meta[name=description], meta[property=og:description]").first();
            String title = doc.title().replace(" - IMDb", "").trim();

            if (metaDescription == null || metaDescription.attr("content").isEmpty() || title.isEmpty()) {
                System.out.printf("Invalid movie page!%n");
                return;
            }

            System.out.printf("%s%n", title);
            System.out.printf("%s%n", metaDescription.attr("content"));
        } catch (IOException e) {
            System.out.printf("Invalid movie page!%n");
        }
    }
}
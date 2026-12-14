package WebPageScraper;

import org.jsoup.Connection;
import org.jsoup.Jsoup;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class WebPageScraper {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.printf("%s", "Input the URL: > ");
            String url = scanner.nextLine().trim();

            Connection.Response response = Jsoup.connect(url)
                    .header("Accept-Language", "en-US,en;q=0.5")
                    .ignoreHttpErrors(true)
                    .execute();

            int statusCode = response.statusCode();
            if (statusCode != 200) {
                System.out.printf("The URL returned %d!%n", statusCode);
                return;
            }

            try (FileOutputStream fos = new FileOutputStream("source.html")) {
                fos.write(response.bodyAsBytes());
            }

            System.out.printf("Content saved.%n");
        } catch (IOException e) {
            System.out.printf("Error accessing URL: %s%n", e.getMessage());
        }
    }
}
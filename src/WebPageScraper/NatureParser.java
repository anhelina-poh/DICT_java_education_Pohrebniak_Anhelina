package WebPageScraper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class NatureParser {
    public List<Article> parse(String url, String articleType) throws IOException {
        List<Article> articles = new ArrayList<>();
        Document doc = Jsoup.connect(url)
                .header("Accept-Language", "en-US,en;q=0.5")
                .get();

        Elements articleElements = doc.select("article");
        for (Element articleElement : articleElements) {
            Element typeSpan = articleElement.select("span[data-test=article.type]").first();
            if (typeSpan != null && typeSpan.text().trim().equalsIgnoreCase(articleType.trim())) {
                Element linkElement = articleElement.select("a[data-track-action=view article]").first();
                if (linkElement != null) {
                    String articleUrl = linkElement.attr("href");
                    if (!articleUrl.startsWith("http")) {
                        articleUrl = "https://www.nature.com" + articleUrl;
                    }
                    try {
                        Article article = parseArticle(articleUrl);
                        if (article != null) {
                            articles.add(article);
                        }
                    } catch (IOException e) {
                        System.out.printf("Error parsing article: %s%n", articleUrl);
                    }
                }
            }
        }
        return articles;
    }

    private Article parseArticle(String url) throws IOException {
        Document doc = Jsoup.connect(url)
                .header("Accept-Language", "en-US,en;q=0.5")
                .get();

        Element heading = doc.select("h1.c-article-title, h1").first();
        String title = (heading != null) ? heading.text() : doc.title().replace(" | Nature", "");

        Element body = doc.select("div[class*=body], div.c-article-body, div.c-article-section__content").first();
        if (body == null) {
            body = doc.select("article").first();
        }

        if (body != null) {
            String content = body.text().trim();
            if (!content.isEmpty()) {
                return Article.of(title, content);
            }
        }
        return null;
    }
}
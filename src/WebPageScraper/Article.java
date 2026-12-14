package WebPageScraper;

public record Article(String content, String fileName) {
    public static Article of(String title, String content) {
        return new Article(content.trim(), generateFileName(title));
    }

    private static String generateFileName(String title) {
        String cleanTitle = title.trim()
                .replaceAll("[^a-zA-Z0-9\\s]", "")
                .replaceAll("\\s+", "_");
        return cleanTitle + ".txt";
    }

    public String getContent() {
        return content;
    }

    public String getFileName() {
        return fileName;
    }
}
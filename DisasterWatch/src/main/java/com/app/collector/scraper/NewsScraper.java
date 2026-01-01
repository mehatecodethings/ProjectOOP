package main.java.com.app.collector.scraper;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class NewsScraper extends AbstractNewsScraper {

    // =========================
    // TITLE
    // =========================
    @Override
    protected String extractTitle(Document doc) {

        // VnExpress / Vietnamnet đều dùng h1
        Element h1 = doc.selectFirst("h1");
        if (h1 != null) {
            return h1.text().trim();
        }

        return "";
    }

    @Override
    protected String extractContent(Document doc) {

        StringBuilder content = new StringBuilder();

        // --------
        // 1. Vietnamnet
        // --------
        Elements vnParas = doc.select("div.maincontent p");
        if (!vnParas.isEmpty()) {
            for (Element p : vnParas) {
                String text = p.text().trim();
                if (!text.isEmpty()) {
                    content.append(text).append("\n");
                }
            }
            return content.toString().trim();
        }

        // --------
        // 2. VnExpress (old logic)
        // --------
        Elements articleParas = doc.select("article p");
        if (!articleParas.isEmpty()) {
            for (Element p : articleParas) {
                String text = p.text().trim();
                if (!text.isEmpty()) {
                    content.append(text).append("\n");
                }
            }
            return content.toString().trim();
        }

        return "";
    }

    @Override
    protected String extractTime(Document doc) {

        // 1. Meta time (most stable)
        String metaTime = doc.select("meta[itemprop=datePublished]").attr("content");
        if (!metaTime.isEmpty()) {
            return metaTime.trim();
        }

        // 2. Vietnamnet visible time
        Element vnTime = doc.selectFirst("span.time");
        if (vnTime != null) {
            return vnTime.text().trim();
        }

        // 3. VnExpress fallback
        Element veTime = doc.selectFirst("span.date");
        if (veTime != null) {
            return veTime.text().trim();
        }

        return "";
    }
}

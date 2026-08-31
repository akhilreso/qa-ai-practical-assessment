package com.ttn.seoTest;


import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class MetaTagParser {

    /**
     * Extract meta, OG, and Twitter tags from document.head
     */
    public static MetaTagData extractMetaTags(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String headHtml = (String) js.executeScript("return document.head.outerHTML;");
        Document doc = Jsoup.parse(headHtml);

        MetaTagData data = new MetaTagData();

        // Title
        Element titleEl = doc.selectFirst("title");
        if (titleEl != null) {
            data.setTitle(titleEl.text().trim());
        }

        // Meta description
        Element descEl = doc.selectFirst("meta[name=description]");
        if (descEl != null) {
            data.setMetaDescription(descEl.attr("content").trim());
        }

        // Canonical
        Element canonicalEl = doc.selectFirst("link[rel=canonical]");
        if (canonicalEl != null) {
            data.setCanonical(canonicalEl.attr("href").trim());
        }

        // OpenGraph: property="og:*"
        Elements ogElements = doc.select("meta[property^=og:]");
        ogElements.forEach(el -> {
            String property = el.attr("property").trim(); // e.g. og:title
            String content = el.attr("content").trim();
            if (!property.isEmpty()) {
                data.getOgTags().put(property, content);
            }
        });

        // Twitter: name="twitter:*"
        Elements twElements = doc.select("meta[name^=twitter:]");
        twElements.forEach(el -> {
            String name = el.attr("name").trim(); // e.g. twitter:title
            String content = el.attr("content").trim();
            if (!name.isEmpty()) {
                data.getTwitterTags().put(name, content);
            }
        });

        return data;
    }
}


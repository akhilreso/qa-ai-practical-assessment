package com.ttn.seoTest;
import java.util.HashMap;
import java.util.Map;

public class MetaTagData {

    private String title;
    private String metaDescription;
    private String canonical;

    private Map<String, String> ogTags = new HashMap<>();
    private Map<String, String> twitterTags = new HashMap<>();

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMetaDescription() {
        return metaDescription;
    }

    public void setMetaDescription(String metaDescription) {
        this.metaDescription = metaDescription;
    }

    public String getCanonical() {
        return canonical;
    }

    public void setCanonical(String canonical) {
        this.canonical = canonical;
    }

    public Map<String, String> getOgTags() {
        return ogTags;
    }

    public void setOgTags(Map<String, String> ogTags) {
        this.ogTags = ogTags;
    }

    public Map<String, String> getTwitterTags() {
        return twitterTags;
    }

    public void setTwitterTags(Map<String, String> twitterTags) {
        this.twitterTags = twitterTags;
    }

    @Override
    public String toString() {
        return "MetaTagData{" +
                "title='" + title + '\'' +
                ", metaDescription='" + metaDescription + '\'' +
                ", canonical='" + canonical + '\'' +
                ", ogTags=" + ogTags +
                ", twitterTags=" + twitterTags +
                '}';
    }
}

package com.ttn.seoTest;

import org.testng.asserts.SoftAssert;

public class MetaTagValidator {

	public static void validateBasicMeta(MetaTagData data, String currentUrl, SoftAssert softAssert) {
		// Title
		
		System.out.println("[SEO] URL: " + currentUrl);
        System.out.println("[SEO] title: " + data.getTitle());
        System.out.println("[SEO] meta[name=description]: " + data.getMetaDescription());
        System.out.println("[SEO] og:image: " + data.getOgTags());
        System.out.println("[SEO] twitter:title: " + data.getTwitterTags());
		softAssert.assertNotNull(data.getTitle(), "Title tag missing");
		if (data.getTitle() != null) {
			softAssert.assertTrue(data.getTitle().trim().length() > 0, "Title is empty");
			softAssert.assertTrue(data.getTitle().length() <= 120,
					"Title length seems too long: " + data.getTitle().length());
		}

		// Meta description
		softAssert.assertNotNull(data.getMetaDescription(), "Meta description missing");
		if (data.getMetaDescription() != null) {
			int len = data.getMetaDescription().length();
			softAssert.assertTrue(len >= 50,
					"Meta description too short (len=" + len + "): " + data.getMetaDescription());
			softAssert.assertTrue(len <= 200, "Meta description too long (len=" + len + ")");
		}

		// Canonical
		softAssert.assertNotNull(data.getCanonical(), "Canonical link tag missing");
		if (data.getCanonical() != null) {
			softAssert.assertTrue(data.getCanonical().startsWith("http"),
					"Canonical is not absolute URL: " + data.getCanonical());
			// optional: canonical ~ current URL (depending on your routing)
			// softAssert.assertTrue(currentUrl.startsWith(data.getCanonical().replaceAll("/$",
			// "")),
			// "Canonical does not match current URL. Canonical: " + data.getCanonical() +
			// ", URL: " + currentUrl);
		}
	}

	public static void validateOpenGraph(MetaTagData data, String currentUrl, SoftAssert softAssert) {
		// Required OG tags
		assertNonEmptyOg(data, "og:title", softAssert);
		assertNonEmptyOg(data, "og:description", softAssert);
		assertNonEmptyOg(data, "og:type", softAssert);
		assertNonEmptyOg(data, "og:url", softAssert);
		assertNonEmptyOg(data, "og:image", softAssert);
		assertNonEmptyOg(data, "og:site_name", softAssert);

		String ogUrl = data.getOgTags().get("og:url");
		if (ogUrl != null) {
			softAssert.assertTrue(ogUrl.startsWith("http"), "og:url must be absolute: " + ogUrl);
			// Optionally match with currentUrl
			// softAssert.assertTrue(currentUrl.startsWith(ogUrl.replaceAll("/$", "")),
			// "og:url does not resemble current URL. og:url=" + ogUrl + ", URL=" +
			// currentUrl);
		}

		String ogImage = data.getOgTags().get("og:image");
		if (ogImage != null) {
			softAssert.assertTrue(ogImage.startsWith("https://"), "og:image should be https: " + ogImage);
		}
	}

	private static void assertNonEmptyOg(MetaTagData data, String key, SoftAssert softAssert) {
		String value = data.getOgTags().get(key);
		softAssert.assertNotNull(value, key + " missing");
		if (value != null) {
			softAssert.assertTrue(value.trim().length() > 0, key + " is empty");
		}
	}

	public static void validateTwitter(MetaTagData data, SoftAssert softAssert) {
		assertNonEmptyTwitter(data, "twitter:card", softAssert);
		assertNonEmptyTwitter(data, "twitter:title", softAssert);
		assertNonEmptyTwitter(data, "twitter:description", softAssert);
		assertNonEmptyTwitter(data, "twitter:image", softAssert);

		String twitterCard = data.getTwitterTags().get("twitter:card");
		if (twitterCard != null) {
			softAssert.assertTrue(twitterCard.equals("summary") || twitterCard.equals("summary_large_image"),
					"Unexpected twitter:card value: " + twitterCard);
		}

		// OG/Twitter sync (soft check)
		String ogTitle = data.getOgTags().get("og:title");
		String twTitle = data.getTwitterTags().get("twitter:title");
		if (ogTitle != null && twTitle != null) {
			softAssert.assertTrue(twTitle.contains(ogTitle) || ogTitle.contains(twTitle),
					"twitter:title and og:title differ too much. og=" + ogTitle + ", twitter=" + twTitle);
		}
	}

	private static void assertNonEmptyTwitter(MetaTagData data, String key, SoftAssert softAssert) {
		String value = data.getTwitterTags().get(key);
		softAssert.assertNotNull(value, key + " missing");
		if (value != null) {
			softAssert.assertTrue(value.trim().length() > 0, key + " is empty");
		}
	}
}

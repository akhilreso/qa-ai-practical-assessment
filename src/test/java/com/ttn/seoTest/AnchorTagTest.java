package com.ttn.seoTest;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.pageObjects.SeoPageLoader;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AnchorTagTest extends BaseLib { // extend your base test with WebDriver

	// Generic alts that are not a real label
	private static final Set<String> GENERIC_ALTS = new HashSet<>(Arrays.asList("Image", "Channel Logo", "Logo", ""));

	@Test
	public void TC_SEO_ANCHOR_001_ValidateAllContentCardsHaveAnchorTags() {
		SeoPageLoader loader = new SeoPageLoader(getActiveDriver());
		loader.load("https://uat-lit-web.tapi.videoready.tv/watch/tv-guide"); // or whichever env
		try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		Document doc = loader.getDocument();
		SoftAssert softAssert = new SoftAssert();

		Elements anchors = doc.select("a[href]");
		System.out.println("[SEO] Total anchors found = " + anchors.size());

		for (Element a : anchors) {
			String href = a.attr("href").trim();

			// Basic href checks for all anchors
			boolean hrefPresent = !href.isEmpty();
			boolean hrefNotHash = !href.equals("#");

			softAssert.assertTrue(hrefPresent, "Href must not be empty. Anchor: " + a.outerHtml());

			softAssert.assertTrue(hrefNotHash, "Href must not be '#'. Anchor: " + a.outerHtml());

			// Focus SEO rule on content anchors only
			if (!isContentAnchor(href)) {
				continue; // skip terms/privacy/footer etc.
			}

			String label = getAnchorLabel(a);
			boolean hasLabel = !label.isEmpty();

			softAssert.assertTrue(hasLabel, "Anchor should contain visible or accessible text in its card context. "
					+ "Href: " + href + " | derivedLabel='" + label + "' " + "| HTML=" + a.outerHtml());
		}

		softAssert.assertAll();
	}

	/**
	 * Define which anchors are "content" anchors for SEO validation.
	 */
	private boolean isContentAnchor(String href) {
		if (href.startsWith("http")) {
			// external: social links, etc. skip from "must have label" rule if you want
			return false;
		}

		return href.startsWith("/watch/live-channel") || href.startsWith("/watch/catchup")
				|| href.startsWith("/watch/on-demand") || href.startsWith("/watch/tv-guide");
	}

	/**
	 * Try to derive a human-facing label for the anchor: 1. Its own text 2.
	 * aria-label / title 3. img alt inside <a> 4. Any non-generic img alt within
	 * the surrounding "card" container 5. Any text inside the card container
	 */
	private String getAnchorLabel(Element anchor) {
		// 1) Direct text inside anchor
		String txt = anchor.text().trim();
		if (!txt.isEmpty())
			return txt;

		// 2) aria-label / title
		String aria = anchor.attr("aria-label").trim();
		if (!aria.isEmpty())
			return aria;

		String title = anchor.attr("title").trim();
		if (!title.isEmpty())
			return title;

		// 3) Image alt inside anchor
		for (Element img : anchor.select("img[alt]")) {
			String alt = img.attr("alt").trim();
			if (!alt.isEmpty() && !GENERIC_ALTS.contains(alt)) {
				return alt;
			}
		}

		// 4) & 5) Look at the surrounding "card" container.
		Element card = findCardContainer(anchor);
		if (card != null) {
			// A) image alt in card
			for (Element img : card.select("img[alt]")) {
				String alt = img.attr("alt").trim();
				if (!alt.isEmpty() && !GENERIC_ALTS.contains(alt)) {
					return alt;
				}
			}

			// B) any short text in card (e.g. channel name / title)
			String cardText = card.text().trim();
			if (!cardText.isEmpty()) {
				// If it's huge, you could trim to first few words
				if (cardText.length() > 120) {
					return cardText.substring(0, 120);
				}
				return cardText;
			}
		}

		// Nothing usable found
		return "";
	}

	/**
	 * Find the logical "card" wrapper to which this anchor belongs. Tuned for Tata
	 * Play DOM (carousel-card, card rails, etc.).
	 */
	private Element findCardContainer(Element anchor) {
		Element current = anchor;
		for (int i = 0; i < 6 && current != null; i++) {
			String classes = current.className();

			// Hero carousel
			if (classes.contains("carousel-card")) {
				return current;
			}

			// Catchup rail editorial cards
			if (classes.contains("relative cursor-pointer w-[120px]")) {
				return current;
			}

			// TV Shows small live cards
			if (classes.contains("relative cursor-pointer rounded-xl")) {
				return current;
			}

			// Preferred channels small boxes
			if (classes.contains("flex flex-col gap-0 items-center justify-start shrink-0 w-[90px]")) {
				return current;
			}

			// Top 10 shows cards
			if (classes.contains("relative m-0 w-[200px]")) {
				return current;
			}

			current = current.parent();
		}
		return null;
	}

	@Test
	public void TC_SEO_RAIL_002_ValidateRailHiddenDescription() {

		SoftAssert softAssert = new SoftAssert();

		getActiveDriver().get("https://uat-lit-web.tapi.videoready.tv/watch");

		try {
			Thread.sleep(100000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String pageSource = getActiveDriver().getPageSource();
		Document doc = Jsoup.parse(pageSource);

		Elements seoGroups = doc.select("div.seo-group");

		softAssert.assertTrue(seoGroups.size() > 0,
				"No rail SEO description blocks found on page using selector div.seo-group");

		for (Element seo : seoGroups) {

			String desc = seo.text().trim();
			String style = seo.attr("style");

			softAssert.assertFalse(desc.isEmpty(), "SEO description should not be empty. HTML: " + seo.outerHtml());

			softAssert.assertTrue(
					style.contains("display:none") || style.contains("visibility:hidden") || seo.hasAttr("hidden"),
					"SEO description must be visually hidden. Style: " + style);
		}

		softAssert.assertAll();
	}

	static class HeadingNode {
		int level; // 1..6
		String text; // clean text
		String tagHtml; // outerHtml for debug

		HeadingNode(int level, String text, String tagHtml) {
			this.level = level;
			this.text = text;
			this.tagHtml = tagHtml;
		}
	}

	@Test
	public void TC_SEO_HEADING_001_ValidateHeadingHierarchy() {

		getActiveDriver().get("https://uat-lit-web.tapi.videoready.tv/watch/on-demand");
		SoftAssert soft = new SoftAssert();
		List<HeadingNode> headings = new ArrayList<>();

		try {
			Thread.sleep(100000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		String pageSource = getActiveDriver().getPageSource();
		Document doc = Jsoup.parse(pageSource);

		// 1) Collect all H1..H6 in DOM order
		for (int level = 1; level <= 6; level++) {
			Elements tags = doc.select("h" + level);
			for (Element e : tags) {
				String text = e.text().trim();
				headings.add(new HeadingNode(level, text, e.outerHtml()));
			}
		}

		if (headings.isEmpty()) {
			logFail("No heading tags (h1–h6) found on page. This is a serious SEO issue.");
			soft.fail("No heading tags present on page.");
			soft.assertAll();
			return;
		}

		logInfo("Total headings found (h1–h6): " + headings.size());

		// 2) Validate at least 1 H1 and not more than 1
		long h1Count = headings.stream().filter(h -> h.level == 1).count();
		if (h1Count == 0) {
			logFail("No <h1> tag found on page. Standard requires at least one main heading.");
			soft.fail("No <h1> present on page.");
		} else {
			logPass("Found " + h1Count + " <h1> tag(s).");
			if (h1Count > 1) {
				logFail("More than one <h1> found. Ideally only one main heading is recommended.");
				soft.fail("Multiple <h1> tags found: " + h1Count);
			}
		}

		// 3) Log all headings and validate non-empty text
		int index = 1;
		for (HeadingNode h : headings) {
			String msg = String.format("Heading #%d: <h%d> \"%s\"", index, h.level, h.text);
			if (h.text.isEmpty()) {
				logFail(msg + " → FAIL: Heading text is empty. HTML: " + h.tagHtml);
				soft.fail("Empty heading text for <h" + h.level + ">. HTML: " + h.tagHtml);
			} else {
				logPass(msg + " → PASS: Non-empty heading text.");
			}
			index++;
		}

		// 4) Validate hierarchy (no big jumps: h2 → h4 without h3, etc.)
		// Allowed:
		// - same level (e.g. h2 → h2)
		// - increase by 1 (e.g. h2 → h3)
		// - any decrease (e.g. h3 → h2, h4 → h2)
		// Not allowed:
		// - increase by > 1 (e.g. h2 → h4)
		HeadingNode prev = null;
		index = 1;
		for (HeadingNode current : headings) {
			if (prev != null) {
				int diff = current.level - prev.level;
				String pairInfo = String.format("Heading transition #%d: <h%d> → <h%d>", index, prev.level,
						current.level);

				if (diff > 1) {
					// this is bad: skipped level
					logFail(pairInfo + " → FAIL: Skipped heading level (e.g. h2→h4).");
					soft.fail("Invalid heading jump from h" + prev.level + " to h" + current.level + ". HTML next: "
							+ current.tagHtml);
				} else {
					logPass(pairInfo + " → PASS: Hierarchy ok.");
				}
			}
			prev = current;
			index++;
		}

		// 5) Optional: validate that first heading is H1 or H2 (not H4/H5)
		HeadingNode first = headings.get(0);
		if (first.level > 2) {
			logFail("First heading on page is <h" + first.level + "> instead of <h1> or <h2>. HTML: " + first.tagHtml);
			soft.fail("First heading level too deep: h" + first.level);
		} else {
			logPass("First heading level is <h" + first.level + "> → acceptable.");
		}

		// Final assertion
		soft.assertAll();
		logInfo("TC_SEO_HEADING_001_ValidateHeadingHierarchy → Completed.");
	}

	// Dummy logger methods – replace with your ExtentReport / Logger
	private void logInfo(String msg) {
		System.out.println("[INFO] " + msg);
		// ExtentManager.getTest().info(msg);
	}

	private void logPass(String msg) {
		System.out.println("[PASS] " + msg);
		// ExtentManager.getTest().pass(msg);
	}

	private void logFail(String msg) {
		System.out.println("[FAIL] " + msg);
		// ExtentManager.getTest().fail(msg);
	}

	// Example DataProvider – replace URLs with your env (UAT/Stage) and paths
	@DataProvider(name = "metaPages")
	public Object[][] metaPages() {
		return new Object[][] { { "/watch" }, // Featured / Home
				{ "/watch/liveTv" }, // Live TV landing
				{ "/watch/on-demand" }, // On demand
				{ "/watch/tv-guide" }, // TV Guide
				// channel / show URLs can be parameterized from Excel/CMS/API
				{ "/watch/live-channel/Zee%20TV%20HD/33" }, { "/watch/live-channel/DD%20News/1274" } };
	}

	@Test(dataProvider = "metaPages")
	public void TC_SEO_META_001_ValidateMetaOgTwitter(String path) {
		WebDriver driver = getActiveDriver();
		String baseUrl = "https://uat-lit-web.tapi.videoready.tv"; // or from config
		String url = baseUrl + path;

		SoftAssert softAssert = new SoftAssert();

		driver.get(url);
		try {
			prepareSeoPage(driver);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // your custom wait

		MetaTagData metaData = MetaTagParser.extractMetaTags(driver);

		// You can log to Extent:
		// ExtentManager.getTest().info("URL: " + url);
		// ExtentManager.getTest().info("Meta data: " + metaData.toString());

		MetaTagValidator.validateBasicMeta(metaData, url, softAssert);
		MetaTagValidator.validateOpenGraph(metaData, url, softAssert);
		MetaTagValidator.validateTwitter(metaData, softAssert);

		softAssert.assertAll("Meta/OG/Twitter validation failed for URL: " + url);
	}

	public void prepareSeoPage(WebDriver driver) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// 1) Wait for "Set Language" button by VISIBLE TEXT
		try {
			WebElement setLanguageBtn = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//span[text()='Set Language' or normalize-space()='Set Language']")));
			setLanguageBtn.click();
			System.out.println("Clicked: Set Language");
			Thread.sleep(1500);
		} catch (Exception e) {
			System.out.println("Language popup not shown.");
		}

		// 2) Wait for the logo using TEXT-FIRST approach not attributes
		// Wait for ANY text element that guarantees the page is hydrated
		try {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(text(),'Live TV')]")));
			System.out.println("Page hydrated: 'Live TV' text appeared.");
		} catch (Exception e) {
			System.out.println("Warning: 'Live TV' text not found – continuing.");
		}

		// 3) Scroll to bottom
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);

		// 4) Scroll to top
		js.executeScript("window.scrollTo(0, 0);");
		Thread.sleep(2000);

		// 5) Scroll to mid
		js.executeScript("window.scrollTo(0, document.body.scrollHeight/2);");
		Thread.sleep(2000);

		// 6) Final wait
		Thread.sleep(10000);
	}

	@Test(dataProvider = "metaPages")
	public void breadcrumbTest(String path) {

		WebDriver driver = getActiveDriver();

		String baseUrl = "https://uat-lit-web.tapi.videoready.tv"; // or from config
		String url = baseUrl + path;

		SoftAssert softAssert = new SoftAssert();

		driver.get(url);
		try {
			prepareSeoPage(driver);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // your custom wait
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Footer links on Live TV page → expected breadcrumb text on landing page
	    String[][] footerTargets = {
	            {"Terms and Conditions", "Terms and conditions"},
	            {"FAQs", "Faq"}
	    };

	    try {
	        for (String[] target : footerTargets) {
	            String footerLinkText = target[0];
	            String expectedBreadcrumbLabel = target[1];

	            System.out.println("\n[BC] ===== Validating breadcrumb for footer link: " + footerLinkText + " =====");

	            // 1. Go to Live TV page each iteration to keep it clean
	            driver.get(url);

	            // TODO: if you have language modal, call your helper that clicks "Set Language" + waits hydration here

	            // 2. Scroll to footer so footer links are in view
	            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
	            Thread.sleep(1500);

	            // 3. Click footer link by visible text (from the footer grid you shared)
	            // e.g. <a ...>Terms and Conditions</a>, <a ...>Privacy Policy</a>, <a ...>FAQs</a>, <a ...>Help Center</a>
	            WebElement footerLink = wait.until(ExpectedConditions.elementToBeClickable(
	                    By.linkText(footerLinkText)
	            ));
	            footerLink.click();
	            System.out.println("[BC] Clicked footer link: " + footerLinkText);

	            // 4. Wait for breadcrumb <nav> to appear on the target page
	            By breadcrumbNavLoc = By.cssSelector("nav.footer-links-breadcrumb-nav");
	            WebElement breadcrumbNav = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(breadcrumbNavLoc)
	            );
	            System.out.println("[BC] Breadcrumb visible on page: " + driver.getCurrentUrl());

	            // 5. Get all breadcrumb links
	            List<WebElement> breadcrumbLinks = breadcrumbNav.findElements(
	                    By.cssSelector("a.footer-links-breadcrumb-link")
	            );
	            System.out.println("[BC] Breadcrumb links count: " + breadcrumbLinks.size());
	            for (WebElement link : breadcrumbLinks) {
	                System.out.println("    [BC] item text='" + link.getText().trim()
	                        + "', href='" + link.getAttribute("href") + "'");
	            }

	            softAssert.assertTrue(
	                    breadcrumbLinks.size() >= 2,
	                    "[BC] Expected at least 2 breadcrumb links (Home + child) for page opened via '"
	                            + footerLinkText + "', but found: " + breadcrumbLinks.size()
	            );

	            if (!breadcrumbLinks.isEmpty()) {
	                // 6. First breadcrumb item should be Home
	                WebElement first = breadcrumbLinks.get(0);
	                String firstText = first.getText().trim();
	                softAssert.assertTrue(
	                        firstText.equalsIgnoreCase("Home"),
	                        "[BC] First breadcrumb element should be 'Home' but was '" + firstText
	                                + "' for link '" + footerLinkText + "'."
	                );
	            }

	            // 7. Verify expected label exists somewhere in breadcrumb (case-insensitive)
	            boolean expectedFound = breadcrumbLinks.stream()
	                    .anyMatch(e -> e.getText().trim().equalsIgnoreCase(expectedBreadcrumbLabel));

	            softAssert.assertTrue(
	                    expectedFound,
	                    "[BC] Breadcrumb for footer link '" + footerLinkText
	                            + "' does not contain expected label '" + expectedBreadcrumbLabel + "'."
	            );
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        softAssert.fail("[BC] Exception while validating breadcrumb: " + e.getMessage());
	    } finally {
	        softAssert.assertAll("[BC] Breadcrumb validation failed.");
	    }

}
}
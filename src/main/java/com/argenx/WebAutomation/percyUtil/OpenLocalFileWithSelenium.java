package com.argenx.WebAutomation.percyUtil;

import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Base64;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import org.testng.annotations.Test;

import com.argenx.WebAutomation.base.BaseLib;

public class OpenLocalFileWithSelenium extends BaseLib {

	public static void openAllSnapshots(WebDriver driver) {
		String snapshotsFolder = System.getProperty("user.dir") + "/PercySnapshots";
		File folder = new File(snapshotsFolder);

		if (!folder.exists() || !folder.isDirectory()) {
			System.err.println("❌ PercySnapshots folder does not exist!");
			return;
		}

		// ✅ Get all PNG files in the directory
		File[] snapshotFiles = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".png"));

		if (snapshotFiles == null || snapshotFiles.length == 0) {
			System.err.println("❌ No snapshots found in the PercySnapshots folder!");
			return;
		}

		System.out.println("✅ Found " + snapshotFiles.length + " snapshots. Uploading one by one...");

		for (File file : snapshotFiles) {
			System.out.println("🚀 Processing snapshot: " + file.getName());

			// ✅ Convert image to Base64
			String base64Image = encodeImageToBase64(file);
			if (base64Image == null) {
				System.err.println("❌ Failed to convert image to Base64: " + file.getName());
				continue;
			}

			// ✅ Generate an HTML file with Base64-embedded image
			String htmlFilePath = System.getProperty("user.dir") + "/PercySnapshots/"
					+ file.getName().replace(".png", ".html");
			generateHtmlFile(htmlFilePath, base64Image);

			// ✅ Open the locally hosted HTML file in the browser
			String fileUrl = "http://localhost:8000/PercySnapshots/" + file.getName().replace(".png", ".html");
			driver.get(fileUrl);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			System.out.println("✅ Opened HTML page in browser for snapshot: " + file.getName());

			// ✅ Capture Percy Snapshot
			SnapShotUtils snap = new SnapShotUtils();
			snap.takeSnapshotByDeviceSize(file.getName().replace(".png", ""), "Chrom", driver);

			// ✅ Wait before processing the next snapshot
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		System.out.println("✅ All snapshots processed successfully!");
	}

	// ✅ Convert Image to Base64 String
	public static String encodeImageToBase64(File imageFile) {
		try {
			byte[] fileContent = Files.readAllBytes(imageFile.toPath());
			return Base64.getEncoder().encodeToString(fileContent);
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}

	// ✅ Generate an HTML file with Base64 embedded image (Full-Screen Fix)
	public static void generateHtmlFile(String filePath, String base64Image) {
		String htmlContent = "<html><head>" + "<style>"
				+ "body { margin: 0; height: 100vh; display: flex; align-items: center; justify-content: center; background-color: rgb(14, 14, 14); }"
				+ "img { width: 100vw; height: 100vh; object-fit: contain; }" + "</style>" + "</head><body>"
				+ "<img src='data:image/png;base64," + base64Image + "'>" + "</body></html>";

		try {
			Path path = Path.of(filePath);
			Files.writeString(path, htmlContent, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
			System.out.println("✅ Generated HTML for snapshot: " + filePath);
		} catch (IOException e) {
			System.err.println("❌ Failed to generate HTML file.");
			e.printStackTrace();
		}
	}

	@Test(groups = { "sanity", "regression" })
	public void UPLOAD_ALL_MANUAL_SNAPSHOTS() {
		WebDriver driver = BaseLib.getActiveDriver();

		// ✅ Process all snapshots in the folder
		openAllSnapshots(driver);

	}
}

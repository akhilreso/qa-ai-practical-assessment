package com.argenx.WebAutomation.utillib;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import com.argenx.WebAutomation.base.BaseLib;

/**
 * This class provides test data for test methods using TestNG's @DataProvider.
 * It reads data from an external Excel sheet and supplies it to test methods
 * based on the included groups in the TestNG context.
 * 
 */
public class DataProviderSource {

	/**
	 * A TestNG DataProvider method that fetches test data for test cases.
	 * 
	 * @param c The TestNG ITestContext, which provides runtime information about
	 *          the test execution, including included groups.
	 * @return A 2D Object array containing test data from an Excel file.
	 * @throws EncryptedDocumentException If the Excel file is encrypted and cannot
	 *                                    be opened.
	 * @throws IOException                If an error occurs while accessing the
	 *                                    Excel file.
	 */

	@org.testng.annotations.DataProvider
	public Object[][] TC_1_PercyVisualComparisonMGUnitedVideoHubTest() throws EncryptedDocumentException, IOException {

		Object data[][] = ExcelReader.read_data("TC_1_PercyVisualComparisonMGUnitedVideoHubTest", BaseLib.testingType);

		return data;
	}

	@org.testng.annotations.DataProvider
	public Object[][] TC_1_PercyVTestCasisualComparisonMGUnitedVideoHubTest()
			throws EncryptedDocumentException, IOException {

		Object data[][] = ExcelReader.read_data("TC_1_PercyVTestCasisualComparisonMGUnitedVideoHubTest",
				BaseLib.testingType);

		return data;
	}

}

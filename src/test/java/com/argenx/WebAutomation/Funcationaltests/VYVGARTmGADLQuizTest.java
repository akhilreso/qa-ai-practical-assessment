/**
 * 
 */
package com.argenx.WebAutomation.Funcationaltests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.argenx.WebAutomation.Features.MGADLQuizFeature;
import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.percyUtil.CSVTestDataUtilForPercy;
import com.argenx.WebAutomation.seleniumUtils.SeleniumHelper;

/**
 * @author Akhilesh Kumar
 * @implNote automate the testing of the MG ADL Quiz ,ensures users are able to
 *           move through the flow of the quiz, ensures responses are
 *           appropriately recorded, ensures that responses lead to the
 *           appropriate score at the end of the Quiz
 * 
 * @since version 1
 * @see BaseLib
 * 
 */
public class VYVGARTmGADLQuizTest extends BaseLib {

	@DataProvider(name = "quizScores")
	public Object[][] quizScores() {
		return new Object[][] { { 0, 0 }, // TC01
				{ 1, 8 }, // TC02
				{ 2, 16 }, // TC03
				{ 3, 24 }, // TC04
				{ new int[] { 0, 1, 2, 3, 0, 1, 2, 3 }, 12 } // TC05: Mixed points
		};
	}

	/**
	 * Tests various scoring paths using the MG-ADL Quiz.
	 * 
	 * @author Akhilesh Kumar
	 * @param points        either int (all same) or int[] (custom)
	 * @param expectedScore total expected score
	 */
	@Test(dataProvider = "quizScores", description = "Validate score calculation for different answer sets")
	public void AGX_50904_MGADLQuizScore_Test(Object points, int expectedScore) {
		CSVTestDataUtilForPercy varCSVTestDataUtilForPercy = new CSVTestDataUtilForPercy();

		WebDriver driver = BaseLib.getActiveDriver();
		SeleniumHelper helper = new SeleniumHelper(driver);
		MGADLQuizFeature quiz = new MGADLQuizFeature(driver);
		helper.navigateToNewURLAndWait(varCSVTestDataUtilForPercy.getProdURL(testcaseName), driver);

		quiz.startQuiz();

		if (points instanceof Integer) {
			int pt = (Integer) points;
			for (int i = 0; i < 8; i++)
				quiz.answerQuestionWithPoint(pt);
		} else if (points instanceof int[]) {
			for (int pt : (int[]) points)
				quiz.answerQuestionWithPoint(pt);
		}

		quiz.fillForm("John", "Doe", "john.doe@example.com");
		quiz.submitQuiz();

		int actual = quiz.getDisplayedScore();
		Assert.assertEquals(actual, expectedScore, "Mismatch in calculated quiz score.");
	}

	/**
	 * @author Akhilesh Kumar TC06 -
	 * @implNote test: Submitting empty form should block or throw error.
	 */
	@Test(description = "Negative Test - Submitting form with missing data")
	public void testFormValidationNegative() {
		CSVTestDataUtilForPercy varCSVTestDataUtilForPercy = new CSVTestDataUtilForPercy();

		WebDriver driver = BaseLib.getActiveDriver();
		SeleniumHelper helper = new SeleniumHelper(driver);
		MGADLQuizFeature quiz = new MGADLQuizFeature(driver);
		helper.navigateToNewURLAndWait(varCSVTestDataUtilForPercy.getProdURL(testcaseName), driver);
		quiz.startQuiz();

		for (int i = 0; i < 8; i++) {
			quiz.answerQuestionWithPoint(1);
		}

		// Skip filling form
		quiz.submitQuiz();

		// Expectation: score element shouldn't be displayed
		try {
			int score = quiz.getDisplayedScore();
			Assert.fail("Expected failure, but score was visible: " + score);
		} catch (Exception e) {
			Assert.assertTrue(true, "Form validation block worked correctly.");
		}
	}

	/**
	 * @author Akhilesh Kumar
	 * @implNote TC07 - Negative test: Not selecting an answer should prevent
	 *           progress.
	 */
	@Test(description = "Negative Test - Skipping a question should prevent quiz submission")
	public void testMissingAnswerPreventsNext() {
		CSVTestDataUtilForPercy varCSVTestDataUtilForPercy = new CSVTestDataUtilForPercy();

		WebDriver driver = BaseLib.getActiveDriver();
		SeleniumHelper helper = new SeleniumHelper(driver);
		MGADLQuizFeature quiz = new MGADLQuizFeature(driver);
		helper.navigateToNewURLAndWait(varCSVTestDataUtilForPercy.getProdURL(testcaseName), driver);
		quiz.startQuiz();

		// Select for only 7 questions
		for (int i = 0; i < 7; i++) {
			quiz.answerQuestionWithPoint(1);
		}

		// Try to click next without answering 8th question
		try {
			quiz.submitQuiz(); // Force submit without 8th
			int score = quiz.getDisplayedScore();
			Assert.fail("Should not allow submission without answering all questions.");
		} catch (Exception e) {
			Assert.assertTrue(true, "Quiz blocked as expected for incomplete answers.");
		}
	}

}

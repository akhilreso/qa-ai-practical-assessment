/**
 * 
 */
package com.argenx.WebAutomation.Features;

import org.openqa.selenium.*;

import com.argenx.WebAutomation.pageObjects.PersonalAbilityGoalPage;

import java.util.List;

/**
 * @author Akhilesh Kumar
 * 
 * @implNote class that defines the business logic for the MG-ADL Quiz flow.
 *           Interacts with the PersonalAbilityGoal page using JavaScript to
 *           perform actions.
 * 
 * 
 */
public class MGADLQuizFeature {

	private final WebDriver driver;
	private final JavascriptExecutor js;
	private final PersonalAbilityGoalPage personalPage;

	/**
	 * Constructor for the feature class.
	 *
	 * @param driver the WebDriver instance
	 */
	public MGADLQuizFeature(WebDriver driver) {
		this.driver = driver;
		this.js = (JavascriptExecutor) driver;
		this.personalPage = new PersonalAbilityGoalPage(driver);
	}

	/**
	 * Starts the quiz by clicking the "Get Started" button.
	 */
	public void startQuiz() {
		jsClick(personalPage.getStartButton());
	}

	/**
	 * Selects an answer option with the given point value (0 to 3) and clicks
	 * "Next".
	 *
	 * @param pointValue the desired point value to select (0, 1, 2, or 3)
	 */
	public void answerQuestionWithPoint(int pointValue) {
		List<WebElement> options = personalPage.getAnswerOptions();
		for (WebElement option : options) {
			if (option.getText().contains(pointValue + " point")) {
				jsClick(option);
				break;
			}
		}
		jsClick(personalPage.getNextButton());
	}

	/**
	 * Fills out the user info form required to view the quiz results.
	 *
	 * @param firstName first name
	 * @param lastName  last name
	 * @param email     email address
	 */
	public void fillForm(String firstName, String lastName, String email) {
		jsSetValue(personalPage.getFirstNameField(), firstName);
		jsSetValue(personalPage.getLastNameField(), lastName);
		jsSetValue(personalPage.getEmailField(), email);
		jsClick(personalPage.getAgeCheckbox());
		jsClick(personalPage.getPrivacyCheckbox());
	}

	/**
	 * Clicks the "See Your Score" button to submit the quiz.
	 */
	public void submitQuiz() {
		jsClick(personalPage.getSubmitButton());
	}

	/**
	 * Gets the displayed score value from the result page.
	 *
	 * @return the calculated quiz score
	 */
	public int getDisplayedScore() {
		String scoreText = null;
		try {
			scoreText = personalPage.getScoreValueElement().getText().trim();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return Integer.parseInt(scoreText);
	}

	// -------------------
	// Helper Methods
	// -------------------

	/**
	 * Performs JavaScript click on a WebElement.
	 *
	 * @param element the element to click
	 */
	private void jsClick(WebElement element) {
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		js.executeScript("arguments[0].click();", element);
	}

	/**
	 * Sets value in input field using JavaScript.
	 *
	 * @param element the input field
	 * @param value   the text value to set
	 */
	private void jsSetValue(WebElement element, String value) {
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		js.executeScript("arguments[0].value='" + value + "';", element);
	}
}

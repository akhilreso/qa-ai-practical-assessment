/**
 * 
 */
package com.argenx.WebAutomation.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.argenx.WebAutomation.seleniumUtils.SeleniumHelper;

/**
 * @author Akhilesh Kumar
 * @implNote Page Object class representing the "Personal Ability Goal" page.
 *           Contains all locators and their corresponding getters to interact
 *           with quiz and form elements.
 * @since 02/04/2025
 * @see SeleniumHelper
 * 
 */
public class PersonalAbilityGoalPage {

	WebDriver driver;

	/**
	 * Constructor that initializes all elements using PageFactory.
	 *
	 * @param driver the WebDriver instance
	 */
	public PersonalAbilityGoalPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// -----------------------------
	// Quiz Modal & Navigation
	// -----------------------------

	@FindBy(xpath = "//button[contains(text(),'Get Started')]")
	private WebElement btnGetStarted;

	/**
	 * @return WebElement for the "Get Started" button on the intro modal
	 */
	public WebElement getStartButton() {
		return btnGetStarted;
	}

	@FindBy(xpath = "//label[contains(text(),'point')]")
	private List<WebElement> answerOptions;

	/**
	 * @return List of WebElements representing all answer options for a quiz
	 *         question
	 */
	public List<WebElement> getAnswerOptions() {
		return answerOptions;
	}

	@FindBy(xpath = "//button[contains(text(),'Next')]")
	private WebElement btnNext;

	/**
	 * @return WebElement for the "Next" button during quiz navigation
	 */
	public WebElement getNextButton() {
		return btnNext;
	}

	// -----------------------------
	// Opt-in Form Fields
	// -----------------------------

	@FindBy(name = "firstName")
	private WebElement inputFirstName;

	/**
	 * @return WebElement for the "First Name" input field
	 */
	public WebElement getFirstNameField() {
		return inputFirstName;
	}

	@FindBy(name = "lastName")
	private WebElement inputLastName;

	/**
	 * @return WebElement for the "Last Name" input field
	 */
	public WebElement getLastNameField() {
		return inputLastName;
	}

	@FindBy(name = "email")
	private WebElement inputEmail;

	/**
	 * @return WebElement for the "Email Address" input field
	 */
	public WebElement getEmailField() {
		return inputEmail;
	}

	// -----------------------------
	// Form Checkboxes
	// -----------------------------

	@FindBy(xpath = "//label[contains(text(),'18 years')]")
	private WebElement checkboxAge;

	/**
	 * @return WebElement for the age confirmation checkbox
	 */
	public WebElement getAgeCheckbox() {
		return checkboxAge;
	}

	@FindBy(xpath = "//label[contains(text(),'Privacy Policy')]")
	private WebElement checkboxPrivacy;

	/**
	 * @return WebElement for the privacy policy agreement checkbox
	 */
	public WebElement getPrivacyCheckbox() {
		return checkboxPrivacy;
	}

	// -----------------------------
	// Form Submission & Result
	// -----------------------------

	@FindBy(xpath = "//button[contains(text(),'See Your Score')]")
	private WebElement btnSubmitScore;

	/**
	 * @return WebElement for the "See Your Score" button to submit the quiz
	 */
	public WebElement getSubmitButton() {
		return btnSubmitScore;
	}

	@FindBy(xpath = "//*[contains(text(),'Your current MG-ADL symptom score is')]/following-sibling::*[1]")
	private WebElement scoreValue;

	/**
	 * @return WebElement that displays the calculated quiz score
	 */
	public WebElement getScoreValueElement() {
		return scoreValue;
	}

}

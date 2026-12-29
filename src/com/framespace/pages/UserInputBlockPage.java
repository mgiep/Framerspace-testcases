package com.framespace.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserInputBlockPage {

	WebDriver driver;

	public UserInputBlockPage(WebDriver driver) {
		this.driver = driver;
	}

	// ==========================
	// Locators
	// ==========================

	private final By mcqBlock = By.xpath("//span[normalize-space()='MCQ']");

	private final By questionEditor = By.xpath("//div[@contenteditable='true' and @data-placeholder='Enter Question']");

	private final By multipleAnswerCheckbox = By
			.xpath("//label[contains(text(),'Has more than one correct answer?')]/preceding-sibling::span//input");

	private final By advanceOptions = By.xpath("//p[normalize-space()='Advance options:']");

	private final By markAsRequiredCheckbox = By
			.xpath("//label[contains(normalize-space(),'Mark As Required')]/preceding-sibling::span");

	private final By saveBlockButton = By.xpath("//button[normalize-space()='Save Block']");

	private final By fillInTheBlanksBlock = By.xpath("//span[normalize-space()='Fill in the blanks']");

	private final By questionField = By.xpath("//input[@placeholder='Question']");

	private final By descriptionField = By.xpath("//textarea[@placeholder='Describe Your Question']");

	private final By textOrBlankField = By.xpath("//input[@placeholder='Text (or Leave empty for blanks)']");

	private final By blankSizeField = By
			.xpath("//input[@placeholder='Size of blank (Input 2 for 2x width, 3 for 3x width etc.)']");

	private final By addOptionButton = By.xpath("//button[normalize-space()='Add Option']");

	private final By advancedFillInTheBlanksBlock = By.xpath("//span[normalize-space()='Advanced Fill in the blanks']");

	private final By insertBlankAndAddOptionButton = By
			.xpath("//button[contains(normalize-space(),'Insert Blank and Add Option')]");

	private final By addExtraOptionButton = By.xpath("//button[contains(normalize-space(),'Add Extra Option')]");

	private final By matchTheFollowingBlock = By.xpath("//span[normalize-space()='Match the following']");

	private final By matchTitleField = By.xpath("//input[@placeholder='Title']");

	private final By matchDescriptionField = By.xpath("//textarea[@placeholder='Description']");

	private final By optionImageUploads = By.cssSelector("input.file-upload");

	private final By optionTextFields = By.xpath("//input[@placeholder='Option Text']");

	private final By optionAddButtons = By.xpath("//button[normalize-space()='Add Option']");

	private final By advancedMatchTheFollowingBlock = By
			.xpath("//span[normalize-space()='Advanced Match the following']");

	private final By optionStyleDropdown = By
			.xpath("//p[normalize-space()='Options Styles']/following::div[@role='combobox'][1]");

	private final By horizontalStyle = By.xpath("//li[@data-value='Horizontal']");

	private final By verticalStyle = By.xpath("//li[@data-value='Vertical']");

	private final By textResponseBlock = By.xpath("//span[normalize-space()='Text Response']");

	private final By textResponseQuestionField = By.xpath("//input[@placeholder='Question']");

	private final By textResponseDescriptionField = By.xpath("//textarea[@placeholder='Description/Hints']");

	private final By correctAnswersField = By
			.xpath("//textarea[@placeholder='Write keywords in comma seperated format like keyworda, keywordb, etc.']");

	private final By aiTextResponseBlock = By.xpath("//span[normalize-space()='AI Text Response']");

	private final By aiQuestionField = By.xpath("//input[@placeholder='Question']");

	private final By aiDescriptionField = By.xpath("//textarea[@placeholder='Description/Hints']");

	private final By showAIFeedbackToggle = By
			.xpath("//span[text()='Show AI Feedback']/preceding-sibling::span//input");

	private final By showStandardFeedbackToggle = By
			.xpath("//span[text()='Show Standard Feedback']/preceding-sibling::span//input");

	private final By thresholdValueField = By.xpath("//input[@placeholder='Threshold value between 1 to 10']");

	private final By aiCorrectAnswerField = By.xpath("//textarea[@placeholder='Write your answer here.']");

	private final By showAIFeedbackSwitch = By.xpath(
			"//label[.//span[normalize-space()='Show AI Feedback']]//span[contains(@class,'MuiSwitch-switchBase')]");

	private final By showStandardFeedbackSwitch = By.xpath(
			"//label[.//span[normalize-space()='Show Standard Feedback']]//span[contains(@class,'MuiSwitch-switchBase')]");

	private final By peerEvaluationBlock = By.xpath("//span[normalize-space()='Peer Evaluation']");

	private final By peerQuestionField = By.xpath("//input[@placeholder='Question']");

	private final By peerDescriptionField = By.xpath("//textarea[@placeholder='Description/Hints']");

	private final By peerEvaluationNeededField = By
			.xpath("//input[@aria-label='Number of Peer Evaluation Needed']");

	private final By peerModerationNeededField = By
			.xpath("//input[@aria-label='Number of Peer Moderation Needed']");

	private final By aiThresholdTimeField = By.xpath("//input[@aria-label='AI Threshold Time']");

	private final By generateAIResponsesButton = By
			.xpath("//button[contains(normalize-space(),'Generate 5 AI Responses')]");

	private final By audioRecordingBlock = By.xpath("//span[normalize-space()='Audio Recording']");

	private final By audioTitleField = By.xpath("//input[@placeholder='Title']");

	private final By audioDescriptionField = By.xpath("//textarea[@placeholder='Description']");

	private final By videoRecordingBlock = By.xpath("//span[normalize-space()='Video Recording']");

	private final By videoTitleField = By.xpath("//input[@placeholder='Title']");

	private final By videoDescriptionField = By.xpath("//textarea[@placeholder='Description']");

	private final By uploadFileBlock = By.xpath("//span[normalize-space()='Upload File']");

	private final By uploadFileTitleField = By.xpath("//input[@placeholder='Title']");

	private final By uploadFileDescriptionField = By.xpath("//textarea[@placeholder='Description']");

	private final By fsFormBlock = By.xpath("//span[normalize-space()='FS Form']");

	private final By fsFormUrlField = By.xpath("//input[@placeholder='Enter URL']");

	private final By fsFormPositionLabelField = By.xpath("//input[@placeholder='Enter Position Label']");

	private final By surveyMonkeyBlock = By.xpath("//span[normalize-space()='Survey Monkey']");

	private final By surveyMonkeyUrlField = By.xpath("//input[@placeholder='Enter URL']");

	private final By surveyMonkeyPositionLabelField = By.xpath("//input[@placeholder='Enter Position Label']");

	private final By empathyGameBlock = By.xpath("//span[normalize-space()='Empathy Game']");

	private final By empathyGameUrlField = By.xpath("//input[@placeholder='Enter URL']");

	private final By answerFields = By.xpath("//label[starts-with(normalize-space(),'answer')]/following::input[1]");

	// ==========================
	// Common Methods
	// ==========================

	private void pause(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	private void clearAndType(WebElement element, String value) {
		element.click();
		element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
		element.sendKeys(value);
	}

	public void saveBlock() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement saveBlockBtn = wait.until(ExpectedConditions.elementToBeClickable(saveBlockButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBlockBtn);

		pause(1);

		System.out.println("Block saved");
	}

	public void selectFillInTheBlanksBlock() {
		selectYourBlock(fillInTheBlanksBlock);
	}

	public void selectAdvancedFillInTheBlanksBlock() {
		selectYourBlock(advancedFillInTheBlanksBlock);
	}

	public void selectMatchTheFollowingBlock() {
		selectYourBlock(matchTheFollowingBlock);
	}

	public void selectAdvancedMatchTheFollowingBlock() {
		selectYourBlock(advancedMatchTheFollowingBlock);
	}

	public void selectTextResponseBlock() {
		selectYourBlock(textResponseBlock);
	}

	public void selectAITextResponseBlock() {
		selectYourBlock(aiTextResponseBlock);
	}

	public void selectPeerEvaluationBlock() {
		selectYourBlock(peerEvaluationBlock);
	}

	public void selectAudioRecordingBlock() {
		selectYourBlock(audioRecordingBlock);
	}

	public void selectVideoRecordingBlock() {
		selectYourBlock(videoRecordingBlock);
	}

	public void selectUploadFileBlock() {
		selectYourBlock(uploadFileBlock);
	}

	public void selectFSFormBlock() {
		selectYourBlock(fsFormBlock);
	}

	public void selectSurveyMonkeyBlock() {
		selectYourBlock(surveyMonkeyBlock);
	}

	public void selectEmpathyGameBlock() {
		selectYourBlock(empathyGameBlock);
	}

	// ==========================
	// Generic Select Method
	// ==========================

	public void selectYourBlock(By blockLocator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement block = wait.until(ExpectedConditions.elementToBeClickable(blockLocator));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", block);

		pause(1);

		System.out.println("Block selected");
	}

	public void clickInsertBlankAndAddOption() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(insertBlankAndAddOptionButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);

		pause(1);

		// Normal Selenium click
		btn.click();

		System.out.println("Insert Blank button clicked");

		pause(2);
	}

	// ==========================
	// Select Methods
	// ==========================

	public void selectMCQBlock() {
		selectYourBlock(mcqBlock);
	}

	public void clickAddOption() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addOptionButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

		pause(1);

		System.out.println("Option added");
	}

	public void clickAddExtraOption() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addExtraOptionButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

		pause(1);

		System.out.println("Extra Option added");
	}

	public void selectHorizontalStyle() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(optionStyleDropdown));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);

		pause(1);

		List<WebElement> options = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(optionTextFields, 0));

		WebElement option = options.get(0);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);

		pause(1);

		System.out.println("Horizontal Style Selected");
	}

	public void selectVerticalStyle() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// Click the select box
		WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(optionStyleDropdown));

		dropdown.click();

		pause(2);

		// Wait until popup appears
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.MuiPopover-paper")));

		// Click Vertical
		WebElement vertical = wait
				.until(ExpectedConditions.elementToBeClickable(By.cssSelector("li[data-value='Vertical']")));

		vertical.click();

		pause(2);

		System.out.println("Vertical Style Selected");
	}

	public void enableAIFeedback() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement toggle = wait.until(ExpectedConditions.visibilityOfElementLocated(showAIFeedbackSwitch));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);

		pause(1);

		System.out.println("AI Feedback Enabled");
	}

	public void enableStandardFeedback() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement toggle = wait.until(ExpectedConditions.visibilityOfElementLocated(showStandardFeedbackSwitch));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);

		pause(1);

		System.out.println("Standard Feedback Enabled");
	}

	// ==========================
	// Create Methods
	// ==========================
	public void createMCQBlock(String question, String option1, String option2, String option3, String option4) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// Question
		WebElement questionBox = wait.until(ExpectedConditions.visibilityOfElementLocated(questionEditor));

		questionBox.click();
		questionBox.sendKeys(question);

		String[] options = { option1, option2, option3, option4 };

		for (String text : options) {

			WebElement optionField = wait.until(ExpectedConditions.visibilityOfElementLocated(optionTextFields));

			optionField.clear();
			optionField.sendKeys(text);

			System.out.println("Entered : " + text);

			clickAddOption();

			// Wait until the success message appears
			wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Option Added Successfully')]")));
		}

		System.out.println("MCQ Block created");
	}

	public void enableMultipleCorrectAnswers() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(multipleAnswerCheckbox));

		if (!checkbox.isSelected()) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
		}

		pause(1);

		System.out.println("Multiple Correct Answer enabled");
	}

	public void openAdvanceOptions() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement advance = wait.until(ExpectedConditions.elementToBeClickable(advanceOptions));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", advance);

		pause(1);

		System.out.println("Advance options opened");
	}

	public void markAsRequired() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(markAsRequiredCheckbox));

		if (!checkbox.isSelected()) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
		}

		pause(1);

		System.out.println("Marked as Required");
	}

	public void createFillInTheBlanksBlock(String question, String description, String text1, String size1,
			String text2, String size2, String text3, String size3, String text4, String size4) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Question
		WebElement questionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(questionField));
		questionTxt.clear();
		questionTxt.sendKeys(question);

		// Description
		WebElement descriptionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionField));
		descriptionTxt.clear();
		descriptionTxt.sendKeys(description);

		String[][] options = { { text1, size1 }, { text2, size2 }, { text3, size3 }, { text4, size4 } };

		for (String[] option : options) {

			WebElement textField = wait.until(ExpectedConditions.visibilityOfElementLocated(textOrBlankField));
			textField.clear();
			textField.sendKeys(option[0]);

			WebElement sizeField = wait.until(ExpectedConditions.visibilityOfElementLocated(blankSizeField));
			sizeField.clear();
			sizeField.sendKeys(option[1]);

			clickAddOption();

			pause(1);
		}

		System.out.println("Fill in the Blanks Block created");
	}

	public void createAdvancedFillInTheBlanksBlock(String question, String description, String answer, String option1,
			String option2, String option3, String option4) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// Question
		WebElement questionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(questionField));
		questionTxt.clear();
		questionTxt.sendKeys(question);

		// Description
		WebElement descriptionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionField));
		descriptionTxt.clear();
		descriptionTxt.sendKeys(description);

		// Click Insert Blank and Add Option
		clickInsertBlankAndAddOption();

		pause(2);

		// Get all answer fields
		List<WebElement> answers = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(answerFields, 0));

		System.out.println("Answer fields found = " + answers.size());

		// Fill Answer 1
		WebElement answerField = answers.get(0);

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", answerField);

		answerField.click();
		answerField.clear();
		answerField.sendKeys(answer);

		System.out.println("Answer 1 filled successfully");
	}

	public void createMatchTheFollowingBlock(String title, String description,

			String leftImage1, String leftText1, String rightImage1, String rightText1,

			String leftImage2, String leftText2, String rightImage2, String rightText2) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// Title
		WebElement titleTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(matchTitleField));
		titleTxt.clear();
		titleTxt.sendKeys(title);

		// Description
		WebElement descTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(matchDescriptionField));
		descTxt.clear();
		descTxt.sendKeys(description);

		// ---------- PAIR 1 ----------

		List<WebElement> uploads = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(optionImageUploads, 1));

		List<WebElement> textFields = driver.findElements(optionTextFields);
		List<WebElement> addButtons = driver.findElements(optionAddButtons);

		// Left
		uploads.get(0).sendKeys(leftImage1);
		pause(2);

		textFields.get(0).clear();
		textFields.get(0).sendKeys(leftText1);
		pause(2);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addButtons.get(0));

		pause(3);

		// Refresh
		uploads = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(optionImageUploads, 1));

		textFields = driver.findElements(optionTextFields);
		addButtons = driver.findElements(optionAddButtons);

		// Right
		uploads.get(1).sendKeys(rightImage1);
		pause(2);

		textFields.get(1).clear();
		textFields.get(1).sendKeys(rightText1);
		pause(2);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addButtons.get(1));

		pause(3);

		// ---------- PAIR 2 ----------

		uploads = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(optionImageUploads, 1));

		textFields = driver.findElements(optionTextFields);
		addButtons = driver.findElements(optionAddButtons);

		// Left
		uploads.get(0).sendKeys(leftImage2);
		pause(2);

		textFields.get(0).clear();
		textFields.get(0).sendKeys(leftText2);
		pause(2);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addButtons.get(0));

		pause(3);

		// Refresh
		uploads = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(optionImageUploads, 1));

		textFields = driver.findElements(optionTextFields);
		addButtons = driver.findElements(optionAddButtons);

		// Right
		uploads.get(1).sendKeys(rightImage2);
		pause(2);

		textFields.get(1).clear();
		textFields.get(1).sendKeys(rightText2);
		pause(2);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addButtons.get(1));

		pause(3);

		System.out.println("Match the Following Block created");
	}

	public void createAdvancedMatchTheFollowingBlock(

			String title, String description,

			String leftImage1, String leftText1,

			String rightImage1, String rightText1,

			String leftImage2, String leftText2,

			String rightImage2, String rightText2) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// Title
		WebElement titleBox = wait.until(ExpectedConditions.visibilityOfElementLocated(matchTitleField));

		titleBox.clear();
		titleBox.sendKeys(title);

		// Description
		WebElement descriptionBox = wait.until(ExpectedConditions.visibilityOfElementLocated(matchDescriptionField));

		descriptionBox.clear();
		descriptionBox.sendKeys(description);

		// ---------- Pair 1 ----------

		List<WebElement> uploads = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(optionImageUploads, 1));

		List<WebElement> textFields = driver.findElements(optionTextFields);

		uploads.get(0).sendKeys(leftImage1);
		pause(2);

		textFields.get(0).clear();
		textFields.get(0).sendKeys(leftText1);

		uploads.get(1).sendKeys(rightImage1);
		pause(2);

		textFields.get(1).clear();
		textFields.get(1).sendKeys(rightText1);

		pause(2);

		WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addOptionButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

		pause(3);

		// ---------- Pair 2 ----------

		uploads = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(optionImageUploads, 1));

		textFields = driver.findElements(optionTextFields);

		uploads.get(0).sendKeys(leftImage2);
		pause(2);

		textFields.get(0).clear();
		textFields.get(0).sendKeys(leftText2);

		uploads.get(1).sendKeys(rightImage2);
		pause(2);

		textFields.get(1).clear();
		textFields.get(1).sendKeys(rightText2);

		pause(2);

		addBtn = wait.until(ExpectedConditions.elementToBeClickable(addOptionButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

		pause(3);

		System.out.println("Advanced Match The Following Block Created");
	}

	public void createTextResponseBlock(String question, String description, String keywords) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Question
		WebElement questionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(textResponseQuestionField));

		questionTxt.clear();
		questionTxt.sendKeys(question);

		// Description
		WebElement descriptionTxt = wait
				.until(ExpectedConditions.visibilityOfElementLocated(textResponseDescriptionField));

		descriptionTxt.clear();
		descriptionTxt.sendKeys(description);

		// Correct Answers
		WebElement answerTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(correctAnswersField));

		answerTxt.clear();
		answerTxt.sendKeys(keywords);

		pause(1);

		System.out.println("Text Response Block created");
	}

	public void createAITextResponseBlock(String question, String description, String threshold, String answer) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement questionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(aiQuestionField));

		questionTxt.clear();
		questionTxt.sendKeys(question);

		WebElement descriptionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(aiDescriptionField));

		descriptionTxt.clear();
		descriptionTxt.sendKeys(description);

		enableAIFeedback();
		enableStandardFeedback();

		WebElement thresholdTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(thresholdValueField));

		thresholdTxt.clear();
		thresholdTxt.sendKeys(threshold);

		WebElement answerTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(aiCorrectAnswerField));

		answerTxt.clear();
		answerTxt.sendKeys(answer);

		pause(1);

		System.out.println("AI Text Response Block created");
	}

	public void createPeerEvaluationBlock(String question, String description, String peerEvaluation,
			String peerModeration, String aiThresholdTime) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Question
		WebElement questionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(peerQuestionField));

		questionTxt.clear();
		questionTxt.sendKeys(question);

		// Description
		WebElement descriptionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(peerDescriptionField));

		descriptionTxt.clear();
		descriptionTxt.sendKeys(description);

		// Peer Evaluation Needed
		WebElement peField = wait.until(ExpectedConditions.visibilityOfElementLocated(peerEvaluationNeededField));
		clearAndType(peField, peerEvaluation);

		// Peer Moderation Needed
		WebElement pmField = wait.until(ExpectedConditions.visibilityOfElementLocated(peerModerationNeededField));
		clearAndType(pmField, peerModeration);

		// AI Threshold Time
		WebElement thresholdField = wait.until(ExpectedConditions.visibilityOfElementLocated(aiThresholdTimeField));
		clearAndType(thresholdField, aiThresholdTime);

		pause(1);

		System.out.println("Peer Evaluation Block created");
	}

	public void clickGenerateAIResponses() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(generateAIResponsesButton));

		btn.click();

		pause(2);

		System.out.println("Generate AI Responses Clicked");
	}

	public void createAudioRecordingBlock(String title, String description) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Title
		WebElement titleTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(audioTitleField));

		titleTxt.clear();
		titleTxt.sendKeys(title);

		// Description
		WebElement descriptionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(audioDescriptionField));

		descriptionTxt.clear();
		descriptionTxt.sendKeys(description);

		pause(1);

		System.out.println("Audio Recording Block created");
	}

	public void createVideoRecordingBlock(String title, String description) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Title
		WebElement titleTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(videoTitleField));

		titleTxt.clear();
		titleTxt.sendKeys(title);

		// Description
		WebElement descriptionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(videoDescriptionField));

		descriptionTxt.clear();
		descriptionTxt.sendKeys(description);

		pause(1);

		System.out.println("Video Recording Block created");
	}

	public void createUploadFileBlock(String title, String description) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Title
		WebElement titleTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(uploadFileTitleField));

		titleTxt.clear();
		titleTxt.sendKeys(title);

		// Description
		WebElement descriptionTxt = wait
				.until(ExpectedConditions.visibilityOfElementLocated(uploadFileDescriptionField));

		descriptionTxt.clear();
		descriptionTxt.sendKeys(description);

		pause(1);

		System.out.println("Upload File Block created");
	}

	public void createFSFormBlock(String url, String positionLabel) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// URL
		WebElement urlTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(fsFormUrlField));

		urlTxt.clear();
		urlTxt.sendKeys(url);

		// Position Label
		WebElement positionTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(fsFormPositionLabelField));

		positionTxt.clear();
		positionTxt.sendKeys(positionLabel);

		pause(1);

		System.out.println("FS Form Block created");
	}

	public void createSurveyMonkeyBlock(String url, String positionLabel) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// URL
		WebElement urlTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(surveyMonkeyUrlField));

		urlTxt.clear();
		urlTxt.sendKeys(url);

		// Position Label
		WebElement positionTxt = wait
				.until(ExpectedConditions.visibilityOfElementLocated(surveyMonkeyPositionLabelField));

		positionTxt.clear();
		positionTxt.sendKeys(positionLabel);

		pause(1);

		System.out.println("Survey Monkey Block created");
	}

	public void createEmpathyGameBlock(String url) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement urlTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(empathyGameUrlField));

		urlTxt.clear();
		urlTxt.sendKeys(url);

		pause(1);

		System.out.println("Empathy Game Block created");
	}

}
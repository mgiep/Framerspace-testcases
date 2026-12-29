package com.framespace.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdvanceBlockPage {

	WebDriver driver;

	public AdvanceBlockPage(WebDriver driver) {
		this.driver = driver;
	}

	// ==========================
	// Locators
	// ==========================

	private By pasteBlock = By.xpath("//span[normalize-space()='Paste a block']");

	private By pasteScriptField = By.xpath("//input[@placeholder='Paste the copied script from other block']");

	private By saveBlockButton = By.xpath("//button[normalize-space()='Save Block']");

	private By gandhiBotBlock = By.xpath("//span[normalize-space()='GandhiBot']");

	private By gandhiBotTitleField = By.xpath("//input[@placeholder='Title']");

	private By comicStripBlock = By.xpath("//span[normalize-space()='Comic Strip']");

	private By comicFileUpload = By.xpath("//input[@type='file']");

	private By comicTextArea = By.xpath("//textarea[@placeholder='Comic Text']");

	private By nativeEmbedBlock = By.xpath("//span[normalize-space()='Native Embed']");

	private By nativeEmbedTitleField = By.xpath("//input[@name='title']");

	private By nativeEmbedUrlField = By.xpath("//input[@name='url']");

	private By embededCodeBlock = By.xpath("//span[normalize-space()='Embeded Code']");

	private By embededCodeTitleField = By.xpath("//input[@name='title']");

	private By embededCodeTextArea = By.xpath("//textarea[@name='embededCode']");

	private By scormBlock = By.xpath("//span[normalize-space()='SCORM']");

	private By scormCoverImage = By.xpath("//input[@type='file']");

	private By scormTitleField = By.xpath("//input[@name='title']");

	private By scormDescriptionField = By.xpath("//textarea[@name='description']");

	private By scormUrlField = By.xpath("//input[@name='url']");

	private By scormAdvanceOptions = By.xpath("//div[@role='button' and .//p[text()='Advance options:']]");

	private By scormRequiredCheckbox =
		    By.xpath("//label[normalize-space()='Mark As Required']/preceding-sibling::span");

	private By referBlock = By.xpath("//span[normalize-space()='Refer a block']");
	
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

	public void saveBlock() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement saveBlockBtn = wait.until(ExpectedConditions.elementToBeClickable(saveBlockButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBlockBtn);

		pause(1);

		System.out.println("Block saved");
	}

	// ==========================
	// Generic Select Method
	// ==========================

	public void selectYourBlock(By blockLocator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Re-expand Advanced Blocks if double-clicking the header toggled it closed
		if (driver.findElements(blockLocator).isEmpty()
				|| !driver.findElements(blockLocator).get(0).isDisplayed()) {
			java.util.List<WebElement> headers = driver.findElements(By.xpath("//*[contains(text(),'Advanced Blocks')]"));
			if (!headers.isEmpty()) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", headers.get(0));
				pause(1);
			}
		}

		WebElement block = wait.until(ExpectedConditions.elementToBeClickable(blockLocator));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", block);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", block);

		pause(1);

		System.out.println("Block selected");
	}

	// ==========================
	// Select Methods
	// ==========================

	public void selectPasteBlock() {

		selectYourBlock(pasteBlock);

		System.out.println("Paste Block selected");
	}
	
	public void selectReferBlock() {

	    selectYourBlock(referBlock);

	    System.out.println("Refer a Block selected");
	}

	// ==========================
	// Create Methods
	// ==========================

	public void createPasteBlock(String script) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement input = wait.until(ExpectedConditions.elementToBeClickable(pasteScriptField));

		input.clear();
		input.sendKeys(script);

		pause(1);

		saveBlock();

		System.out.println("Paste Block created successfully");
	}

	public void selectGandhiBotBlock() {

		selectYourBlock(gandhiBotBlock);

		System.out.println("GandhiBot Block selected");
	}

	public void createGandhiBotBlock(String title) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement titleInput = wait.until(ExpectedConditions.elementToBeClickable(gandhiBotTitleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		pause(1);

		saveBlock();

		System.out.println("GandhiBot Block created successfully");
	}

	public void selectComicStripBlock() {

		selectYourBlock(comicStripBlock);

		System.out.println("Comic Strip Block selected");
	}

	public void createComicStripWithText(String text) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement textArea = wait.until(ExpectedConditions.elementToBeClickable(comicTextArea));

		textArea.clear();
		textArea.sendKeys(text);

		pause(1);

		saveBlock();

		System.out.println("Comic Strip created successfully using text");
	}

	public void createComicStripWithImage(String imagePath) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement upload = wait.until(ExpectedConditions.presenceOfElementLocated(comicFileUpload));

		upload.sendKeys(imagePath);

		pause(2);

		saveBlock();

		System.out.println("Comic Strip created successfully using image");
	}

	public void createComicStrip(String imagePath, String text) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		if (imagePath != null && !imagePath.isEmpty()) {

			WebElement upload = wait.until(ExpectedConditions.presenceOfElementLocated(comicFileUpload));

			upload.sendKeys(imagePath);

			pause(2);
		}

		if (text != null && !text.isEmpty()) {

			WebElement textArea = wait.until(ExpectedConditions.elementToBeClickable(comicTextArea));

			textArea.clear();
			textArea.sendKeys(text);
		}

		pause(1);

		saveBlock();

		System.out.println("Comic Strip created successfully");
	}

	public void selectNativeEmbedBlock() {

		selectYourBlock(nativeEmbedBlock);

		System.out.println("Native Embed Block selected");
	}

	public void selectNativeEmbedType(String type) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		By embedType = By.xpath("//button[normalize-space()='" + type + "']");

		WebElement button = wait.until(ExpectedConditions.elementToBeClickable(embedType));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		pause(1);

		System.out.println(type + " selected");
	}

	public void createNativeEmbedBlock(String title, String embedType, String url) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement titleInput = wait.until(ExpectedConditions.elementToBeClickable(nativeEmbedTitleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		pause(1);

		selectNativeEmbedType(embedType);

		WebElement urlInput = wait.until(ExpectedConditions.elementToBeClickable(nativeEmbedUrlField));

		urlInput.clear();
		urlInput.sendKeys(url);

		pause(1);

		saveBlock();

		System.out.println("Native Embed Block created successfully");
	}

	public void selectEmbededCodeBlock() {

		selectYourBlock(embededCodeBlock);

		System.out.println("Embeded Code Block selected");
	}

	public void createEmbededCodeBlock(String title, String embededCode) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement titleInput = wait.until(ExpectedConditions.elementToBeClickable(embededCodeTitleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		WebElement codeInput = wait.until(ExpectedConditions.elementToBeClickable(embededCodeTextArea));

		codeInput.clear();
		codeInput.sendKeys(embededCode);

		pause(1);

		saveBlock();

		System.out.println("Embeded Code Block created successfully");
	}

	public void selectScormBlock() {

		selectYourBlock(scormBlock);

		System.out.println("SCORM Block selected");
	}

	public void createScormBlock(String imagePath, String title, String description, String launchUrl) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement upload = wait.until(ExpectedConditions.presenceOfElementLocated(scormCoverImage));

		upload.sendKeys(imagePath);

		pause(2);

		WebElement titleInput = wait.until(ExpectedConditions.elementToBeClickable(scormTitleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		WebElement descInput = wait.until(ExpectedConditions.elementToBeClickable(scormDescriptionField));

		descInput.clear();
		descInput.sendKeys(description);

		WebElement urlInput = wait.until(ExpectedConditions.elementToBeClickable(scormUrlField));

		urlInput.clear();
		urlInput.sendKeys(launchUrl);

		pause(1);

//		saveBlock();

		System.out.println("SCORM Block created successfully");
	}

	public void clickScormAdvanceOptions() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement option = wait.until(ExpectedConditions.elementToBeClickable(scormAdvanceOptions));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", option);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);

		pause(1);

		System.out.println("SCORM Advance Options expanded");
	}

public void markScormAsRequired() {

    clickScormAdvanceOptions();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    WebElement checkbox = wait.until(
            ExpectedConditions.elementToBeClickable(scormRequiredCheckbox));

    ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", checkbox);

    pause(1);

    System.out.println("SCORM marked as required");
}
}
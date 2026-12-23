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

public class MediaBlockPage {

	WebDriver driver;

	public MediaBlockPage(WebDriver driver) {
		this.driver = driver;
	}

	// ==========================
	// Locators
	// ==========================

	private By saveBlockButton = By.xpath("//button[normalize-space()='Save Block']");

	private By imagesBlock = By.xpath("(//span[normalize-space()='Images'])[last()]");
	
	private By imagePreview = By.cssSelector("div.addImage img.imageBlock-imageUpload");

	private By imageSaveButton = By.xpath("//div[contains(@class,'addImage')]//button[normalize-space()='Save']");

	private By imageTextField = By.xpath("//input[@placeholder='Add Text']");

	private By imageUploadField = By.xpath("//input[@type='file' and @accept='image/*']");

	private By webBookmarksBlock = By.xpath("//span[normalize-space()='Web Bookmarks']");

	private By webBookmarkUrlField = By.xpath("//input[@placeholder='Type or paste a URL for embedding']");

	private By getContentButton = By.xpath("//button[normalize-space()='Get Content']");

	private By webBookmarkSaveButton = By.xpath("//button[normalize-space()='Save block' or normalize-space()='Save Block']");

	private By videoBlock = By.xpath("//span[normalize-space()='Video']");

	private By videoTitleField = By.xpath("//input[@placeholder='Title']");

	private By videoUploadField = By.xpath("//input[@type='file' and contains(@accept,'video')]");

	private By videoSaveButton = By.xpath("//button[normalize-space()='Save Block']");

	private By audioBlock = By.xpath("//span[normalize-space()='Audio']");

	private By audioTitleField = By.xpath("//input[@placeholder='Title']");

	private By audioUploadField = By.xpath("//input[@type='file' and contains(@accept,'audio')]");

	private By audioSaveButton = By.xpath("//button[normalize-space()='Save Block']");

	private By fileBlock = By.xpath("//span[normalize-space()='File']");

	private By fileTitleField = By.xpath("//input[@placeholder='Title']");

	private By fileUploadField = By.xpath("//input[@type='file' and contains(@accept,'application/pdf')]");

	private By fileSaveButton = By.xpath("//button[normalize-space()='Save Block']");

	private By gifBlock = By.xpath("//span[normalize-space()='GIF']");

	private By gifSearchField = By.xpath("//input[@placeholder='Search for gifs']");

	private By gifImages = By.xpath(
			"//img[contains(translate(@alt,'GIF','gif'),'gif') or contains(@src,'giphy') or contains(@src,'tenor')]");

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

		WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(saveBlockButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBtn);

		pause(1);

		System.out.println("Block saved");
	}

	// ==========================
	// Generic Select Method
	// ==========================

	public void selectYourBlock(By blockLocator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// If Media Blocks accordion collapsed on double-toggle, expand it automatically
		if (driver.findElements(blockLocator).isEmpty()
				|| !driver.findElements(blockLocator).get(0).isDisplayed()) {
			List<WebElement> mediaHeaders = driver.findElements(By.xpath("//*[contains(text(),'Media Blocks')]"));
			if (!mediaHeaders.isEmpty()) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", mediaHeaders.get(0));
				pause(1);
			}
		}

		WebElement block = wait.until(ExpectedConditions.presenceOfElementLocated(blockLocator));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", block);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", block);

		pause(1);

		System.out.println("Block selected");
	}

	public void selectImagesBlock() {
		selectYourBlock(imagesBlock);
		System.out.println("Images Block selected");
	}

	public void selectAudioBlock() {
		selectYourBlock(audioBlock);
		System.out.println("Audio Block selected");
	}

	public void selectFileBlock() {
		selectYourBlock(fileBlock);
		System.out.println("File Block selected");
	}

	public void selectGifBlock() {
		selectYourBlock(gifBlock);
		System.out.println("GIF Block selected");
	}

	public void createImageBlock(String imagePath) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement upload = wait.until(ExpectedConditions.presenceOfElementLocated(imageUploadField));

		upload.sendKeys(imagePath);

		pause(2);

		WebElement save = wait.until(ExpectedConditions.elementToBeClickable(imageSaveButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);

		pause(1);

		System.out.println("Image Block created successfully");
	}
	
	public void createImageBlock(String text, String imagePath) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		if (text != null && !text.isEmpty()) {
			WebElement textBox = wait.until(ExpectedConditions.elementToBeClickable(imageTextField));
			textBox.clear();
			textBox.sendKeys(text);
		}

		if (imagePath != null && !imagePath.isEmpty()) {
			WebElement upload = wait.until(ExpectedConditions.presenceOfElementLocated(imageUploadField));
			upload.sendKeys(imagePath);

			// Wait until CloudFront upload completes and the preview image appears
			wait.until(ExpectedConditions.visibilityOfElementLocated(imagePreview));
		}

		WebElement save = wait.until(ExpectedConditions.elementToBeClickable(imageSaveButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", save);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);

		pause(2);

		System.out.println("Image Block created successfully");
	}

	public void selectWebBookmarksBlock() {
		selectYourBlock(webBookmarksBlock);
		System.out.println("Web Bookmarks Block selected");
	}

	public void createWebBookmarksBlock(String url) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement urlInput = wait.until(ExpectedConditions.elementToBeClickable(webBookmarkUrlField));

		urlInput.clear();
		urlInput.sendKeys(url);

		pause(1);

		WebElement getContent = wait.until(ExpectedConditions.elementToBeClickable(getContentButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", getContent);

		pause(2);

		WebElement save = wait.until(ExpectedConditions.elementToBeClickable(webBookmarkSaveButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);

		pause(2);

		System.out.println("Web Bookmark created successfully");
	}

	public void selectVideoBlock() {
		selectYourBlock(videoBlock);
		System.out.println("Video Block selected");
	}

	public void createVideoBlock(String title, String videoPath) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement titleInput = wait.until(ExpectedConditions.elementToBeClickable(videoTitleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		WebElement upload = wait.until(ExpectedConditions.presenceOfElementLocated(videoUploadField));

		upload.sendKeys(videoPath);

		pause(2);

		WebElement save = wait.until(ExpectedConditions.elementToBeClickable(videoSaveButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);

		pause(2);

		System.out.println("Video Block created successfully");
	}

	public void createAudioBlock(String title, String audioPath) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement titleInput = wait.until(ExpectedConditions.elementToBeClickable(audioTitleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		WebElement upload = wait.until(ExpectedConditions.presenceOfElementLocated(audioUploadField));

		upload.sendKeys(audioPath);

		pause(2);

		WebElement save = wait.until(ExpectedConditions.elementToBeClickable(audioSaveButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);

		pause(2);

		System.out.println("Audio Block created successfully");
	}

	public void createFileBlock(String title, String filePath) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement titleInput = wait.until(ExpectedConditions.elementToBeClickable(fileTitleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		WebElement upload = wait.until(ExpectedConditions.presenceOfElementLocated(fileUploadField));

		upload.sendKeys(filePath);

		pause(2);

		WebElement save = wait.until(ExpectedConditions.elementToBeClickable(fileSaveButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);

		pause(2);

		System.out.println("File Block created successfully");
	}

	public void createGifBlock(String keyword) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		// Search GIF
		WebElement search = wait.until(ExpectedConditions.elementToBeClickable(gifSearchField));

		search.clear();
		search.sendKeys(keyword, Keys.ENTER);

		pause(3); // Wait for Giphy results

		// Get all GIFs
		List<WebElement> gifs = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(gifImages));

		if (gifs.size() >= 4) {

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", gifs.get(3));

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", gifs.get(3));

			pause(2);

			// Click Save Block if present after selecting a GIF
			List<WebElement> saveBtns = driver.findElements(saveBlockButton);
			if (!saveBtns.isEmpty() && saveBtns.get(0).isDisplayed()) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBtns.get(0));
				pause(1);
			}

			System.out.println("4th GIF selected successfully");
		} else {
			throw new RuntimeException("Less than 4 GIFs found.");
		}
	}
}
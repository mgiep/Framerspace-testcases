package com.framespace.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CourseEditorPage {

	WebDriver driver;

	public CourseEditorPage(WebDriver driver) {
		this.driver = driver;
	}

	// ==========================
	// LOCATORS
	// ==========================

	// View & Edit Course Icon
	By viewAndEditCourse = By.xpath("//button[@aria-label='Edit course profile']");

	// Add Block (+) Button
	By addBlockButton = By.xpath("//button[@aria-label='Create Block']");

	// Basic Blocks Header
	By basicBlocksHeader = By.xpath("//*[contains(text(),'Basic Blocks')]");

	private By advancedBlocksHeader = By.xpath("//*[contains(text(),'Advanced Blocks')]");

	// Media Blocks Header
	private By mediaBlocksHeader = By.xpath("//*[contains(text(),'Media Blocks')]");

	private By userInputBlocksHeader = By.xpath("//*[contains(text(),'User Input Blocks')]");

	// ==========================
	// UTIL
	// ==========================

	private void pause(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	// ==========================
	// ACTIONS
	// ==========================

	public void openCourseEditor() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement editBtn = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Edit course profile']")));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", editBtn);

		pause(3);

		System.out.println("Course editor opened");
	}

	public void clickBasicBlocks() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement basicBlocks = wait.until(ExpectedConditions.elementToBeClickable(basicBlocksHeader));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", basicBlocks);

		pause(2);

		System.out.println("Basic Blocks clicked");
	}

	public void clickViewAsEditor() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement editorBtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='View as an Editor']")));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", editorBtn);

		pause(2);

		System.out.println("View As Editor clicked");
	}

	public void switchToNewTab() {

		String currentWindow = driver.getWindowHandle();

		for (String window : driver.getWindowHandles()) {
			if (!window.equals(currentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		System.out.println("Switched to New Tab");
		System.out.println("New URL = " + driver.getCurrentUrl());
	}

	public void clickAddBlock() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement addBtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Create Block']")));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

		pause(2);

		System.out.println("Create Block button clicked");
	}

	public void clickAdvancedBlocks() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement advancedBlocks = wait.until(ExpectedConditions.elementToBeClickable(advancedBlocksHeader));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", advancedBlocks);

		pause(2);

		System.out.println("Advanced Blocks clicked");
	}

	public void clickMediaBlocks() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement mediaBlocks = wait.until(ExpectedConditions.elementToBeClickable(mediaBlocksHeader));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", mediaBlocks);

		pause(2);

		System.out.println("Media Blocks clicked");
	}

	public void clickUserInputBlocks() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement userInput = wait.until(ExpectedConditions.elementToBeClickable(userInputBlocksHeader));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", userInput);

		pause(2);

		System.out.println("User Input Blocks clicked");
	}
}
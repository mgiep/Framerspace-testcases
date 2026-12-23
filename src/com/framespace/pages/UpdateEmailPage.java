package com.framespace.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UpdateEmailPage {

	WebDriver driver;
	WebDriverWait wait;

	public UpdateEmailPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Profile Icon & Dropdown Menu
	By profileIcon = By.cssSelector("[aria-label*='profile' i]");
	By profileMenu = By.cssSelector("ul[role='menu']");
	By updateEmailOption = By
			.xpath("//ul[@role='menu']//li[contains(@class,'profileList') and normalize-space()='Update Email']");

	// Email Field inside popup
	By emailField = By.xpath("//input[@placeholder='Email']");

	// Save Email Button
	By saveEmailButton = By.xpath("//button[contains(text(),'Save Email')]");

	// Success & Error Messages
	By successMessage = By.xpath("//*[contains(text(),'Your email has been successfully updated')]");
	By existingEmailError = By.xpath("//*[contains(text(),'The email is already being used by other user')]");

	public void openUpdateEmailPopup() {
		// 1. Real user mouse click on Profile icon so dropdown opens
		WebElement profile = wait.until(ExpectedConditions.visibilityOfElementLocated(profileIcon));
		new Actions(driver).moveToElement(profile).click().perform();
		System.out.println("Profile clicked");

		// 2. Wait for the dropdown menu to open
		wait.until(ExpectedConditions.visibilityOfElementLocated(profileMenu));

		// 3. Click 'Update Email' from the visible dropdown list
		WebElement updateEmail = wait.until(ExpectedConditions.elementToBeClickable(updateEmailOption));
		updateEmail.click();
		System.out.println("Update Email clicked");
	}

	private void pause(int seconds) {
		try {
			Thread.sleep(seconds * 1000L);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	public void updateEmail(String email) {
		WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));

		emailInput.click();
		emailInput.sendKeys(Keys.CONTROL + "a");
		emailInput.sendKeys(Keys.BACK_SPACE);
		emailInput.sendKeys(email);

		System.out.println("New Email Entered: " + email);
		pause(1);
	}

	public void saveEmail() {
		WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(saveEmailButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBtn);
		System.out.println("Save Email clicked");
	}

	public boolean isEmailUpdatedSuccessfully() {
		try {
			WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(15));
			return longWait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isExistingEmailErrorDisplayed() {
		try {
			WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(15));
			return longWait.until(ExpectedConditions.visibilityOfElementLocated(existingEmailError)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
}
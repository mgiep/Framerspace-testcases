package com.framespace.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PopupPage {

	private WebDriver driver;

	public PopupPage(WebDriver driver) {
		this.driver = driver;
	}

	// ==========================
	// LOCATORS
	// ==========================

	private By resumeDialog = By.xpath("//div[@role='dialog' and contains(@class,'MuiDialog-paper')]");
	private By closeIconButton = By.xpath(
			"//div[@role='dialog']//button[@aria-label='Close' or .//*[name()='svg' and @data-testid='CloseIcon']]");
	private By startOverButton = By.xpath("//div[@role='dialog']//button[normalize-space()='No, Start over']");
	private By resumeButton = By.xpath("//div[@role='dialog']//button[normalize-space()='Yes, Resume']");

	// ==========================
	// UTILS
	// ==========================

	private void sleep(int seconds) {
		try {
			Thread.sleep(seconds * 1000L);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	// ==========================
	// ACTIONS
	// ==========================

	public boolean isPopupDisplayed() {
		List<WebElement> dialogs = driver.findElements(resumeDialog);
		return !dialogs.isEmpty() && dialogs.get(0).isDisplayed();
	}

	public void clickCloseIcon() {
		WebElement closeBtn = new WebDriverWait(driver, Duration.ofSeconds(3))
				.until(ExpectedConditions.elementToBeClickable(closeIconButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtn);
		waitForPopupToDisappear();
		System.out.println("Clicked 'Close (X)' icon on popup.");
	}

	public void clickStartOver() {
		WebElement startOver = new WebDriverWait(driver, Duration.ofSeconds(3))
				.until(ExpectedConditions.elementToBeClickable(startOverButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", startOver);
		waitForPopupToDisappear();
		System.out.println("Clicked 'No, Start over' button on popup.");
	}

	public void clickResume() {
		WebElement resume = new WebDriverWait(driver, Duration.ofSeconds(3))
				.until(ExpectedConditions.elementToBeClickable(resumeButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", resume);
		waitForPopupToDisappear();
		System.out.println("Clicked 'Yes, Resume' button on popup.");
	}

	public void waitForPopupToDisappear() {
		try {
			new WebDriverWait(driver, Duration.ofMillis(1500))
					.until(ExpectedConditions.invisibilityOfElementLocated(resumeDialog));
		} catch (Exception ignored) {
		}
	}

	/**
	 * Checks and dismisses up to maxPopups modals if present, then applies a
	 * 2-second stabilization delay before navigating to Advance menu.
	 */

	public void closeAllPopups(int maxPopups) {
		// 1. Wait up to 4 seconds for the first post-login popup to appear
		try {
			new WebDriverWait(driver, Duration.ofSeconds(4))
					.until(ExpectedConditions.visibilityOfElementLocated(resumeDialog));
		} catch (Exception ignored) {
		}

		// 2. Close all stacked popups one by one
		for (int i = 0; i < maxPopups; i++) {
			if (isPopupDisplayed()) {
				List<WebElement> closeBtns = driver.findElements(closeIconButton);
				if (!closeBtns.isEmpty() && closeBtns.get(0).isDisplayed()) {
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtns.get(0));
					System.out.println("Dismissed popup #" + (i + 1) + " using 'Close' button.");
				} else {
					List<WebElement> fallback = driver.findElements(startOverButton);
					if (!fallback.isEmpty() && fallback.get(0).isDisplayed()) {
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", fallback.get(0));
						System.out.println("Dismissed popup #" + (i + 1) + " using 'No, Start over' button.");
					}
				}
				waitForPopupToDisappear();
				sleep(1); // Let the next stacked popup animate in
			} else {
				break;
			}
		}

		// 3. Ensure any Material-UI backdrop overlay is completely gone before clicking
		// Profile
		try {
			new WebDriverWait(driver, Duration.ofSeconds(3))
					.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".MuiBackdrop-root")));
		} catch (Exception ignored) {
		}

		sleep(1);
		System.out.println("Stabilization delay applied (2s).");
	}

	public void closeAllPopups() {
		closeAllPopups(2);
	}
}
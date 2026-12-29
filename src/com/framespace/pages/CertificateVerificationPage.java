package com.framespace.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CertificateVerificationPage {

	WebDriver driver;

	public CertificateVerificationPage(WebDriver driver) {
		this.driver = driver;
	}

	// Login locators
	By email = By.id("email");
	By password = By.id("password");
	By loginButton = By.xpath("//button[contains(text(),'Login')]");

	// Popup
	By resumePopupClose = By.xpath("//button[.//*[contains(@data-testid,'CloseIcon')]]");

	// Advanced & Menu Locators
	By advancedDropdown = By.xpath(
			"//*[contains(@class,'advancedOption') or contains(text(),'Advanced') or contains(@id,'advanced') or @aria-label='Advanced']");

	By verifyCertificate = By.xpath(
			"//*[(self::div or self::li or self::span or self::a or self::p) and normalize-space()='Verify Certificate']");

	// Certificate Modal Locators (Matched directly from actual DOM)
	By certificateModal = By.cssSelector(".certificate-verification-popup");
	By certificateName = By.id("certificate-holder-name");
	By verificationCode = By.id("certificate-verification-code");
	By verifyButton = By.cssSelector(".certificate-verify-button");

	// Success message
	By successMessage = By
			.xpath("//*[contains(text(),'The certificate with the provided verification code and the name exists.')]");

	public void handlePopups() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(resumePopupClose));
			try {
				closeBtn.click();
			} catch (Exception clickEx) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtn);
			}
			System.out.println("Resume popup closed");
		} catch (Exception e) {
			System.out.println("No popup found");
		}
	}

	public void openVerifyCertificate() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// 1. Open Advanced dropdown
		WebElement advanceMenu = wait.until(ExpectedConditions.elementToBeClickable(advancedDropdown));
		try {
			advanceMenu.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", advanceMenu);
		}
		System.out.println("Advanced menu clicked");

		// 2. Click Verify Certificate
		WebElement verifyCert = wait.until(ExpectedConditions.elementToBeClickable(verifyCertificate));
		try {
			verifyCert.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", verifyCert);
		}
		System.out.println("Verify Certificate clicked");

		// 3. Ensure the verification modal popup is visible
		wait.until(ExpectedConditions.visibilityOfElementLocated(certificateModal));
	}

	public void enterCertificateName(String name) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(certificateName));
		input.clear();
		input.sendKeys(name);
	}

	public void enterVerificationCode(String code) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(verificationCode));
		input.clear();
		input.sendKeys(code);
	}

	public void clickVerify() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement verifyBtn = wait.until(ExpectedConditions.elementToBeClickable(verifyButton));
		try {
			verifyBtn.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", verifyBtn);
		}
	}

	public boolean isVerificationSuccessful() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
}
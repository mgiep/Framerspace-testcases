package com.framespace.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ResumeCoursePage {

	WebDriver driver;

	public ResumeCoursePage(WebDriver driver) {
		this.driver = driver;
	}

	// Modal popup: "Yes, Resume"
	By resumeModalButton = By.xpath("//button[normalize-space()='Yes, Resume' or contains(text(),'Resume')]");

	// Flexible locators for "Resume top course" button
	By resumeTopCourseButtons = By.xpath(
			"//button[@aria-label='Resume top course' or @aria-label='Resume' or contains(normalize-space(),'Resume') or contains(@class,'resume')]"
	);

	// Navigation & dialog controls
	By homeButton = By.cssSelector("button[aria-label='Home']");
	By closeButton = By.cssSelector("button[aria-label='Close'], button[.//*[contains(@data-testid,'CloseIcon')]]");

	// Verification locators for resumed course view
	By courseModules = By.xpath("//button[contains(@class,'MuiButton-root') and (contains(.,'भाग') or contains(.,'Part') or contains(.,'Module'))]");
	By courseContainer = By.cssSelector("div[class*='course-player'], div[class*='CourseDetail'], div.MuiContainer-root");

	public void pause(int seconds) {
		try {
			Thread.sleep(seconds * 1000L);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	public boolean clickYesResumeModalIfPresent() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement modalBtn = wait.until(ExpectedConditions.elementToBeClickable(resumeModalButton));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", modalBtn);
			System.out.println("Step 7: Clicked 'Yes, Resume' modal");
			
			// Stay 3 seconds so the course transition completes
			pause(3);
			return true;
		} catch (Exception e) {
			System.out.println("Resume modal not present or skipped, checking dashboard button");
			return false;
		}
	}

	public void clickCloseIfPresent() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
			WebElement close = wait.until(ExpectedConditions.elementToBeClickable(closeButton));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", close);
			System.out.println("Close button clicked");
			pause(2);
		} catch (Exception e) {
			System.out.println("No dialog to close");
		}
	}

	public void clickResumeTopCourse() {
		String currentWindow = driver.getWindowHandle();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		try {
			WebElement resumeBtn = wait.until(ExpectedConditions.elementToBeClickable(resumeTopCourseButtons));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", resumeBtn);
			pause(1);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", resumeBtn);
			System.out.println("Clicked 'Resume top course' button on dashboard");
			
			// Stay 3-4 seconds to allow course screen/new tab to render
			pause(4);

			// If it opened in a new tab, switch over
			for (String windowHandle : driver.getWindowHandles()) {
				if (!windowHandle.equals(currentWindow)) {
					driver.switchTo().window(windowHandle);
					System.out.println("Switched to course player window");
					pause(2);
					break;
				}
			}

		} catch (Exception e) {
			System.out.println("'Resume top course' button not clickable or already inside course: " + e.getMessage());
		}
	}

	public boolean isCoursePageLoaded() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			boolean urlChanged = wait.until(d -> {
				String url = d.getCurrentUrl().toLowerCase();
				return url.contains("/course") || url.contains("/learn") || url.contains("/player") || url.contains("/module");
			});
			if (urlChanged) {
				return true;
			}

			List<WebElement> modules = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(courseModules));
			return !modules.isEmpty() && modules.get(0).isDisplayed();

		} catch (Exception e) {
			try {
				return driver.findElement(courseContainer).isDisplayed();
			} catch (Exception ex) {
				return false;
			}
		}
	}

	public void clickHome() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement home = wait.until(ExpectedConditions.elementToBeClickable(homeButton));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", home);
			System.out.println("Home clicked");
			pause(2);
		} catch (Exception e) {
			System.out.println("Home button not clickable or not present");
		}
	}
}
package com.framespace.pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCoursePage {
    WebDriver driver;

    public CreateCoursePage(WebDriver driver) {
    	 this.driver = driver;
	}
//    }

    // Login elements
    By loginButton = By.cssSelector(".buttonMain.null.secondary.undefined");
    By emailField = By.id("email");
    By passwordField = By.id("password");
    By submitLogin = By.cssSelector("button[type='submit']");
    // Popups
    By popupResumeYes = By.xpath("//button[text()='YES, RESUME']");
    By popupStartOverNo = By.xpath("//button[text()='NO, START OVER']");
    By popupClose = By.cssSelector(".popup-close");

    // Advanced dropdown
    By advancedDropdown = By.cssSelector(".advancedOption");
    By createNewCourseOption = By.cssSelector(".profileList.MuiBox-root.css-0");

    // Course creation modal
    By courseNameField = By.id(":r1a:");
    By privacyDropdown = By.id("fs-privacy");
    By cohortDropdown = By.id("cohort-visibilty");
    By audienceDropdown = By.id("select-audience");
    By languageDropdown = By.id("combo-box-demo");
    By durationField = By.id(":r1g:");

    // Toggles
    By discussionToggle = By.xpath("(//div[contains(@class,'toggle')])[1]");
    By dashboardToggle = By.xpath("(//div[contains(@class,'toggle')])[2]");
    By certificationToggle = By.xpath("(//div[contains(@class,'toggle')])[3]");

    // Certification dropdowns
    By primaryCertDropdown = By.id("certification");
    By secondaryCertDropdown = By.id("signatory");

    // Save button
    By saveButton = By.cssSelector("button.save_cohort_button");

    // Actions
    public void login(String email, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".buttonMain.null.secondary.undefined"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".advancedOption")));
    }

    public void handlePopups() {
        try {
            if (driver.findElements(popupResumeYes).size() > 0) {
                driver.findElement(popupResumeYes).click();
            }
            if (driver.findElements(popupStartOverNo).size() > 0) {
                driver.findElement(popupStartOverNo).click();
            }
            if (driver.findElements(popupClose).size() > 0) {
                driver.findElement(popupClose).click();
            }
        } catch (Exception e) {
            System.out.println("Popups not found or already closed.");
        }
    }

    public void openCourseCreation() {
//    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".advancedOption")));
        driver.findElement(advancedDropdown).click();
        driver.findElement(createNewCourseOption).click();
    }

    public void fillCourseDetails(String courseName, String privacy, String cohort, String audience,
            String language, String duration,
            boolean enableDiscussion, boolean enableDashboard, boolean enableCertification,
            int primaryCertIndex, int secondaryCertIndex) {

	driver.findElement(courseNameField).sendKeys(courseName);
	new Select(driver.findElement(privacyDropdown)).selectByVisibleText(privacy);
	new Select(driver.findElement(cohortDropdown)).selectByVisibleText(cohort);
	new Select(driver.findElement(audienceDropdown)).selectByVisibleText(audience);
	new Select(driver.findElement(languageDropdown)).selectByVisibleText(language);
	driver.findElement(durationField).sendKeys(duration);
	
	if (enableDiscussion) driver.findElement(discussionToggle).click();
	if (enableDashboard) driver.findElement(dashboardToggle).click();
	if (enableCertification) {
	driver.findElement(certificationToggle).click();
	new Select(driver.findElement(primaryCertDropdown)).selectByIndex(primaryCertIndex);
	new Select(driver.findElement(secondaryCertDropdown)).selectByIndex(secondaryCertIndex);
	}
	}

    public void saveCourse() {
        driver.findElement(saveButton).click();
    }

//	public void fillCourseDetails(String string, String string2, String string3, String string4, String string5,
//			String string6, boolean b, boolean c, boolean d, int i, int j) {
//		// TODO Auto-generated method stub
//		
//	}
}
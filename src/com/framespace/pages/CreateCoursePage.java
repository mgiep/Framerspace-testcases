package com.framespace.pages;

import java.time.Duration;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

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
    By popupResumeYes =
            By.xpath("//button[contains(.,'Yes, Resume')]");

    By popupStartOverNo =
            By.xpath("//button[contains(.,'No, Start Over')]");
    By popupClose = By.xpath("//button[.//svg[@data-testid='CloseIcon']]");

    // Advanced dropdown
    By advancedDropdown = By.cssSelector(".advancedOption");
    By createNewCourseOption =
    	    By.xpath("//*[contains(text(),'Create New Course')]");

    // Course creation modal
//    By courseNameField = By.id(":r1a:");
    By courseNameField = By.name("title");
    By courseDescription =
            By.xpath("//div[contains(@class,'ql-editor')]");
    By privacyDropdown = By.id("fs-privacy");
    By cohortDropdown = By.id("cohort-visibilty");
    By audienceDropdown = By.id("select-audience");
    By languageDropdown = By.id("combo-box-demo");
//    By durationField = By.id(":r1g:");
    By durationField = By.name("durationHour");

    // Toggles
    By discussionToggle =
            By.xpath("//span[text()='Show Discussion Forum']");

    By dashboardToggle =
            By.xpath("//span[text()='Enable Learner Dashboard']");

    By certificationToggle =
            By.xpath("//span[text()='Enable Certification']");

    // Certification dropdowns
    By primaryCertDropdown = By.id("certification");
    By secondaryCertDropdown = By.id("signatory");

    // Save button
    By saveButton = By.cssSelector("button.save_cohort_button"); 
    
    // for test case fail 
//    By saveButton = By.cssSelector("button.wrong-button");
    
    By successToast =
            By.xpath("//*[contains(text(),'successfully')]");
    
    By managedCourse =
            By.xpath("//div[contains(@class,'profileList') and normalize-space()='Managed Courses']");
    By editCourseButton = By.xpath("//button[@aria-label='Edit course profile']");

    // Actions
    public void login(String email, String password) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailField));

        WebElement passwordInput = driver.findElement(passwordField);

        emailInput.clear();
        emailInput.sendKeys(email);

        passwordInput.clear();
        passwordInput.sendKeys(password);

        // Trigger blur event
        passwordInput.sendKeys(Keys.TAB);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement loginBtn = driver.findElement(submitLogin);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", loginBtn);
    }

   public void handlePopups() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    try {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(.,'Do you want to resume your course?')]")));

        WebElement closeBtn =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[.//*[contains(@data-testid,'CloseIcon')]]")));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", closeBtn);

        System.out.println("Resume popup closed");

    } catch (Exception e) {
        System.out.println("Resume popup not found");
    }
}
   public void openCourseCreation() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    WebElement advanceMenu =
            wait.until(ExpectedConditions.visibilityOfElementLocated(advancedDropdown));

    ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", advanceMenu);

    System.out.println("Advanced menu clicked");

    pause(3);

    System.out.println("Create Course found: " +
            driver.findElements(
                    By.xpath("//*[contains(text(),'Create New Course')]")
            ).size());

    WebElement createCourse =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Create New Course')]")));

    ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", createCourse);

    System.out.println("Create Course clicked");

    pause(3);
}
   
   private void pause(int seconds) {
	    try {
	        Thread.sleep(seconds * 1000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	}
   
   public void fillCourseDetails(String courseName, String description, String privacy, String cohort, String audience,
        String language, String duration,
        boolean enableDiscussion, boolean enableDashboard, boolean enableCertification,
        int primaryCertIndex, int secondaryCertIndex) {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    JavascriptExecutor js = (JavascriptExecutor) driver; // ✅ declared ONCE here only

    // Course Name
    WebElement courseField = wait.until(ExpectedConditions.elementToBeClickable(courseNameField));
    courseField.click();
    pause(1);
    js.executeScript("arguments[0].value = '';", courseField);
    for (char c : courseName.toCharArray()) {
        courseField.sendKeys(String.valueOf(c));
    }
    js.executeScript(
        "var nativeInputValueSetter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;" +
        "nativeInputValueSetter.call(arguments[0], arguments[1]);" +
        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
        courseField, courseName
    );
    pause(1);
    System.out.println("Course name value = " + courseField.getAttribute("value"));

    // Description
    WebElement descriptionField = wait.until(ExpectedConditions.visibilityOfElementLocated(courseDescription));
    descriptionField.click();
    pause(1);
    descriptionField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
    descriptionField.sendKeys(Keys.DELETE);
    pause(1);
    descriptionField.sendKeys(description);
    pause(1);

    // Privacy Dropdown
    driver.findElement(privacyDropdown).click();
    wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//li[text()='" + privacy + "']"))).click();

    // Duration
    WebElement durationInput =
            wait.until(ExpectedConditions.visibilityOfElementLocated(durationField));

    durationInput.sendKeys(Keys.CONTROL + "a");
    durationInput.sendKeys(Keys.DELETE);
    durationInput.sendKeys(duration);
    pause(1);

    // Cohort
    driver.findElement(cohortDropdown).click();
    wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//li[text()='" + cohort + "']"))).click();

    // Audience
    driver.findElement(audienceDropdown).click();
    wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//li[contains(.,'" + audience + "')]"))).click();
    driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);
    pause(1);

    // Language
    WebElement languageInput = wait.until(ExpectedConditions.visibilityOfElementLocated(languageDropdown));
    js.executeScript("arguments[0].scrollIntoView(true);", languageInput); // ✅ reusing js
    languageInput.sendKeys(language);
    pause(1);
    wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//li[contains(.,'" + language + "')]"))).click();
    pause(1);

    System.out.println(driver.findElements(By.cssSelector("input.MuiSwitch-input")).size());

    // Toggles — reusing same js variable ✅
    if (enableDiscussion) {
        js.executeScript("arguments[0].click();",
                wait.until(ExpectedConditions.elementToBeClickable(discussionToggle)));
        pause(1);
    }
    if (enableDashboard) {
        js.executeScript("arguments[0].click();",
                wait.until(ExpectedConditions.elementToBeClickable(dashboardToggle)));
        pause(1);
    }
    if (enableCertification) {
        js.executeScript("arguments[0].click();",
                wait.until(ExpectedConditions.elementToBeClickable(certificationToggle)));
        pause(1);
    }
    pause(1);
}
   
   public void updateCourseDetails(
	        String courseName,
	        String description,
	        String duration) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    // Course Name
	    WebElement courseField = wait.until(
	            ExpectedConditions.elementToBeClickable(courseNameField));

	    courseField.sendKeys(Keys.CONTROL + "a");
	    courseField.sendKeys(Keys.DELETE);
	    courseField.sendKeys(courseName);

	    // Description
	    WebElement descriptionField = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(courseDescription));

	    descriptionField.sendKeys(Keys.CONTROL + "a");
	    descriptionField.sendKeys(Keys.DELETE);
	    descriptionField.sendKeys(description);

	    // Duration
	    WebElement durationInput = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(durationField));

	    durationInput.sendKeys(Keys.CONTROL + "a");
	    durationInput.sendKeys(Keys.DELETE);
	    durationInput.sendKeys(duration);
	}
   public void saveCourse() {
	   
	   // create error line for test
	   
//	   int x = 10 / 0;

	    pause(1);

	    WebElement save =
	            driver.findElement(saveButton);
	    
	    
	    // error line for test error for listner
	    
//	    ((JavascriptExecutor)driver)
//        .executeScript("arguments[0].click();", save);

	    ((JavascriptExecutor)driver)
	            .executeScript("arguments[0].scrollIntoView(true);", save);

	    pause(1);

	    ((JavascriptExecutor)driver)
	            .executeScript("arguments[0].click();", save);
	}
   
   public void openManagedCourses() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    WebElement advanceMenu =
	            wait.until(ExpectedConditions.visibilityOfElementLocated(advancedDropdown));

	    ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", advanceMenu);

	    pause(3);

	    WebElement managed =
	            wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[contains(text(),'Managed Courses')]")));

	    ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", managed);

	    pause(1);
	}
   public void editCourse() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement edit =
	            wait.until(ExpectedConditions.elementToBeClickable(editCourseButton));

	    ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", edit);

	    pause(2);
	}
//	public void fillCourseDetails(String string, String string2, String string3, String string4, String string5,
//			String string6, boolean b, boolean c, boolean d, int i, int j) {
//		// TODO Auto-generated method stub
//		
//	}
}
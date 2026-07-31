package com.framespace.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;

public class ManageCoursePage {

	private WebDriver driver;

	public ManageCoursePage(WebDriver driver) {
		this.driver = driver;
	}

	// ==========================
	// LOCATORS
	// ==========================

	// Advanced Menu
	private By advanceMenu = By.cssSelector("div[aria-label='Advanced']");

	// Managed Courses
	private By managedCourses = By.xpath("//div[normalize-space()='Managed Courses']");

	// Copy Course Link
	private By copyCourseLinkButton = By.cssSelector("button[aria-label='Copy Course Link']");

	// View Course
	private By viewCourseButton = By.cssSelector("button[aria-label='View Course']");

	// Assessment Dashboard
	private By assessmentDashboardButton = By.cssSelector("button[aria-label='Assessment Dashboard']");

	// Assessment Rule
	private By simpleAssessmentRule = By.xpath("//span[contains(text(),'I wish to set a simple assessment rule.')]");
	private By advancedAssessmentRule = By
			.xpath("//span[contains(text(),'I wish to set an advanced assessment rule')]");

	// Minimum Score
	private By minimumScore = By.name("minScore");

	// Save Button
	private By saveButton = By.xpath("//button[normalize-space()='Save']");

	// Close (X) Button
	private By closeAssessmentPopup = By.xpath("//button[@aria-label='Close']");

	private By domainAPercentage = By.xpath("(//input[@type='number'])[1]");
	private By domainBPercentage = By.xpath("(//input[@type='number'])[2]");
	private By domainCPercentage = By.xpath("(//input[@type='number'])[3]");
	private By domainDPercentage = By.xpath("(//input[@type='number'])[4]");

	private By approveLearnerRequestButton = By.cssSelector("button[aria-label='Approve learner request']");

	private By approveButton = By.xpath("//button[normalize-space()='Approve']");

	private By copyBackupTranslateButton = By
			.cssSelector("button[aria-label='Copy, Backup & Translate Course Content']");
	
	private By closeApproveLearnerRequestPopup = By.xpath(
		    "//div[contains(text(),'Approve learner request')]/following::button[.//*[name()='svg' and @data-testid='CloseIcon']][1]");
	
	private By createCopyCourseButton =
	        By.xpath("//button[normalize-space()='Create Copy Course']");

	private By copyCourseTitle =
	        By.cssSelector("input.inputTextBox");

	private By createCopyButton =
	        By.xpath("//button[contains(@class,'copyButton')]");

	private By closeCopyCoursePopup =
	        By.cssSelector(".FMClose");
	
	private By exportAsJsonButton =
		    By.xpath("//button[normalize-space()='Export as JSON']");
	
	private By closeAssessmentDashboardButton =
		    By.xpath("//div[contains(text(),'Assessment Configuration')]/following::button[.//*[name()='svg' and @data-testid='CloseIcon']][1]");
	
	private By addAssessmentDomainButton =
		    By.xpath("//button[normalize-space()='Add Assessment Domain']");
	
	// Add Discussion
	private By addDiscussionButton =
	        By.cssSelector("button[aria-label='Add Discussion']");
	
	// Create Topic (+)
	private By createTopicButton =
	        By.cssSelector(".createTopicBox button");

	// Topic Title
	private By topicTitle =
	        By.xpath("//label[normalize-space()='Topic title']/following::input[1]");

	// Topic Description
	private By topicDescription =
	        By.xpath("//label[normalize-space()='Topic description']/following::input[1]");

	// Create Topic Button
	private By createTopicSubmitButton =
	        By.xpath("//button[normalize-space()='Create Topic']");
	
	// View JSON
	private By viewJsonButton =
	        By.xpath("(//button[.//*[name()='svg' and @data-testid='VisibilityOutlinedIcon']])[1]");

	// Copy JSON Link
	private By copyJsonLinkButton =
	        By.cssSelector("button[aria-label='Copy JSON link']");

	// Translate Target Language
	private By translateTargetLanguage =
	        By.xpath("//label[normalize-space()='Translate Target Language']/following::input[1]");

	// Submit
	private By translateSubmitButton =
	        By.xpath("//button[normalize-space()='Submit']");
	
	private By translateFromLanguage =
		    By.xpath("//label[normalize-space()='Translate From Language']/following::input[1]");

	// Success OK button
	private By copySuccessOkButton =
	        By.xpath("//button[contains(@class,'swal-button--confirm')]");

	// Close popup (optional)
	private By closeCopyPopup =
	        By.xpath("//div[contains(@class,'FMClose')]//*[name()='svg']");

	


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

	private WebElement waitForClick(By locator) {
		return new WebDriverWait(driver, Duration.ofSeconds(20))
				.until(ExpectedConditions.elementToBeClickable(locator));
	}

	// ==========================
	// ACTIONS
	// ==========================

	public void clickAdvance() {

		WebElement advance = waitForClick(advanceMenu);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", advance);

		pause(2);

		System.out.println("Advance clicked");
	}

	public void clickManagedCourses() {

		WebElement managedCourse = waitForClick(managedCourses);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", managedCourse);

		pause(2);

		System.out.println("Managed Courses clicked");
	}

	public void clickCopyCourseLink() {

		WebElement button = waitForClick(copyCourseLinkButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		pause(2);

		System.out.println("Copy Course Link clicked");
	}

	public void clickViewCourse() {

		WebElement button = waitForClick(viewCourseButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		pause(2);

		System.out.println("View Course clicked");
	}

	public void clickAssessmentDashboard() {

		WebElement button = waitForClick(assessmentDashboardButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		pause(2);

		System.out.println("Assessment Dashboard clicked");
	}

	public void selectSimpleAssessmentRule() {

		waitForClick(simpleAssessmentRule).click();

		System.out.println("Simple Assessment Rule selected");
	}

	public void selectAdvancedAssessmentRule() {

		waitForClick(advancedAssessmentRule).click();

		pause(2);

		System.out.println("Advanced Assessment Rule selected");
	}

	public void enterMinimumScore(String score) {

		WebElement input = waitForClick(minimumScore);

		input.clear();
		input.sendKeys(score);

		pause(2);

		System.out.println("Minimum Score entered : " + score);
	}

	public void clickSave() {

		waitForClick(saveButton).click();

		pause(2);

		System.out.println("Save button clicked");
	}

	public void closeAssessmentDashboard() {

	    WebElement close = waitForClick(closeAssessmentDashboardButton);

	    ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", close);

	    pause(2);

	    System.out.println("Assessment Dashboard closed");
	}

	public void enterPercentage(By locator, String value) {

		WebElement input = waitForClick(locator);

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", input);

		((JavascriptExecutor) driver).executeScript("arguments[0].focus();", input);

		input.sendKeys(Keys.CONTROL, "a");
		input.sendKeys(Keys.DELETE);
		input.sendKeys(value);

		pause(1);
	}

	public void enterDomainAPercentage(String value) {
		enterPercentage(domainAPercentage, value);
	}

	public void enterDomainBPercentage(String value) {
		enterPercentage(domainBPercentage, value);
	}

	public void enterDomainCPercentage(String value) {
		enterPercentage(domainCPercentage, value);
	}

	public void enterDomainDPercentage(String value) {
		enterPercentage(domainDPercentage, value);
	}

	public void approveLearnerRequestIfAvailable() {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            WebElement requestButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(approveLearnerRequestButton));

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", requestButton);

            pause(2);

            WebElement approve = wait.until(
                    ExpectedConditions.elementToBeClickable(approveButton));

            approve.click();

            pause(2);

            System.out.println("Learner request approved.");

        } catch (Exception e) {

            System.out.println("No learner request available. Continuing execution...");
        }
       
    }
	
	public void closeLearnerRequestPopupIfOpen() {

	    try {

	        if (!driver.findElements(closeApproveLearnerRequestPopup).isEmpty()) {

	            WebElement close = new WebDriverWait(driver, Duration.ofSeconds(5))
	                    .until(ExpectedConditions.elementToBeClickable(closeApproveLearnerRequestPopup));

	            ((JavascriptExecutor) driver)
	                    .executeScript("arguments[0].click();", close);

	            pause(2);

	            System.out.println("Approve Learner Request popup closed.");

	        } else {

	            System.out.println("Approve Learner Request popup already closed.");
	        }

	    } catch (Exception e) {

	        System.out.println("Approve Learner Request popup not available.");
	    }
	}
	
	 
	 public void closeAssessmentDashboardIfOpen() {

		    try {

		        if (!driver.findElements(closeAssessmentDashboardButton).isEmpty()) {

		            WebElement closeBtn = new WebDriverWait(driver, Duration.ofSeconds(5))
		                    .until(ExpectedConditions.elementToBeClickable(closeAssessmentDashboardButton));

		            ((JavascriptExecutor) driver)
		                    .executeScript("arguments[0].click();", closeBtn);

		            pause(2);

		            System.out.println("Assessment Dashboard closed.");

		        } else {

		            System.out.println("Assessment Dashboard is already closed.");
		        }

		    } catch (Exception e) {

		        System.out.println("Assessment Dashboard is already closed or not available.");
		    }
		    
		    
		}
	 
	 public void clickCreateCopyCourse() {

		    waitForClick(createCopyCourseButton).click();

		    pause(2);

		    System.out.println("Create Copy Course clicked");
		}
	 
	 public void enterCopyCourseTitle(String title) {

		    WebElement input = waitForClick(copyCourseTitle);

		    input.clear();
		    input.sendKeys(title);

		    pause(1);

		    System.out.println("Copy course title entered : " + title);
		}
	 
	 public void clickCreateCopyButton() {

		    waitForClick(createCopyButton).click();

		    pause(2);

		    System.out.println("Create Copy button clicked");
		}
	 
	 public void clickAddAssessmentDomain() {

		    WebElement button = waitForClick(addAssessmentDomainButton);

		    ((JavascriptExecutor) driver)
		            .executeScript("arguments[0].click();", button);

		    pause(2);

		    System.out.println("Add Assessment Domain clicked");
		}
	 
	 public void clickAddDiscussion() {

		    WebElement button = waitForClick(addDiscussionButton);

		    ((JavascriptExecutor) driver)
		            .executeScript("arguments[0].click();", button);

		    pause(2);

		    System.out.println("Add Discussion clicked");
		}
	 
	 public void switchToDiscussionTab() {

		    String currentWindow = driver.getWindowHandle();

		    for (String window : driver.getWindowHandles()) {

		        if (!window.equals(currentWindow)) {

		            driver.switchTo().window(window);
		            break;
		        }
		    }

		    pause(2);

		    System.out.println("Switched to Discussion tab");
		}
	 
	 public void clickCreateTopic() {

		    WebElement button = waitForClick(createTopicButton);

		    ((JavascriptExecutor) driver)
		            .executeScript("arguments[0].click();", button);

		    pause(2);

		    System.out.println("Create Topic (+) clicked");
		}
	 
	 public void enterTopicTitle(String title) {

		    WebElement input = waitForClick(topicTitle);

		    input.clear();
		    input.sendKeys(title);

		    System.out.println("Topic title entered : " + title);
		}
	 
	 public void enterTopicDescription(String description) {

		    WebElement input = waitForClick(topicDescription);

		    input.clear();
		    input.sendKeys(description);

		    System.out.println("Topic description entered : " + description);
		}
	 
	 public void clickCreateTopicButton() {

		    WebElement button = waitForClick(createTopicSubmitButton);

		    ((JavascriptExecutor) driver)
		            .executeScript("arguments[0].click();", button);

		    pause(1);

		    System.out.println("Topic created successfully");
		}
	 
	 public void createDiscussionTopic(String title, String description) {

		    clickCreateTopic();
		    enterTopicTitle(title);
		    enterTopicDescription(description);
		    clickCreateTopicButton();
		}
	 
	 public void clickCopyBackupTranslate() {

		    WebElement button = waitForClick(copyBackupTranslateButton);

		    ((JavascriptExecutor) driver)
		            .executeScript("arguments[0].click();", button);

		    pause(2);

		    System.out.println("Copy, Backup & Translate Course Content clicked");
		}
	 
	 public void clickExportAsJson() {

		    WebElement button = waitForClick(exportAsJsonButton);

		    ((JavascriptExecutor) driver)
		            .executeScript("arguments[0].click();", button);

		    pause(4); // Wait for download

		    System.out.println("Export as JSON clicked");
		}
	 
	 public void clickViewJson() {

		    WebElement button = waitForClick(viewJsonButton);

		    ((JavascriptExecutor) driver)
		            .executeScript("arguments[0].click();", button);

		    pause(2);

		    System.out.println("View JSON clicked");
		}
	 
	 public void clickCopyJsonLink() {

		    WebElement button = waitForClick(copyJsonLinkButton);

		    ((JavascriptExecutor) driver)
		            .executeScript("arguments[0].click();", button);

		    pause(2);

		    System.out.println("Copy JSON Link clicked");
		}
	 
	public void switchToNewestTab() {

    String newestTab = "";

    for (String window : driver.getWindowHandles()) {
        newestTab = window;
    }

    driver.switchTo().window(newestTab);

    pause(2);

    System.out.println("Switched to newest tab");
}


	
	public void translateCourse(String fromLanguage, String targetLanguage) {

	    selectTranslateFromLanguage(fromLanguage);

	    selectTranslateTargetLanguage(targetLanguage);

	    clickTranslateSubmit();
	}
	
	
	public void selectTranslateFromLanguage(String language) {

	    WebElement input = waitForClick(translateFromLanguage);

	    input.click();

	    input.sendKeys(Keys.CONTROL + "a");
	    input.sendKeys(Keys.DELETE);

	    input.sendKeys(language);

	    pause(2);

	    WebElement option = waitForClick(
	        By.xpath("//li[@role='option'][contains(.,'" + language + "')]")
	    );

	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);

	    pause(2);

	    System.out.println("Selected From Language : " + language);
	}

	public void selectTranslateTargetLanguage(String language) {

    WebElement input = waitForClick(translateTargetLanguage);

    input.click();

    input.sendKeys(Keys.CONTROL + "a");
    input.sendKeys(Keys.DELETE);

    input.sendKeys(language);

    pause(2);

    WebElement option = waitForClick(
        By.xpath("//li[@role='option'][contains(.,'" + language + "')]")
    );

    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);

    pause(2);

    System.out.println("Selected Target Language : " + language);
}
	
	
	public void clickTranslateSubmit() {

	    WebElement button = waitForClick(translateSubmitButton);

	    ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", button);

	    pause(2);

	    System.out.println("Translation submitted");
	}
	
	
	public void createCourseCopy(String courseTitle) {

	    WebElement title = waitForClick(copyCourseTitle);

	    title.clear();
	    title.sendKeys(courseTitle);

	    pause(1);

	    WebElement createBtn = waitForClick(createCopyButton);

	    ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", createBtn);

	    pause(2);

	    System.out.println("Create Copy submitted");
	}
	
	public void clickCopySuccessOk() {

	    WebElement okBtn = waitForClick(copySuccessOkButton);

	    ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", okBtn);

	    pause(1);

	    System.out.println("Copy success popup closed");
	}
	
	
	 
	 
	 public void closeCopyCoursePopup() {

		    WebElement close = waitForClick(closeCopyCoursePopup);

		    ((JavascriptExecutor) driver)
		            .executeScript("arguments[0].click();", close);

		    pause(2);

		    System.out.println("Copy Course popup closed");
		}
	 
}
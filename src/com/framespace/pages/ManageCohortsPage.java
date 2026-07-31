package com.framespace.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ManageCohortsPage {

	private WebDriver driver;

	public ManageCohortsPage(WebDriver driver) {
		this.driver = driver;
	}

	// ==========================
	// LOCATORS
	// ==========================

	// Advance Menu
	private By advanceMenu = By.cssSelector("div[aria-label='Advanced']");

	// Managed Courses
	private By managedCourses = By.xpath("//div[normalize-space()='Managed Courses']");

	// Manage Cohorts
	private By manageCohorts = By.cssSelector("button[aria-label='Manage Cohorts']");

	// Create Cohort Button
	private By createCohortButton = By.xpath("//button[normalize-space()='Create Cohort']");

	// ==========================
	// LOCATORS
	// ==========================

	// Cohort Title
	private By cohortTitle = By.name("title");

	// Learner Limit
	private By learnerLimit = By.name("learnerLimit");

	// Custom Invite Code
	private By customInviteCode = By.name("joiningCode");

	// Description (Quill Editor)
	private By description = By.cssSelector("div.ql-editor");

	// Save Cohort
	private By saveCohort = By.xpath("//button[normalize-space()='Save Cohort']");

	private By editCohortButton = By.xpath("//button[.//svg[@data-testid='ModeEditOutlineOutlinedIcon']]");

	// Add Facilitator Button
	private By addFacilitatorButton = By.cssSelector("button[aria-label='Add facilitator']");

	// Search User
	private By searchUserField = By.cssSelector("input[placeholder='Search Users...']");

	// Close Dialog
	private By closeDialogButton = By.xpath("//button[.//svg[@data-testid='CloseIcon']]");

	// Add Multiple Facilitators Tab
	private By addMultipleFacilitatorsTab = By.xpath("//button[normalize-space()='Add Multiple Facilitators']");

	// Unique IDs Textbox
	private By uniqueIdsField = By.cssSelector("input[placeholder='Enter unique IDs separated by semicolon ( ; )']");

	// Add Facilitators Button
	private By addFacilitatorsButton = By.xpath("//li//button[normalize-space()='Add Facilitators']");

	// Start Date Calendar
	private By startDateCalendar = By.xpath("(//button[contains(@aria-label,'Choose date')])[1]");

	// End Date Calendar
	private By endDateCalendar = By.xpath("(//button[contains(@aria-label,'Choose date')])[2]");

	// Any date in calendar
	private By availableDates = By.xpath("//button[@role='gridcell' and not(@disabled)]");

	private By today = By.xpath("//button[@role='gridcell' and @aria-current='date']");

	private By addFacilitatorsTab = By.xpath("//button[@role='tab' and normalize-space()='Add Facilitators']");

	// Searched User
	private By searchedUser = By
			.xpath("//div[@role='button'][.//span[contains(text(),'thoughtful-viper-tomato-valerye')]]");

	private By addSearchedUserButton = By
			.xpath("//button[@aria-label='comments' and .//*[name()='svg' and @data-testid='AddOutlinedIcon']]");

	private By successPopupOkButton = By.xpath(
			"//div[contains(@class,'swal-modal')]//button[contains(@class,'swal-button--confirm') and normalize-space()='OK']");

	// Automatic Approval
	private By automaticApproval = By.xpath("//span[normalize-space()='Automatic Approval']/preceding-sibling::span");

	// Enable Download Course as PDF
	private By downloadCoursePdf = By
			.xpath("//span[normalize-space()='Enable Download Course as PDF']/preceding-sibling::span");

	// Enable Course Duration on Certificate
	private By courseDurationCertificate = By
			.xpath("//span[normalize-space()='Enable Course Duration on Certificate']/preceding-sibling::span");

	// Primary Certification Configuration
	private By primaryCertificationCheckbox = By
			.xpath("//span[normalize-space()='Primary Certification Configuration']/preceding-sibling::span");

	private By priceField = By.cssSelector("input[placeholder='Price in USD']");

	// Add Discussion Button
	private By addDiscussionButton = By.xpath("(//button[@aria-label='Add Discussion'])[last()]");

	// Create Topic (+) Button
	private By addButton = By.xpath("//div[contains(@class,'createTopicBox')]//button");

	// Topic Title
	private By topicTitle = By.xpath("//label[normalize-space()='Topic title']/following::input[1]");

	// Topic Description
	private By topicDescription = By.xpath("//label[normalize-space()='Topic description']/following::input[1]");

	// Create Topic Button
	private By createTopicButton = By.xpath("//button[normalize-space()='Create Topic']");

	// Close Dialog
	private By closeTopicDialog = By
			.xpath("//div[contains(@class,'FMClose')]//*[name()='svg' and @data-testid='CloseIcon']");

	private By copyInviteCodeButton = By.cssSelector("button[aria-label='Copy invite Code']");

	private By previewCohortButton = By.cssSelector("button[aria-label='Preview cohort snapshot']");

	private By closePreviewButton = By
			.xpath("//div[contains(@class,'preview-msg')]/following-sibling::*[name()='svg']");

	private By previewDialog = By.xpath("//div[contains(text(),'Preview of the course page header')]");

	private By approveLearnerRequestButton = By.cssSelector("button[aria-label='Approve learner request']");

	private By approveButton = By.xpath("//button[normalize-space()='Approve']");

	private By noRequestMessage = By.xpath("//*[contains(text(),'No learner requests')]");

	private By cohortInsightsButton = By.cssSelector("button[aria-label='Cohort Insights']");

	private By cohortInsightsDialog = By.xpath("//p[normalize-space()='Cohort Insights']");

	private By downloadCsvButton = By.xpath("//button[normalize-space()='Download CSV']");

	private By closeInsightsDialog = By
			.xpath("//div[contains(@class,'insights_modal')]//div[contains(@class,'FMClose')]//*[name()='svg']");

	private By closeApproveRequestDialog = By
			.xpath("//header//button[.//*[name()='svg' and @data-testid='CloseIcon']]");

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

	public void clickManageCohorts() {

		WebElement cohorts = waitForClick(manageCohorts);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cohorts);

		pause(2);

		System.out.println("Manage Cohorts clicked");
	}

	public void clickCreateCohort() {

		WebElement createCohort = waitForClick(createCohortButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", createCohort);

		pause(2);

		System.out.println("Create Cohort clicked");
	}

	public void enterCohortTitle(String title) {

		WebElement element = waitForClick(cohortTitle);
		element.clear();
		element.sendKeys(title);

		System.out.println("Cohort Title entered");
	}

	public void enterLearnerLimit(String limit) {

		WebElement element = waitForClick(learnerLimit);
		element.clear();
		element.sendKeys(limit);

		System.out.println("Learner Limit entered");
	}

	public void enterCustomInviteCode(String code) {

		WebElement element = waitForClick(customInviteCode);
		element.clear();
		element.sendKeys(code);

		System.out.println("Custom Invite Code entered");
	}

	public void enterDescription(String text) {

		WebElement element = waitForClick(description);
		element.clear();
		element.sendKeys(text);

		System.out.println("Description entered");
	}

	public void selectStartDate() {

		waitForClick(startDateCalendar).click();

		waitForClick(today).click();

		pause(1);

		System.out.println("Start Date Selected");
	}

	public void clickAddFacilitator() {

		WebElement facilitator = waitForClick(addFacilitatorButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", facilitator);

		pause(1);

		System.out.println("Add Facilitator clicked");
	}

	public void selectSearchedUser() {

		WebElement user = waitForClick(searchedUser);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", user);

		pause(1);

		System.out.println("Searched User Selected");
	}

	public void clickAddSearchedUser() {

		WebElement button = waitForClick(addSearchedUserButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		pause(1);

		System.out.println("Clicked Add button for searched user");
	}

	public void clickSaveCohort() {

		WebElement element = waitForClick(saveCohort);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

		pause(2);

		System.out.println("Save Cohort clicked");
	}

	public void clickSuccessPopupOk() {

		WebElement okButton = waitForClick(successPopupOkButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", okButton);

		pause(1);

		System.out.println("Success popup OK clicked");
	}

	public void clickEditCohort() {

		WebElement edit = waitForClick(editCohortButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", edit);

		pause(2);

		System.out.println("Edit Cohort clicked");
	}

	public void searchUser(String user) {

		WebElement search = waitForClick(searchUserField);

		search.clear();
		search.sendKeys(user);

		pause(1);

		System.out.println("User searched : " + user);
	}

//	public void clickPaidCohort() {
//	    waitForClick(paidCohort).click();
//	}

	public void clickAutomaticApproval() {

		WebElement checkbox = waitForClick(automaticApproval);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

		pause(1);

		System.out.println("Automatic Approval clicked");
	}

	public void clickDownloadCoursePdf() {

		WebElement checkbox = waitForClick(downloadCoursePdf);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

		pause(1);

		System.out.println("Download PDF clicked");
	}

	public void enterPrice(String price) {

		WebElement field = waitForClick(priceField);

		field.clear();
		field.sendKeys(price);

		pause(1);

		System.out.println("Price entered : " + price);
	}

	public void clickCourseDurationCertificate() {

		WebElement checkbox = waitForClick(courseDurationCertificate);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

		pause(1);

		System.out.println("Course Duration clicked");
	}

	public void closeFacilitatorDialog() {

		WebElement close = waitForClick(closeDialogButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", close);

		pause(2);

		System.out.println("Dialog closed");
	}

	public void enterTopicTitle(String title) {

		WebElement field = waitForClick(topicTitle);

		field.clear();
		field.sendKeys(title);

		pause(1);

		System.out.println("Topic Title entered");
	}

	public void enterTopicDescription(String description) {

		WebElement field = waitForClick(topicDescription);

		field.clear();
		field.sendKeys(description);

		pause(1);

		System.out.println("Topic Description entered");
	}

	public void clickCreateTopic() {

		WebElement button = waitForClick(createTopicButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		pause(2);

		System.out.println("Create Topic clicked");
	}

	public void closeTopicDialog() {

		WebElement close = waitForClick(closeTopicDialog);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", close);

		pause(2);

		System.out.println("Topic dialog closed");
	}

	public void clickAddMultipleFacilitators() {

		WebElement tab = waitForClick(addMultipleFacilitatorsTab);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);

		pause(2);

		System.out.println("Add Multiple Facilitators tab clicked");
	}

	public void enterUniqueIds(String ids) {

		WebElement field = waitForClick(uniqueIdsField);

		field.clear();
		field.sendKeys(ids);

		pause(2);

		System.out.println("Unique IDs entered");
	}

	public void clickAddFacilitators() {

		WebElement button = waitForClick(addFacilitatorsButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		pause(2);

		System.out.println("Add Facilitators button clicked");
	}

	public void clickAddFacilitatorsTab() {

		WebElement tab = waitForClick(addFacilitatorsTab);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);

		pause(2);

		System.out.println("Add Facilitators tab clicked");
	}

	public void selectEndDate() {

		waitForClick(endDateCalendar).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		List<WebElement> dates = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(availableDates));

		dates.get(1).click();

		pause(2);

		System.out.println("End Date Selected");
	}

	public void clickPrimaryCertificationCheckbox() {

		WebElement checkbox = waitForClick(primaryCertificationCheckbox);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

		pause(2);

		System.out.println("Primary Certification Configuration clicked");
	}

	public void clickCopyInviteCode() {

		WebElement button = waitForClick(copyInviteCodeButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		pause(2);

		System.out.println("Copy Invite Code clicked");
	}

	private String parentWindow;

	public void clickAddDiscussion() {

		parentWindow = driver.getWindowHandle();

		String parentWindow = driver.getWindowHandle();

		WebElement button = waitForClick(addDiscussionButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// Wait until a new tab/window opens
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));

		// Switch to the new tab
		for (String window : driver.getWindowHandles()) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		// Wait for the discussion page
		wait.until(ExpectedConditions.urlContains("create-discussion-forum"));

		System.out.println("Current URL: " + driver.getCurrentUrl());
		System.out.println("Switched to discussion tab.");
	}

	public void clickAddButton() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(addButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		pause(2);

		System.out.println("Create Topic Add button clicked");
	}

	public void closeDiscussionTabAndReturn() {

		driver.close(); // Close current discussion tab

		driver.switchTo().window(parentWindow);

		System.out.println("Returned to Manage Cohorts tab");
	}

	public void clickPreviewCohort() {

		WebElement button = waitForClick(previewCohortButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		System.out.println("Preview Cohort clicked");
	}

	public void verifyPreviewOpened() {

		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(previewDialog));

		System.out.println("Preview opened successfully");
	}

	public void closePreview() {

		pause(3);

		WebElement close = waitForClick(closePreviewButton);
		close.click(); // Click the X icon only

		System.out.println("Preview closed");
	}

	public void clickApproveLearnerRequest() {

		WebElement button = waitForClick(approveLearnerRequestButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		System.out.println("Approve Learner Request clicked");
	}

	public void approveLearnerIfPresent() {

		clickApproveLearnerRequest();

		pause(2);

		List<WebElement> approveButtons = driver.findElements(approveButton);

		if (!approveButtons.isEmpty()) {

			approveButtons.get(0).click();

			System.out.println("Learner request approved successfully.");

			pause(2);

		} else {

			System.out.println("No learner requests found.");
		}

		// Close the dialog
		WebElement close = waitForClick(closeApproveRequestDialog);
		close.click();

		System.out.println("Approve Learner Request dialog closed.");
	}

	public void clickCohortInsights() {

		WebElement button = waitForClick(cohortInsightsButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		System.out.println("Cohort Insights clicked");
	}

	public void verifyCohortInsightsOpened() {

		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(cohortInsightsDialog));

		System.out.println("Cohort Insights opened successfully");
	}

	public void downloadInsightsCSV() {

		pause(2);

		WebElement download = waitForClick(downloadCsvButton);
		download.click();

		System.out.println("CSV downloaded");
	}

	public void closeCohortInsights() {

		pause(2);

		WebElement close = waitForClick(closeInsightsDialog);
		close.click();

		System.out.println("Cohort Insights closed");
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
}
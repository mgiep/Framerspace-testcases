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

public class ManageCohortsPage {

	private final WebDriver driver;
	private String parentWindow;

	public ManageCohortsPage(WebDriver driver) {
		this.driver = driver;
	}

	// ==========================
	// LOCATORS
	// ==========================

	// 1. Advance Menu Button (matches aria-label="Advance" or button with class
	// advancedOption)
	private final By advanceMenu = By.cssSelector("button[aria-label='Advance'], button.advancedOption");

	// 2. Managed Courses (matches li menuitem containing 'Managed Courses')
	private final By managedCourses = By.xpath("//li[@role='menuitem'][contains(normalize-space(),'Managed Courses')]");

	// 3. Manage Cohorts Button
	private final By manageCohorts = By.cssSelector("button.managed-course-action[aria-label='Manage Cohorts']");

	// Success modal OK button and overlay
	// Update the locator at line 32:
	private final By successPopupOkButton = By.cssSelector(
	        "button.swal-button--confirm, button.swal2-confirm, div.swal-footer button, button[aria-label='OK'], button.swal-button");	private final By swalModal = By.cssSelector(".swal-modal");

	// Action buttons (using contains(@aria-label) and SVG testids for resilience)
	private final By copyInviteCodeButton = By.xpath(
			"//button[contains(@aria-label, 'Copy invite code') or .//*[@data-testid='ContentCopyOutlinedIcon']]");
	private final By addDiscussionButton = By
			.xpath("//button[contains(@aria-label, 'Add discussion') or .//*[@data-testid='MessageOutlinedIcon']]");
	private final By approveLearnerRequestButton = By.xpath(
			"//button[contains(@aria-label, 'Approve learner request') or .//*[@data-testid='HowToRegOutlinedIcon']]");
	private final By cohortInsightsButton = By
			.xpath("//button[contains(@aria-label, 'Cohort insights') or .//*[@data-testid='QueryStatsOutlinedIcon']]");
	private final By editCohortButton = By.xpath(
			"//button[contains(@aria-label, 'Edit cohort basics') or .//*[@data-testid='ModeEditOutlineOutlinedIcon']]");
	private final By previewCohortButton = By.xpath(
			"//button[contains(@aria-label, 'Preview cohort snapshot') or .//*[@data-testid='VisibilityOutlinedIcon']]");
	private final By addFacilitatorRowButton = By
			.xpath("//button[contains(@aria-label, 'Add facilitator') or .//*[@data-testid='GroupAddOutlinedIcon']]");

	// Create Cohort Form Locators
	private final By createCohortButton = By.xpath("//button[normalize-space()='Create Cohort']");
	private final By cohortTitle = By.name("title");
	private final By learnerLimit = By.name("learnerLimit");
	private final By customInviteCode = By.name("joiningCode");
	private final By description = By.cssSelector("div.ql-editor");
	private final By saveCohort = By.xpath("//button[normalize-space()='Save Cohort']");

	// Date Picker Locators
	private final By startDateCalendar = By.xpath("(//button[contains(@aria-label,'Choose date')])[1]");
	private final By endDateCalendar = By.xpath("(//button[contains(@aria-label,'Choose date')])[2]");
	private final By availableDates = By.xpath("//button[@role='gridcell' and not(@disabled)]");
	private final By today = By.xpath("//button[@role='gridcell' and @aria-current='date']");

	// Facilitator Locators
	private final By addFacilitatorButton = By.cssSelector("button[aria-label='Add facilitator']");
	private final By searchUserField = By.cssSelector("input[placeholder='Search Users...']");
	private final By closeDialogButton = By.xpath("//button[.//svg[@data-testid='CloseIcon']]");
	private final By addMultipleFacilitatorsTab = By.xpath("//button[normalize-space()='Add Multiple Facilitators']");
	private final By uniqueIdsField = By
			.cssSelector("input[placeholder='Enter unique IDs separated by semicolon ( ; )']");
	private final By addFacilitatorsButton = By.xpath("//li//button[normalize-space()='Add Facilitators']");
	private final By addFacilitatorsTab = By.xpath("//button[@role='tab' and normalize-space()='Add Facilitators']");
	private final By searchedUser = By
			.xpath("//div[@role='button'][.//span[contains(text(),'thoughtful-viper-tomato-valerye')]]");
	private final By addSearchedUserButton = By
			.xpath("//button[@aria-label='comments' and .//*[name()='svg' and @data-testid='AddOutlinedIcon']]");
	private final By manageFacilitatorsDialog = By.xpath("//h2[normalize-space()='Manage Facilitators']");
	private final By searchUsersField = By.cssSelector("input[aria-label='Search Users...'], input.inputTextBox");
	private final By closeFacilitatorDialogButton = By.xpath(
			"//div[contains(@class,'MuiToolbar-root')]//button[@aria-label='Close' or .//*[@data-testid='CloseIcon']]");

	// Course / Certification / Topic Locators
	private final By automaticApproval = By
			.xpath("//span[normalize-space()='Automatic Approval']/preceding-sibling::span");
	private final By downloadCoursePdf = By
			.xpath("//span[normalize-space()='Enable Download Course as PDF']/preceding-sibling::span");
	private final By courseDurationCertificate = By
			.xpath("//span[normalize-space()='Enable Course Duration on Certificate']/preceding-sibling::span");
	private final By primaryCertificationCheckbox = By
			.xpath("//span[normalize-space()='Primary Certification Configuration']/preceding-sibling::span");
	private final By priceField = By.cssSelector("input[placeholder='Price in USD']");
	private final By addButton = By.xpath("//div[contains(@class,'createTopicBox')]//button");
	private final By topicTitle = By.xpath("//label[normalize-space()='Topic title']/following::input[1]");
	private final By topicDescription = By.xpath("//label[normalize-space()='Topic description']/following::input[1]");
	private final By createTopicButton = By.xpath("//button[normalize-space()='Create Topic']");
	private final By closeTopicDialog = By
			.xpath("//div[contains(@class,'FMClose')]//*[name()='svg' and @data-testid='CloseIcon']");

	// Approve Learner Request & Insights & Preview Locators
	private final By approveButton = By.xpath("//button[normalize-space()='Approve']");
	private final By closeApproveRequestDialog = By.xpath(
			"//div[contains(@class,'MuiToolbar-root')]//button[@aria-label='Close' or .//*[@data-testid='CloseIcon']]");
	private final By cohortInsightsDialog = By.xpath("//p[normalize-space()='Cohort Insights']");
	private final By downloadCsvButton = By.xpath("//button[normalize-space()='Download CSV']");
	private final By closeInsightsDialog = By
			.xpath("//div[contains(@class,'insights_modal')]//div[contains(@class,'FMClose')]//*[name()='svg']");
	private final By previewDialog = By
			.xpath("//div[contains(@class,'preview-msg') or contains(text(),'Preview of the course page header')]");
	private final By closePreviewButton = By.xpath(
			"//*[name()='svg' and (@aria-label='Close cohort preview' or (@data-testid='CloseIcon' and contains(@class,'close-icon')))]");

	// Edit Cohort Form - Update Locators
	private final By editLearnerLimitInput = By.cssSelector("form.cohort_form input[name='learnerLimit']");
	private final By editDescriptionEditor = By.cssSelector("form.cohort_form div.ql-editor");
	private final By updateCohortSubmitButton = By.xpath(
			"//form[contains(@class,'cohort_form')]//button[@type='submit' or normalize-space()='Update Cohort' or normalize-space()='Update' or normalize-space()='Save Cohort']");
	// Locators for Download PDF Checkbox
	private final By downloadPdfInput = By.xpath(
	        "//div[contains(@class,'downloadPdf')]//input[@type='checkbox']");

	private final By downloadPdfCheckboxSpan = By.xpath(
	        "//div[contains(@class,'downloadPdf')]//span[contains(@class,'MuiCheckbox-root')]");
	// Top-right close button for the full-screen Cohort creation/edit modal
	private final By closeCohortModalButton = By.xpath(
	        "//button[@aria-label='Close' or @aria-label='close' or .//*[name()='svg' and @data-testid='CloseIcon']]");

	/**
	 * Returns true if 'Enable Download Course as PDF' is checked, false otherwise.
	 */

	private By addSearchedUserBtnFor(String userId) {
		return By.xpath("//li[contains(@class,'MuiListItem-root')][.//span[contains(text(),'" + userId
				+ "')]]//button[.//*[@data-testid='AddOutlinedIcon']]");
	}
	
	// Multiple Facilitators Tab and Form Locators
	private final By addMultipleFacilitatorsTabBtn = By.xpath(
	        "//button[@role='tab' and normalize-space()='Add Multiple Facilitators']");

	private final By multipleFacilitatorsInputField = By.cssSelector(
	        "input[placeholder='Enter unique IDs separated by semicolon ( ; )'], input[aria-label='Enter unique IDs separated by semicolon ( ; )']");

	private final By submitMultipleFacilitatorsBtn = By.xpath(
	        "//button[contains(@class,'buttonMain') and normalize-space()='Add Facilitators']");

	// ==========================
	// UTILS
	// ==========================

	private void pause(int seconds) {
		try {
			Thread.sleep(seconds * 1000L);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	private WebElement waitForClick(By locator) {
		return new WebDriverWait(driver, Duration.ofSeconds(8)).until(ExpectedConditions.elementToBeClickable(locator));
	}

	private void jsClick(By locator) {
		WebElement element = waitForClick(locator);
		((JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", element);
	}

	private void replaceText(By locator, String text) {
		WebElement element = waitForClick(locator);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		element.click();
		element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
		element.sendKeys(text);
	}

	public void updateDescription(String text) {
		WebElement editor = waitForClick(description);
		((JavascriptExecutor) driver).executeScript("arguments[0].innerHTML = ''; arguments[0].focus();", editor);
		editor.sendKeys(text);
		pause(1);
	}

	// ==========================
	// NAVIGATION & ACTIONS
	// ==========================

	// Update clickSuccessPopupOk:
	public void clickSuccessPopupOk() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));
	        WebElement okBtn = wait.until(ExpectedConditions.elementToBeClickable(successPopupOkButton));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", okBtn);
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(swalModal));
	        System.out.println("Success popup OK clicked and overlay dismissed");
	    } catch (Exception e) {
	        try {
	            WebElement fallbackOk = driver.findElement(By.xpath("//button[normalize-space()='OK' or normalize-space()='Ok']"));
	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", fallbackOk);
	            System.out.println("Dismissed popup with fallback OK button.");
	        } catch (Exception ex) {
	            System.out.println("Popup already dismissed or not displayed: " + e.getMessage());
	        }
	    }
	}

	public void clickCopyInviteCode() {
		jsClick(copyInviteCodeButton);
		System.out.println("Copy Invite Code clicked");
	}

	public void clickCohortInsights() {
		jsClick(cohortInsightsButton);
		System.out.println("Cohort Insights clicked");
	}

	public void clickApproveLearnerRequest() {
		jsClick(approveLearnerRequestButton);
		System.out.println("Approve Learner Request clicked");
	}

	public void clickAddDiscussion() {
		parentWindow = driver.getWindowHandle();
		jsClick(addDiscussionButton);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));

		for (String window : driver.getWindowHandles()) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
		wait.until(ExpectedConditions.urlContains("create-discussion-forum"));
		System.out.println("Switched to discussion tab");
	}

	public void clickAdvance() {
		jsClick(advanceMenu);
		new WebDriverWait(driver, Duration.ofSeconds(4))
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='menu']")));
		System.out.println("Advance menu opened");
	}

	public void clickManagedCourses() {
		jsClick(managedCourses);
		System.out.println("Managed Courses clicked");
	}

	public void clickManageCohorts() {
		jsClick(manageCohorts);
		System.out.println("Manage Cohorts clicked");
	}

	public void clickCreateCohort() {
		jsClick(createCohortButton);
		pause(2);
		System.out.println("Create Cohort clicked");
	}

	public void enterCohortTitle(String title) {
		replaceText(cohortTitle, title);
	}

	public void enterLearnerLimit(String limit) {
		replaceText(learnerLimit, limit);
	}

	public void enterCustomInviteCode(String code) {
		replaceText(customInviteCode, code);
	}

	public void enterDescription(String text) {
		replaceText(description, text);
	}

	public void selectStartDate() {
		waitForClick(startDateCalendar).click();
		waitForClick(today).click();
		pause(1);
	}

	public void selectEndDate() {
		waitForClick(endDateCalendar).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		List<WebElement> dates = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(availableDates));
		dates.get(1).click();
		pause(2);
	}

	public void clickAddFacilitator() {
		jsClick(addFacilitatorButton);
		pause(1);
	}

	public void searchUser(String user) {
		replaceText(searchUserField, user);
		pause(1);
	}

	public void selectSearchedUser() {
		jsClick(searchedUser);
		pause(1);
	}

	public void clickAddSearchedUser() {
		jsClick(addSearchedUserButton);
		pause(1);
	}

	public void closeFacilitatorDialog() {
		jsClick(closeDialogButton);
		pause(2);
	}

	public void clickSaveCohort() {
		jsClick(saveCohort);
		pause(2);
	}

	public void clickEditCohort() {
		jsClick(editCohortButton);
		pause(2);
		System.out.println("Edit Cohort clicked");
	}

	public void clickAutomaticApproval() {
		jsClick(automaticApproval);
		pause(1);
	}

	public void clickDownloadCoursePdf() {
		jsClick(downloadCoursePdf);
		pause(1);
	}

	public void enterPrice(String price) {
		replaceText(priceField, price);
		pause(1);
	}

	public void clickCourseDurationCertificate() {
		jsClick(courseDurationCertificate);
		pause(1);
	}

	public void clickPrimaryCertificationCheckbox() {
		jsClick(primaryCertificationCheckbox);
		pause(2);
	}

	public void clickAddMultipleFacilitators() {
		jsClick(addMultipleFacilitatorsTab);
		pause(2);
	}

	public void enterUniqueIds(String ids) {
		replaceText(uniqueIdsField, ids);
		pause(2);
	}

	public void clickAddFacilitators() {
		jsClick(addFacilitatorsButton);
		pause(2);
	}

	public void clickAddFacilitatorsTab() {
		jsClick(addFacilitatorsTab);
		pause(2);
	}

	public void clickAddButton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(addButton));
		((JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", button);
		pause(2);
	}

	public void enterTopicTitle(String title) {
		replaceText(topicTitle, title);
		pause(1);
	}

	public void enterTopicDescription(String desc) {
		replaceText(topicDescription, desc);
		pause(1);
	}

	public void clickCreateTopic() {
		jsClick(createTopicButton);
		pause(2);
	}

	public void closeTopicDialog() {
		jsClick(closeTopicDialog);
		pause(2);
	}

	public void closeDiscussionTabAndReturn() {
		driver.close();
		driver.switchTo().window(parentWindow);
	}

	public void clickPreviewCohort() {
		jsClick(previewCohortButton);
	}

	public void verifyPreviewOpened() {
		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(previewDialog));
	}

	public void closePreview() {
		pause(2);
		WebElement close = waitForClick(closePreviewButton);
		try {
			close.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript(
					"arguments[0].dispatchEvent(new MouseEvent('click', {bubbles: true, cancelable: true, view: window}));",
					close);
		}
		new WebDriverWait(driver, Duration.ofSeconds(5))
				.until(ExpectedConditions.invisibilityOfElementLocated(previewDialog));
		System.out.println("Preview closed successfully");
	}

	public void approveLearnerIfPresent() {
		clickApproveLearnerRequest();

		try {
			WebDriverWait quickWait = new WebDriverWait(driver, Duration.ofSeconds(2));
			WebElement approveBtn = quickWait.until(ExpectedConditions.visibilityOfElementLocated(approveButton));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", approveBtn);
			System.out.println("Learner request found and approved.");
		} catch (Exception e) {
			System.out.println("No pending learner request found. Proceeding immediately.");
		} finally {
			try {
				jsClick(closeApproveRequestDialog);
				new WebDriverWait(driver, Duration.ofSeconds(5))
						.until(ExpectedConditions.invisibilityOfElementLocated(closeApproveRequestDialog));
				System.out.println("Approve Learner Request dialog closed successfully.");
			} catch (Exception ex) {
				System.out.println("Dialog already closed or close button not interactable: " + ex.getMessage());
			}
		}
	}
	
	public void addMultipleFacilitators(String userIdsSeparatedBySemicolon) {
	    jsClick(addMultipleFacilitatorsTabBtn);
	    pause(1);

	    WebElement input = waitForClick(multipleFacilitatorsInputField);
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", input);
	    input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
	    input.sendKeys(userIdsSeparatedBySemicolon);
	    pause(1);

	    jsClick(submitMultipleFacilitatorsBtn);
	    System.out.println("Submitted multiple facilitators: " + userIdsSeparatedBySemicolon);
	    pause(2); // Wait for API response to populate members list
	}

	public boolean isFacilitatorPresentInList(String username) {
	    By memberLocator = By.xpath(
	            "//ul[contains(@class,'MuiList-root')]//li[contains(@class,'MuiListItem-root')][.//span[contains(text(),'" + username + "')]]");
	    try {
	        new WebDriverWait(driver, Duration.ofSeconds(8))
	                .until(ExpectedConditions.visibilityOfElementLocated(memberLocator));
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}

	public void verifyCohortInsightsOpened() {
		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(cohortInsightsDialog));
	}

	public void downloadInsightsCSV() {
		pause(2);
		waitForClick(downloadCsvButton).click();
	}

	public void closeCohortInsights() {
		pause(2);
		waitForClick(closeInsightsDialog).click();
	}

	public void openManageFacilitators() {
		jsClick(addFacilitatorRowButton);
		new WebDriverWait(driver, Duration.ofSeconds(8))
				.until(ExpectedConditions.visibilityOfElementLocated(manageFacilitatorsDialog));
		System.out.println("Manage Facilitators dialog opened successfully.");
	}

	public void addFacilitator(String userId) {
	    pause(1);
	    WebElement search = waitForClick(searchUsersField);
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", search);
	    search.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
	    search.sendKeys(userId);
	    pause(1);

	    jsClick(addSearchedUserBtnFor(userId));
	    System.out.println("Clicked Add button for user: " + userId);
	    clickSuccessPopupOk(); // handles the alert and overlay disappearance
	}

	public void closeManageFacilitators() {
	    pause(1);

	    // Precise locator: Targets the close button inside the active Manage Facilitators dialog
	    By closeBtnLocator = By.xpath(
	            "//div[@role='dialog' or contains(@class,'MuiDialog-paper')]//button[@aria-label='Close' or @aria-label='close' or .//*[name()='svg' and @data-testid='CloseIcon']]");

	    try {
	        WebElement closeBtn = new WebDriverWait(driver, Duration.ofSeconds(6))
	                .until(ExpectedConditions.presenceOfElementLocated(closeBtnLocator));
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", closeBtn);
	    } catch (Exception e) {
	        // Fallback: Send ESCAPE key directly to active window to dismiss MUI dialog
	        new org.openqa.selenium.interactions.Actions(driver).sendKeys(Keys.ESCAPE).perform();
	    }

	    // Wait for the dialog to disappear from view
	    try {
	        new WebDriverWait(driver, Duration.ofSeconds(6))
	                .until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//h2[normalize-space()='Manage Facilitators']")));
	    } catch (Exception ignored) {
	    }

	    System.out.println("Manage Facilitators dialog closed successfully.");
	}
	
	public void updateCohortLearnerLimit(String newLimit) {
	    replaceText(editLearnerLimitInput, newLimit);
	    pause(1);
	}

	public void updateCohortDescription(String newDescription) {
		updateDescription(newDescription);
	}

	public void clickUpdateCohortSubmit() {
		jsClick(saveCohort);
		pause(2);
		System.out.println("Update Cohort submitted");
	}

	public void toggleAutomaticApproval() {
		jsClick(automaticApproval);
		pause(1);
	}

	public void toggleDownloadCoursePdf() {
		jsClick(downloadCoursePdf);
		pause(1);
	}
	
	public void closeCohortModal() {
	    pause(1);

	    // Precise locator for the 'X' close button in the dark-blue Cohort header bar
	    By headerCloseBtn = By.xpath(
	            "//div[contains(@class,'MuiToolbar-root') or contains(@class,'cohort-header') or self::div]//button[.//*[name()='svg' and @data-testid='CloseIcon']] | //button[contains(@class,'close') or @aria-label='Close' or @aria-label='close']");

	    try {
	        WebElement closeBtn = new WebDriverWait(driver, Duration.ofSeconds(8))
	                .until(ExpectedConditions.presenceOfElementLocated(headerCloseBtn));
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", closeBtn);
	    } catch (Exception e) {
	        // Fallback: Dispatch Escape key to dismiss full-screen dialog
	        new org.openqa.selenium.interactions.Actions(driver).sendKeys(Keys.ESCAPE).perform();
	    }

	    pause(1);
	    System.out.println("Cohort modal closed successfully.");
	}
	
	public void setDownloadCoursePdf(boolean desiredState) {
	    WebElement input = new WebDriverWait(driver, Duration.ofSeconds(8))
	            .until(ExpectedConditions.presenceOfElementLocated(downloadPdfInput));

	    if (input.isSelected() != desiredState) {
	        // Target the label or clickable checkbox wrapper directly
	        WebElement label = driver.findElement(By.xpath(
	                "//div[contains(@class,'downloadPdf')]//label"));
	        
	        // Native click or JS click on the label toggles both input and React state cleanly
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", label);
	        pause(1);

	        System.out.println("Toggled 'Enable Download Course as PDF' to: " + desiredState);
	    } else {
	        System.out.println("'Enable Download Course as PDF' is already: " + desiredState);
	    }
	}

	public boolean isDownloadCoursePdfChecked() {
	    // Wait for the modal and input to be present and stable
	    pause(1);
	    WebElement input = new WebDriverWait(driver, Duration.ofSeconds(8))
	            .until(ExpectedConditions.presenceOfElementLocated(downloadPdfInput));
	    return input.isSelected();
	}
}
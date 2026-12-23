package com.framespace.test;

import java.time.Duration;
import java.util.Random;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;
import com.framespace.pages.CreateCoursePage;
import com.framespace.pages.ManageCohortsPage;
import com.framespace.pages.PopupPage;

public class ManageCohortsTest extends BaseTest {

	private CreateCoursePage course;
	private ManageCohortsPage cohorts;
	private PopupPage popupPage;

	private final Random random = new Random();
	private final String inviteCode = "Auto" + (1000 + random.nextInt(9000));

	@BeforeClass
	public void setupManageCohorts() {
		openManageCohorts();
	}

	public void openManageCohorts() {
		driver.get("https://fsui.framerspace.com/");

		course = new CreateCoursePage(driver);
		cohorts = new ManageCohortsPage(driver);
		popupPage = new PopupPage(driver);

		// Login
		course.login("testuser1@gmail.com", "Harsh@123");

		// Clear any blocking popups
		popupPage.closeAllPopups(2);

		// Navigate
		cohorts.clickAdvance();
		cohorts.clickManagedCourses();
		cohorts.clickManageCohorts();

		System.out.println("Manage Cohorts Page Opened Successfully");
	}

	private void openCreateCohort() {
		cohorts.clickCreateCohort();
	}

	@Test(priority = 1)
	public void createCohort() {
		openCreateCohort();

		String cohortName = "Automation Cohort " + System.currentTimeMillis();
		cohorts.enterCohortTitle(cohortName);

		cohorts.selectStartDate();
		cohorts.selectEndDate();

		cohorts.enterLearnerLimit("1007");
		cohorts.enterCustomInviteCode(inviteCode);
		cohorts.enterDescription("Automation Cohort created by Selenium.");

		cohorts.clickDownloadCoursePdf();
		cohorts.clickCourseDurationCertificate();
		cohorts.clickAutomaticApproval();

		cohorts.clickSaveCohort();
		cohorts.clickSuccessPopupOk();

		System.out.println("Cohort Created Successfully: " + cohortName);
	}
	
	@Test(priority = 2, dependsOnMethods = "createCohort")
	public void manageFacilitators() {
	    cohorts.openManageFacilitators();

	    // 1. Add Single Facilitator (Search Tab -> OK popup handled)
	    String singleUser = "added-puffin-amber-antonietta";
	    cohorts.addFacilitator(singleUser);
	    System.out.println("Single facilitator added: " + singleUser);

	    // 2. Add Multiple Facilitators (Multiple Tab -> Semicolon separated -> Direct submit)
	    String multiUser1 = "thoughtful-viper-tomato-valerye";
	    String multiUser2 = "pleased-trout-emerald-eveleen";
	    String combinedUsers = multiUser1 + ";" + multiUser2;
	    cohorts.addMultipleFacilitators(combinedUsers);
	    System.out.println("Multiple facilitators submitted: " + combinedUsers);

	    // 3. Verify all three facilitators are in the list
	    Assert.assertTrue(cohorts.isFacilitatorPresentInList(singleUser),
	            "Single facilitator not found in members list: " + singleUser);
	    Assert.assertTrue(cohorts.isFacilitatorPresentInList(multiUser1),
	            "Multiple facilitator 1 not found in members list: " + multiUser1);
	    Assert.assertTrue(cohorts.isFacilitatorPresentInList(multiUser2),
	            "Multiple facilitator 2 not found in members list: " + multiUser2);

	    // 4. Click Close on the main Facilitators modal
	    cohorts.closeManageFacilitators();
	    System.out.println("Manage Facilitators completed successfully.");
	}
	
	@Test(priority = 3, dependsOnMethods = "createCohort")
	public void copyInviteCode() {
		cohorts.clickCopyInviteCode();
		System.out.println("Invite Code Copied Successfully");
	}
	
	@Test(priority = 4, dependsOnMethods = "createCohort")
	public void previewCohortSnapshot() {
		cohorts.clickPreviewCohort();
		cohorts.verifyPreviewOpened();
		cohorts.closePreview();

		System.out.println("Preview Cohort Snapshot verified successfully.");
	}
	
	@Test(priority = 5, dependsOnMethods = "createCohort")
	public void approveLearnerRequest() {
		cohorts.approveLearnerIfPresent();
		System.out.println("Approve Learner Request test completed.");
	}

	@Test(priority = 6, dependsOnMethods = "createCohort")
	public void createDiscussionTopic() {
		cohorts.clickAddDiscussion();
		cohorts.clickAddButton();

		String topicName = "Automation Discussion";
		cohorts.enterTopicTitle(topicName);
		cohorts.enterTopicDescription("Discussion topic created by Selenium Automation.");
		cohorts.clickCreateTopic();

		By topic = By.xpath("//span[contains(text(),'" + topicName + "')]");
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(topic));

		cohorts.closeDiscussionTabAndReturn();
		System.out.println("Discussion Topic Created Successfully");
	}

	@Test(priority = 7, dependsOnMethods = "createCohort", enabled = false)
	public void cohortInsights() {
		cohorts.clickCohortInsights();
		cohorts.verifyCohortInsightsOpened();
		cohorts.downloadInsightsCSV();
		cohorts.closeCohortInsights();

		System.out.println("Cohort Insights verified successfully");
	}

	@Test(priority = 8, dependsOnMethods = "createCohort")
	public void editCohort() {
	    cohorts.clickEditCohort();

	    // 1. Read initial state
	    boolean initialPdfState = cohorts.isDownloadCoursePdfChecked();
	    System.out.println("Initial Download PDF state: " + initialPdfState);

	    // 2. Toggle to target state
	    boolean targetPdfState = !initialPdfState;
	    cohorts.setDownloadCoursePdf(targetPdfState);

	    // 3. Save updates & confirm popup
	    cohorts.clickSaveCohort();
	    cohorts.clickSuccessPopupOk();

	    // 4. Re-open edit form and allow state to hydrate
	    cohorts.clickEditCohort();
	    boolean persistedState = cohorts.isDownloadCoursePdfChecked();
	    Assert.assertEquals(persistedState, targetPdfState, 
	            "Download Course as PDF checkbox state did not persist after saving.");

	    // 5. Close edit modal safely
	    cohorts.closeCohortModal();
	    System.out.println("Edit Cohort and Download PDF checkbox verified successfully.");
	}
}
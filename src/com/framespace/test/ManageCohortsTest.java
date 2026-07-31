package com.framespace.test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.util.Random;
import org.openqa.selenium.By;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.framespace.base.BaseTest;
import com.framespace.pages.CreateCoursePage;
import com.framespace.pages.ManageCohortsPage;

public class ManageCohortsTest extends BaseTest {

	private CreateCoursePage course;
	private ManageCohortsPage cohorts;

	Random random = new Random();

	String inviteCode = "Auto" + (1000 + random.nextInt(9000));

	// ==========================
	// Open Manage Cohorts
	// ==========================

	private void openManageCohorts() {

		driver.get("https://fsui.framerspace.com/");

		course = new CreateCoursePage(driver);
		cohorts = new ManageCohortsPage(driver);

		course.login("testuser1@gmail.com", "Harsh@123");

		course.handlePopups();

		cohorts.clickAdvance();
		cohorts.clickManagedCourses();
		cohorts.clickManageCohorts();

		System.out.println("Manage Cohorts Page Opened Successfully");
	}

	@BeforeClass
	public void setupManageCohorts() {

		openManageCohorts();
	}

	private void openCreateCohort() {

		cohorts.clickCreateCohort();
	}

	// ==========================
	// Create Cohort
	// ==========================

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

		// Paid Cohort
//        cohorts.clickPaidCohort();

//        cohorts.enterPrice("10");

		// Primary Certification
//        cohorts.clickPrimaryCertificationCheckbox();

		cohorts.clickDownloadCoursePdf();

		cohorts.clickCourseDurationCertificate();

		cohorts.clickAutomaticApproval();

		// Save Cohort
		cohorts.clickSaveCohort();

		// Success Popup
		cohorts.clickSuccessPopupOk();

		System.out.println("Cohort Created Successfully");
	}

	// ==========================
	// Open Add Facilitator Dialog
	// ==========================

//    @Test(priority = 2, dependsOnMethods = "createCohort")
//    public void addSingleFacilitator() {
//
//        cohorts.clickAddFacilitator();
//
//        cohorts.clickAddFacilitatorsTab();
//
//        cohorts.searchUser("pleased-trout-emerald-eveleen");
//
//        cohorts.clickAddSearchedUser();
//        
//        cohorts.clickSuccessPopupOk();
//
//        System.out.println("Single Facilitator Added Successfully");
//    }

	// ==========================
	// Add Multiple Facilitators
	// ==========================

//    @Test(priority = 3, dependsOnMethods = "createCohort")
//    public void addMultipleFacilitators() {
//
//        cohorts.clickAddFacilitator();
//
//        cohorts.clickAddMultipleFacilitators();
//
//        cohorts.enterUniqueIds("pleased-trout-emerald-eveleen");
//
//        cohorts.clickAddFacilitators();
//
//        System.out.println("Multiple Facilitators Added Successfully");
//    }

	// ==========================
	// Create Discussion Topic
	// ==========================

	@Test(priority = 4, dependsOnMethods = "createCohort")
	public void createDiscussionTopic() {

		cohorts.clickAddDiscussion();

		cohorts.clickAddButton();

		cohorts.enterTopicTitle("Automation Discussion");

		cohorts.enterTopicDescription("Discussion topic created by Selenium Automation.");

		cohorts.clickCreateTopic();

		// Verify topic created
		By topic = By.xpath("//span[contains(text(),'Automation Discussion')]");

		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(topic));

		// Return to previous tab
		cohorts.closeDiscussionTabAndReturn();

		System.out.println("Discussion Topic Created Successfully");
	}

	@Test(priority = 5, dependsOnMethods = "createCohort")
	public void copyInviteCode() {

		cohorts.clickCopyInviteCode();

		System.out.println("Invite Code Copied Successfully");
	}

//	@Test(priority = 6, dependsOnMethods = "createCohort")
//	public void previewCohortSnapshot() {
//
//		cohorts.clickPreviewCohort();
//
//		cohorts.verifyPreviewOpened();
//
//		cohorts.closePreview();
//
//		System.out.println("Preview Cohort Snapshot verified successfully");
//	}
	
	@Test(priority = 7, dependsOnMethods = "createCohort")
	public void approveLearnerRequest() {

	    cohorts.approveLearnerIfPresent();

	    System.out.println("Approve Learner Request test completed.");
	}
	
	@Test(priority = 8, dependsOnMethods = "createCohort")
	public void cohortInsights() {

	    cohorts.clickCohortInsights();

	    cohorts.verifyCohortInsightsOpened();

	    cohorts.downloadInsightsCSV();      // Optional

	    cohorts.closeCohortInsights();

	    System.out.println("Cohort Insights verified successfully");
	}
}
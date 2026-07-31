package com.framespace.test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;
import com.framespace.pages.CreateCoursePage;
import com.framespace.pages.ManageCoursePage;

public class ManageCourseTest extends BaseTest {

	private CreateCoursePage course;
	private ManageCoursePage manageCourse;

	private String parentWindow;

	// ==========================
	// Open Managed Courses
	// ==========================

	private void openManagedCourses() {

		driver.get("https://fsui.framerspace.com/");

		course = new CreateCoursePage(driver);
		manageCourse = new ManageCoursePage(driver);

		course.login("testuser1@gmail.com", "Harsh@123");
		course.handlePopups();

		manageCourse.clickAdvance();
		manageCourse.clickManagedCourses();

		// Save the Manage Courses tab
		parentWindow = driver.getWindowHandle();

		System.out.println("Managed Courses Page Opened Successfully");
	}

	@Override
	@BeforeClass
	public void setup() {
		super.setup();
		openManagedCourses();
	}

	// ==========================
	// TESTS
	// ==========================

	@Test(priority = 1)
	public void verifyCopyCourseLink() {

		manageCourse.clickCopyCourseLink();

		System.out.println("Copy Course Link button clicked successfully.");
	}

//
	@Test(priority = 2)
	public void verifyViewCourse() throws Exception {

		manageCourse.clickViewCourse();

		Thread.sleep(3000);

		// Switch to the newly opened tab
		for (String window : driver.getWindowHandles()) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		System.out.println("View Course URL : " + driver.getCurrentUrl());

		// Close View Course tab
		driver.close();

		// Return to Manage Courses tab
		driver.switchTo().window(parentWindow);

		Thread.sleep(2000);

		System.out.println("Returned to Manage Courses");
	}

//
	@Test(priority = 3)
	public void verifySimpleAssessmentDashboard() {

		driver.switchTo().window(parentWindow);

		manageCourse.clickAssessmentDashboard();

		manageCourse.selectSimpleAssessmentRule();

		manageCourse.enterMinimumScore("80");

		manageCourse.clickSave();

		manageCourse.closeAssessmentDashboard();

		System.out.println("Simple Assessment Rule verified successfully.");
	}

//    
	@Test(priority = 4)
	public void verifyAdvancedAssessmentDashboard() {

		driver.switchTo().window(parentWindow);

		manageCourse.clickAssessmentDashboard();

		manageCourse.selectAdvancedAssessmentRule();

		manageCourse.enterDomainAPercentage("30");
		manageCourse.enterDomainBPercentage("40");
		manageCourse.enterDomainCPercentage("70");

		// Click Add Assessment Domain
		manageCourse.clickAddAssessmentDomain();

		// Click final Save
		manageCourse.clickSave();

		// Close popup
		manageCourse.closeAssessmentDashboard();

		System.out.println("Advanced Assessment Rule verified successfully.");
	}

	@Test(priority = 5)
	public void verifyApproveLearnerRequest() {

//        driver.switchTo().window(parentWindow);

		manageCourse.approveLearnerRequestIfAvailable();

		System.out.println("Approve Learner Request test completed.");

		manageCourse.closeLearnerRequestPopupIfOpen();
	}

//    
	@Test(priority = 6)
	public void verifyCreateDiscussionTopic() throws Exception {

		driver.switchTo().window(parentWindow);

		manageCourse.clickAddDiscussion();

		Thread.sleep(3000);

		manageCourse.switchToDiscussionTab();

		manageCourse.clickCreateTopic();

		manageCourse.enterTopicTitle("Automation Discussion Topic");

		manageCourse.enterTopicDescription("This discussion topic was created using Selenium automation.");

		manageCourse.clickCreateTopicButton();

		Thread.sleep(3000);

		// Close Discussion tab
		driver.close();

		// Return to Manage Course tab
		driver.switchTo().window(parentWindow);

		Thread.sleep(2000);

		System.out.println("Returned to Manage Course tab.");
		System.out.println("Discussion Topic created successfully.");
	}

	@Test(priority = 7)
	public void verifyViewAndCopyJsonLink() throws Exception {

		driver.switchTo().window(parentWindow);

		// Open Copy, Backup & Translate page
		manageCourse.clickCopyBackupTranslate();

		Thread.sleep(2000);

		// Switch to Copy/Backup tab
		manageCourse.switchToNewestTab();

		String copyBackupTab = driver.getWindowHandle();

		// Export JSON
		manageCourse.clickExportAsJson();

		// Open JSON in new tab
		manageCourse.clickViewJson();

		Thread.sleep(2000);

		// Switch to JSON tab
		manageCourse.switchToNewestTab();

		System.out.println("JSON URL : " + driver.getCurrentUrl());

		// Close JSON tab
		driver.close();

		// Return to Copy/Backup tab
		driver.switchTo().window(copyBackupTab);

		Thread.sleep(2000);

		// Copy JSON Link
		manageCourse.clickCopyJsonLink();

		Thread.sleep(2000);

		System.out.println("JSON Link copied successfully.");

		// ==========================
		// Translate Course
		// ==========================

		manageCourse.selectTranslateFromLanguage("English");

		manageCourse.selectTranslateTargetLanguage("Hindi");

		manageCourse.clickTranslateSubmit();

		Thread.sleep(4000);

		System.out.println("Course translation submitted successfully.");

		// Close Copy/Backup tab
		driver.close();

		// Return to Manage Courses
		driver.switchTo().window(parentWindow);

		Thread.sleep(2000);

		System.out.println("Returned to Manage Courses.");
	}

	@Test(priority = 8)
	public void verifyCreateCopyCourse() throws Exception {

		driver.switchTo().window(parentWindow);

		// Open Copy, Backup & Translate page
		manageCourse.clickCopyBackupTranslate();

		Thread.sleep(2000);

		// Switch to Copy/Backup tab
		manageCourse.switchToNewestTab();

		String copyBackupTab = driver.getWindowHandle();

		// Click Create Copy Course
		manageCourse.clickCreateCopyCourse();

		Thread.sleep(2000);

		// Enter copied course title and create copy
		manageCourse.createCourseCopy("Automation Copy Course");

		Thread.sleep(2000);

		// Click OK on success popup
		manageCourse.clickCopySuccessOk();

		Thread.sleep(2000);

		// Switch to copied course tab
		manageCourse.switchToNewestTab();

//		String copiedCourseTab = driver.getWindowHandle();

		System.out.println("Copied Course URL : " + driver.getCurrentUrl());

//		Thread.sleep(2000);

		// Close copied course tab (Tab 3)
		driver.close();

		// Back to Copy/Backup tab (Tab 2)
		driver.switchTo().window(copyBackupTab);

		System.out.println("Returned to Copy/Backup tab.");

//		Thread.sleep(2000);

		// Close Copy/Backup tab (Tab 2)
		driver.close();

		// Back to Parent tab (Tab 1)
		driver.switchTo().window(parentWindow);
		
		System.out.println("Returned to Manage Courses.");
	}
}
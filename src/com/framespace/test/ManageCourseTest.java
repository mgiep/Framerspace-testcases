package com.framespace.test;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;
import com.framespace.pages.CreateCoursePage;
import com.framespace.pages.ManageCoursePage;
import com.framespace.pages.PopupPage;

public class ManageCourseTest extends BaseTest {

	private CreateCoursePage course;
	private ManageCoursePage manageCourse;

	private String parentWindow;

	// ==========================
	// TAB HELPERS
	// ==========================

	private String switchToNewTab(Set<String> previousHandles) {
		new WebDriverWait(driver, Duration.ofSeconds(15))
				.until(d -> d.getWindowHandles().size() > previousHandles.size());

		for (String handle : driver.getWindowHandles()) {
			if (!previousHandles.contains(handle)) {
				driver.switchTo().window(handle);
				return handle;
			}
		}
		throw new IllegalStateException("No new tab found after waiting.");
	}

	private void cleanupChildTabs() {
		if (parentWindow == null) {
			return;
		}
		for (String handle : driver.getWindowHandles()) {
			if (!handle.equals(parentWindow)) {
				driver.switchTo().window(handle);
				driver.close();
			}
		}
		driver.switchTo().window(parentWindow);
	}

	// ==========================
	// Open Managed Courses
	// ==========================

	private void openManagedCourses() {
		driver.get("https://fsui.framerspace.com/");

		course = new CreateCoursePage(driver);
		manageCourse = new ManageCoursePage(driver);
		PopupPage popupPage = new PopupPage(driver);

		course.login("testuser1@gmail.com", "Harsh@123");

		// Clear popups so the top navbar isn't blocked by a modal overlay
		popupPage.closeAllPopups(2);

		manageCourse.clickAdvance();
		manageCourse.clickManagedCourses();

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

	@Test(priority = 2)
	public void verifyViewCourse() throws Exception {
		try {
			Set<String> before = new HashSet<>(driver.getWindowHandles());
			manageCourse.clickViewCourse();
			switchToNewTab(before);

			System.out.println("View Course URL : " + driver.getCurrentUrl());

			manageCourse.clickEnrollNowIfAvailable();

			driver.close();
			driver.switchTo().window(parentWindow);
			Thread.sleep(2000);

			System.out.println("Returned to Manage Courses");
		} finally {
			cleanupChildTabs();
		}
	}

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

	@Test(priority = 4)
	public void verifyAdvancedAssessmentDashboard() {
		driver.switchTo().window(parentWindow);

		manageCourse.clickAssessmentDashboard();
		manageCourse.selectAdvancedAssessmentRule();

		manageCourse.enterDomainAPercentage("30");
		manageCourse.enterDomainBPercentage("40");
		manageCourse.enterDomainCPercentage("70");

		manageCourse.clickAddAssessmentDomain();
		manageCourse.clickSave();
		manageCourse.closeAssessmentDashboard();

		System.out.println("Advanced Assessment Rule verified successfully.");
	}

	@Test(priority = 5)
	public void verifyApproveLearnerRequest() throws Exception {
		driver.switchTo().window(parentWindow);
		driver.navigate().refresh();
		Thread.sleep(2000);

		manageCourse.approveLearnerRequestIfAvailable();
		System.out.println("Approve Learner Request test completed.");
		manageCourse.closeLearnerRequestPopupIfOpen();
	}

	@Test(priority = 6)
	public void verifyCreateDiscussionTopic() throws Exception {
		try {
			driver.switchTo().window(parentWindow);

			Set<String> before = new HashSet<>(driver.getWindowHandles());
			manageCourse.clickAddDiscussion();
			switchToNewTab(before);

			manageCourse.clickCreateTopic();
			manageCourse.enterTopicTitle("Automation Discussion Topic");
			manageCourse.enterTopicDescription("This discussion topic was created using Selenium automation.");
			manageCourse.clickCreateTopicButton();

			Thread.sleep(3000);

			driver.close();
			driver.switchTo().window(parentWindow);
			Thread.sleep(2000);

			System.out.println("Returned to Manage Course tab.");
			System.out.println("Discussion Topic created successfully.");
		} finally {
			cleanupChildTabs();
		}
	}

	@Test(priority = 7)
	public void verifyViewAndCopyJsonLink() throws Exception {
		try {
			driver.switchTo().window(parentWindow);

			// 1. Open Duplicate / Backup tab (Tab 2)
			Set<String> beforeBackup = new HashSet<>(driver.getWindowHandles());
			manageCourse.clickCopyBackupTranslate();
			String copyBackupTab = switchToNewTab(beforeBackup);

			// Export JSON
			manageCourse.clickExportAsJson();

			// 2. Open JSON in new tab (Tab 3)
			Set<String> beforeJson = new HashSet<>(driver.getWindowHandles());
			manageCourse.clickViewJson();
			switchToNewTab(beforeJson);

			System.out.println("JSON URL : " + driver.getCurrentUrl());

			// Close JSON tab (Tab 3) and return to Tab 2
			driver.close();
			driver.switchTo().window(copyBackupTab);
			Thread.sleep(2000);

			// Copy JSON Link
			manageCourse.clickCopyJsonLink();
			Thread.sleep(2000);
			System.out.println("JSON Link copied successfully.");

			// Translate Course
			manageCourse.selectTranslateFromLanguage("English");
			manageCourse.selectTranslateTargetLanguage("Hindi");
			manageCourse.clickTranslateSubmit();

			Thread.sleep(4000);
			System.out.println("Course translation submitted successfully.");

			// Close Tab 2 and return to Tab 1
			driver.close();
			driver.switchTo().window(parentWindow);
			Thread.sleep(2000);

			System.out.println("Returned to Manage Courses.");
		} finally {
			cleanupChildTabs();
		}
	}

	@Test(priority = 8)
	public void verifyCreateCopyCourse() throws Exception {
		try {
			driver.switchTo().window(parentWindow);

			// 1. Open Duplicate / Backup tab (Tab 2)
			Set<String> beforeBackup = new HashSet<>(driver.getWindowHandles());
			manageCourse.clickCopyBackupTranslate();
			String copyBackupTab = switchToNewTab(beforeBackup);

			// Click Create Copy Course
			manageCourse.clickCreateCopyCourse();
			Thread.sleep(2000);

			// Enter copied course title and create copy
			manageCourse.createCourseCopy("Automation Copy Course");
			Thread.sleep(2000);

			// Click OK on success popup
			Set<String> beforeOk = new HashSet<>(driver.getWindowHandles());
			manageCourse.clickCopySuccessOk();
			Thread.sleep(2000);

			// Switch if clicking OK opened a 3rd tab; otherwise stay on the navigated tab
			if (driver.getWindowHandles().size() > beforeOk.size()) {
				switchToNewTab(beforeOk);
			}

			System.out.println("Copied Course URL : " + driver.getCurrentUrl());

			// 2. Enroll in the newly copied course (Enroll Now -> Self-Directed Cohort)
			manageCourse.clickEnrollNowIfAvailable();

			// Close any opened child tabs and return to Manage Courses (Tab 1)
			cleanupChildTabs();
			System.out.println("Returned to Manage Courses.");
		} finally {
			cleanupChildTabs();
		}
	}
}
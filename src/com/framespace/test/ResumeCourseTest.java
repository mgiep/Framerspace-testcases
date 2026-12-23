package com.framespace.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.framespace.pages.LoginPage;
import com.framespace.pages.ResumeCoursePage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class ResumeCourseTest {

	WebDriver driver;
	LoginPage loginPage;
	ResumeCoursePage resumeCoursePage;

	private final String EMAIL = "testuser1@gmail.com";
	private final String PASSWORD = System.getenv("TEST_PASSWORD") != null 
			? System.getenv("TEST_PASSWORD") 
			: "Harsh@123";

	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://fsui.framerspace.com/");

		loginPage = new LoginPage(driver);
		resumeCoursePage = new ResumeCoursePage(driver);

		resumeCoursePage.pause(2);

		// Perform login
		loginPage.clickLoginButtonOnHome();
		resumeCoursePage.pause(2);

		loginPage.loginAs(EMAIL, PASSWORD);
		resumeCoursePage.pause(3);
	}

	@Test(description = "Verify user can resume course and stay inside view before navigating back")
	public void testResumeCourseFlow() {

		// 1. Try resolving via "Yes, Resume" modal
		boolean resumedFromModal = resumeCoursePage.clickYesResumeModalIfPresent();

		// 2. If modal was not present, click 'Resume top course' card
		if (!resumedFromModal) {
			resumeCoursePage.clickCloseIfPresent();
			resumeCoursePage.clickResumeTopCourse();
		}

		// 3. Verify course is displayed
		Assert.assertTrue(resumeCoursePage.isCoursePageLoaded(),
				"Failed to resume course: Course screen did not load after clicking resume.");

		// 4. STAY INSIDE THE COURSE FOR 3 SECONDS so you can see it visually
		System.out.println("Course loaded successfully. Staying on course page for 3 seconds...");
		resumeCoursePage.pause(15);

		// 5. Now navigate back to Home
		resumeCoursePage.clickHome();
		resumeCoursePage.pause(2);
	}

	@AfterClass
	public void tearDown() {
		// Keep browser open 3 seconds at the end so you can inspect final state
		if (resumeCoursePage != null) {
			resumeCoursePage.pause(3);
		}
		if (driver != null) {
			driver.quit();
		}
	}
}
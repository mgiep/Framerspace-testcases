package com.framespace.test;

import java.nio.file.Paths;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.framespace.pages.BasicBlockPage;
import com.framespace.pages.CourseEditorPage;
import com.framespace.pages.CreateCoursePage;
import com.framespace.pages.LoginPage;
import com.framespace.pages.PopupPage;

public class BaseCourseEditorTest {

	protected WebDriver driver;
	protected LoginPage loginPage;
	protected PopupPage popupPage;
	protected CreateCoursePage course;
	protected CourseEditorPage editor;
	protected BasicBlockPage basic;

	private final String EMAIL = "testuser1@gmail.com";
	private final String PASSWORD = "Harsh@123";

	// Helper method reusable across BaseCourseEditorTest and BasicBlockTest
	protected String getTestDataFilePath(String fileName) {
		return Paths.get(System.getProperty("user.dir"), "testdata", fileName)
				.toAbsolutePath()
				.toString();
	}

	@BeforeClass
	public void setupCourseEditor() {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\skhha\\.cache\\selenium\\chromedriver\\win64\\158.0.8127.107\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

		driver.get("https://fsui.framerspace.com/");

		loginPage = new LoginPage(driver);
		popupPage = new PopupPage(driver);
		course = new CreateCoursePage(driver);
		editor = new CourseEditorPage(driver);
		basic = new BasicBlockPage(driver);

		// Uses the fixed LoginPage with native Actions click
		loginPage.clickLoginButtonOnHome();
		loginPage.loginAs(EMAIL, PASSWORD);
		popupPage.closeAllPopups(4);

		course.openManagedCourses();

		editor.clickViewAsEditor();
		editor.switchToNewTab();

		System.out.println("Current URL After Editor = " + driver.getCurrentUrl());

		editor.clickAddBlock();
		basic.selectModuleContainer();
		basic.createModuleContainer(getTestDataFilePath("Course2.png"), "Automation Module",
				"Module created by Selenium");
		basic.openCreatedModuleContainer();
	}

	protected void openBasicBlock() {
		editor.clickAddBlock();
	}

	protected void openAdvancedBlock() {
		editor.clickAddBlock();
		editor.clickAdvancedBlocks();
	}

	protected void openMediaBlock() {
		editor.clickAddBlock();
		editor.clickMediaBlocks();
	}

	protected void openUserInputBlock() {
		editor.clickAddBlock();
		editor.clickUserInputBlocks();
	}

	@AfterClass(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
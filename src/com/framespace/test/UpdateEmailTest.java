package com.framespace.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.framespace.pages.LoginPage;
import com.framespace.pages.PopupPage;
import com.framespace.pages.UpdateEmailPage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class UpdateEmailTest {

	WebDriver driver;

	LoginPage loginPage;
	PopupPage popupPage;
	UpdateEmailPage updateEmailPage;

	private final String EMAIL = "testuser1@gmail.com";
	private final String PASSWORD = "Harsh@123";

	@BeforeClass
	public void setUp() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://fsui.framerspace.com/");

		loginPage = new LoginPage(driver);
		popupPage = new PopupPage(driver);
		updateEmailPage = new UpdateEmailPage(driver);

		// Login only once and close post-login popups via PopupPage
		loginPage.clickLoginButtonOnHome();
		loginPage.loginAs(EMAIL, PASSWORD);
		popupPage.closeAllPopups(4);
	}

	private void navigateToUpdateEmail() {
		updateEmailPage.openUpdateEmailPopup();
	}

	@Test(priority = 1)
	public void updateEmailWithExistingEmailTest() {

		navigateToUpdateEmail();

		updateEmailPage.updateEmail("skhharsh8@gmail.com");
		updateEmailPage.saveEmail();

		Assert.assertTrue(updateEmailPage.isExistingEmailErrorDisplayed(),
				"Expected existing email validation message was not displayed");
	}

	@Test(priority = 2, dependsOnMethods = "updateEmailWithExistingEmailTest")
	public void updateEmailSuccessfullyTest() {

		// Same popup remains open
		updateEmailPage.updateEmail("testuser1@gmail.com");
		updateEmailPage.saveEmail();

		Assert.assertTrue(updateEmailPage.isEmailUpdatedSuccessfully(), "Email update failed");
	}

	@AfterClass
	public void tearDown() {

		if (driver != null) {
			driver.quit();
		}
	}
}
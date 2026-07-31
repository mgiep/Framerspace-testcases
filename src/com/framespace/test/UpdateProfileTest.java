package com.framespace.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.framespace.pages.LoginPage;
import com.framespace.pages.UpdateProfilePage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class UpdateProfileTest {

	WebDriver driver;

	LoginPage loginPage;
	UpdateProfilePage updateProfilePage;

	private final String EMAIL = "testuser1@gmail.com";
	private final String PASSWORD = "Harsh@123";

	@BeforeMethod
	public void setUp() {

		driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

		driver.get("https://fsui.framerspace.com/");

		loginPage = new LoginPage(driver);
		updateProfilePage = new UpdateProfilePage(driver);
	} 
	private void loginAndNavigateToAccount() {

		loginPage.clickLoginButtonOnHome();

		loginPage.loginAs(EMAIL, PASSWORD);

		updateProfilePage.handlePopups();

		updateProfilePage.openAccountPage();
	}

	@Test(priority = 1)
	public void updateProfileTest() {

		loginAndNavigateToAccount();

		String imagePath = "C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\profile.jpg";

		updateProfilePage.uploadProfilePicture(imagePath);

		updateProfilePage.updateProfile("John Wick", "QA Engineer", "ABC Company", "About me", "Bangalore", "India",
				"Karnataka", "Male", "Hindi", "English", "9876543210", "Harsh@123", "Harsh@123");

		updateProfilePage.clickUpdateProfile();

		Assert.assertTrue(updateProfilePage.isProfileUpdatedSuccessfully(), "Profile update failed");
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {

		if (driver != null) {
			driver.quit();
		}
	}
}
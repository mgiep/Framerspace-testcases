package com.framespace.test;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.framespace.pages.LoginPage;
import com.framespace.pages.PopupPage;
import com.framespace.pages.UpdateProfilePage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class UpdateProfileTest {

	WebDriver driver;

	LoginPage loginPage;
	PopupPage popupPage;
	UpdateProfilePage updateProfilePage;

	private final String EMAIL = "testuser1@gmail.com";
	private final String PASSWORD = "Harsh@123";

	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

		driver.get("https://fsui.framerspace.com/");

		loginPage = new LoginPage(driver);
		popupPage = new PopupPage(driver);
		updateProfilePage = new UpdateProfilePage(driver);

		loginPage.clickLoginButtonOnHome();
		loginPage.loginAs(EMAIL, PASSWORD);
		popupPage.closeAllPopups(4);
	}

	@Test(priority = 1)
	public void updateProfileTest() throws InterruptedException {
		updateProfilePage.openAccountPage();

		File imageFile = new File("testdata/images.jpg");
		Assert.assertTrue(imageFile.exists(), "Image file not found at: " + imageFile.getAbsolutePath());
		updateProfilePage.uploadProfilePicture(imageFile.getAbsolutePath());

		updateProfilePage.updateProfile("John Wick", "QA Engineer", "ABC Company", "About me", "Bangalore", "India",
				"Karnataka", "Male", "Hindi", "English", "9876543210", "Harsh@123", "Harsh@123");

		updateProfilePage.clickUpdateProfile();

		Assert.assertTrue(updateProfilePage.isProfileUpdatedSuccessfully(), "Profile update failed");
		Thread.sleep(1500); // Briefly show success message before closing
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
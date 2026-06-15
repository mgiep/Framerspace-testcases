package com.framespace.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.framespace.pages.LoginPage;
import com.framespace.pages.UpdateEmailPage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class UpdateEmailTest {

    WebDriver driver;

    LoginPage loginPage;
    UpdateEmailPage updateEmailPage;

    private final String EMAIL = "testuser1@gmail.com";
    private final String PASSWORD = "Harsh@123";

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://fsui.framerspace.com/");

        loginPage = new LoginPage(driver);
        updateEmailPage = new UpdateEmailPage(driver);
    }

    private void loginAndNavigateToUpdateEmail() {

        loginPage.clickLoginButtonOnHome();

        loginPage.loginAs(
                EMAIL,
                PASSWORD);

        updateEmailPage.handlePopups();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        updateEmailPage.openUpdateEmailPopup();
    }

    @Test(priority = 1)
    public void updateEmailWithExistingEmailTest() {

        loginAndNavigateToUpdateEmail();

        // Existing email of another user
        updateEmailPage.updateEmail(
                "skhharsh8@gmail.com");

        updateEmailPage.saveEmail();

        Assert.assertTrue(
                updateEmailPage.isExistingEmailErrorDisplayed(),
                "Expected error message was not displayed");
    }

    @Test(priority = 2, enabled = true)
    public void updateEmailSuccessfullyTest() {

        loginAndNavigateToUpdateEmail();

        // Use only if you have a dedicated automation account
        updateEmailPage.updateEmail(
                "testuser1@gmail.com");

        updateEmailPage.saveEmail();

        Assert.assertTrue(
                updateEmailPage.isEmailUpdatedSuccessfully(),
                "Email update failed");
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {

        Thread.sleep(5000);

        if (driver != null) {
            driver.quit();
        }
    }
}
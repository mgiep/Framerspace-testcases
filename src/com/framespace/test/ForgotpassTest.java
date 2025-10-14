package com.framespace.test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import com.framespace.base.BaseTest;
import com.framespace.pages.ForgotpassPage;
import com.framespace.pages.LoginPageFP;

public class ForgotpassTest extends BaseTest {

    private ForgotpassPage forgotpassPage;
    private LoginPageFP loginPage;

    @BeforeMethod
    public void setUp() {
        driver.get("https://fsui.framerspace.com/");
        forgotpassPage = new ForgotpassPage(driver);
        loginPage = new LoginPageFP(driver);
    }

    @Test(priority = 1)
    public void testValidEmail() {
        loginPage.clickLoginButton();
        forgotpassPage.clickForgotPasswordLink();
        forgotpassPage.enterEmail("testing+2@gmail.com");
        forgotpassPage.clickRetrieveButton();

        Assert.assertTrue(
            forgotpassPage.isConfirmationMessageDisplayed(),
            "Confirmation message was not displayed for valid email."
        );
    }

    @Test(priority = 2)
    public void testInvalidEmailFormat() {
        loginPage.clickLoginButton();
        forgotpassPage.clickForgotPasswordLink();
        forgotpassPage.enterEmail("manognagmail.com"); // Missing '@'
        forgotpassPage.clickRetrieveButton();

        Assert.assertTrue(
            forgotpassPage.isErrorMessageDisplayed(),
            "Error message was not displayed for invalid email format."
        );
    }

    @Test(priority = 3)
    public void testEmptyEmailInput() {
        loginPage.clickLoginButton();
        forgotpassPage.clickForgotPasswordLink();
        forgotpassPage.enterEmail(""); // Empty field
        forgotpassPage.clickRetrieveButton();

        Assert.assertTrue(
            forgotpassPage.isErrorMessageDisplayed(),
            "Error message was not displayed for empty email input."
        );
    }

    @Test(priority = 4)
    public void testInvalidEmailMissingDotCom() {
        loginPage.clickLoginButton();
        forgotpassPage.clickForgotPasswordLink();
        forgotpassPage.enterEmail("manogna@gmail"); // Missing '.com'
        forgotpassPage.clickRetrieveButton();

        Assert.assertTrue(
            forgotpassPage.isErrorMessageDisplayed(),
            "Error message was not displayed for email missing top-level domain."
        );
    }

    @Test(priority = 5)
    public void testBackToLoginFromForgotPassword() {
        loginPage.clickLoginButton();
        forgotpassPage.clickForgotPasswordLink();
        forgotpassPage.clickBackToLoginLink();

        // Optional: Add assertion to verify login modal is now visible
        // Assert.assertTrue(loginPage.isLoginModalVisible());
    }

    @Test(priority = 6)
    public void testMalformedSpecialCharEmail() {
        loginPage.clickLoginButton();
        forgotpassPage.clickForgotPasswordLink();
        forgotpassPage.enterEmail("@#$"); // Clearly invalid
        forgotpassPage.clickRetrieveButton();

        Assert.assertTrue(
            forgotpassPage.isErrorMessageDisplayed(),
            "Error message was not displayed for malformed email with special characters."
        );
    }
}
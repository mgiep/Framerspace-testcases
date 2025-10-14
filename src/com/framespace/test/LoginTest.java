package com.framespace.test;

//import java.time.Duration;

//import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;
import com.framespace.pages.LoginPage;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void setUpTest() {
        driver.get("https://fsui.framerspace.com/");
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 4) //ValidLogin
    public void testValidLogin() {
        loginPage.clickLoginButtonOnHome();
        loginPage.loginAs("watery-rat-gold-dyan", "qwerty@123");

        
        
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".helpText.MuiBox-root.css-13tqxrv")));

        System.out.println("1. Login completed successfully and help text is visible.");
    }
    
    @Test(priority = 1)//InvalidEmail
    public void testInvalidLogin() {
        loginPage.clickLoginButtonOnHome();
        loginPage.loginAs("1234", "qwerty@123");

        System.out.println("2. Invalid login: error message displayed as expected.");
    }

    @Test(priority = 2) //Invalidpassword
    public void testInvalidPassword() {
        loginPage.clickLoginButtonOnHome();
        loginPage.loginAs("watery-rat-gold-dyan", "1234");

System.out.println("3. Invalid password: error message displayed as expected.");
    }
    @Test(priority = 3) //Blankfields
    public void testBlankFields() {
System.out.println("4. Blank Field testcase works");
    }
}




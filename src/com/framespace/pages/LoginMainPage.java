package com.framespace.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class LoginMainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By loginButtonHome = By.cssSelector(".buttonMain.null.secondary.undefined");
    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By submitButton = By.cssSelector("button[type='submit']");
//    private By helpText = By.cssSelector(".helpText");

    public LoginMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickLoginButtonOnHome() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonHome)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
    }

    public void clickSubmitButton() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public void loginAs(String username, String password) {
        clickLoginButtonOnHome();
        enterUsername(username);
        enterPassword(password);
        clickSubmitButton();
    }

//    public boolean waitForErrorMessage() {
//        try {
//            wait.until(ExpectedConditions.visibilityOfElementLocated(helpText));
//            return true;
//        } catch (TimeoutException e) {
//            return false;
//        }
//    }

    public boolean isLoginModalOpen() {
        return driver.findElements(emailField).size() > 0;
    }
}
package com.framespace.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;

    private By loginButtonHome = By.cssSelector(".buttonMain.null.secondary.undefined");
    private By usernameField = By.id("email");
    private By passwordField = By.id("password");
    private By submitButton = By.cssSelector("button[type='submit']");

    // Added locator for help/error message
    private By helpText = By.cssSelector(".helpText");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLoginButtonOnHome() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonHome)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
    }

    public void enterUsername(String username) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
    }

    public void enterPassword(String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
    }

    public void clickSubmitButton() {
        driver.findElement(submitButton).click();
    }

    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickSubmitButton();
    }

  
    public boolean waitForErrorMessage() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(helpText));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

   
    public boolean isLoginModalOpen() {
        return driver.findElements(usernameField).size() > 0;
    }
}

package com.framespace.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ForgotpassPage {

    private WebDriver driver;

    // Locators (updated error message class-based selector)
    private By emailField = By.id("email");
    private By retrieveButton = By.cssSelector("button.rounded-lg");
    private By backToLoginLink = By.cssSelector(".whitespace-nowrap.ml-3.font-semibold.text-gray-900.underline.underline-offset-4");
    private By forgotPasswordLink = By.cssSelector(".text-center.text-sm.font-medium.text-gray-600");
    private By errorMessage = By.cssSelector(".text-xs.text-red-500");

    // Constructor
    public ForgotpassPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickForgotPasswordLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
    }

    public void enterEmail(String email) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
    }

    public void clickRetrieveButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(retrieveButton)).click();
    }

    public void clickBackToLoginLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(backToLoginLink)).click();
    }

    public boolean isConfirmationMessageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement confirmationMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("alert-border-3"))
        );
        return confirmationMsg.isDisplayed();
    }


    public boolean isErrorMessageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(errorMessage)
        );
        return errorMsg.isDisplayed();
    }
}
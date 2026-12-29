package com.framespace.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ForgotpassPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By emailField = By.id("email");
    private By retrieveButton = By.cssSelector("button.rounded-lg");
    private By backToLoginLink = By.cssSelector(".whitespace-nowrap.ml-3.font-semibold.text-gray-900.underline.underline-offset-4");
    private By forgotPasswordLink = By.cssSelector(".text-center.text-sm.font-medium.text-gray-600");

    // Matches inline red error text OR Flowbite/Tailwind alert banners (excluding the green success alert-border-3)
    private By errorMessage = By.cssSelector(
        "[class*='text-red'], [role='alert']:not(#alert-border-3), [id^='alert-border']:not(#alert-border-3)"
    );

    // Constructor
    public ForgotpassPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Actions
    public void clickForgotPasswordLink() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
    }

    public void enterEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        field.clear();
        field.sendKeys(email);
    }

    public void clickRetrieveButton() {
        wait.until(ExpectedConditions.elementToBeClickable(retrieveButton)).click();
    }

    public void clickBackToLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(backToLoginLink)).click();
    }

    public boolean isConfirmationMessageDisplayed() {
        WebElement confirmationMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("alert-border-3"))
        );
        return confirmationMsg.isDisplayed();
    }

    public boolean isErrorMessageDisplayed() {
        // 1. Check if HTML5 native browser validation blocked submission (e.g., empty or missing '@')
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        String nativeValidation = field.getAttribute("validationMessage");
        if (nativeValidation != null && !nativeValidation.isEmpty()) {
            return true;
        }

        // 2. Otherwise wait for the custom UI error text or alert banner
        WebElement errorMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(errorMessage)
        );
        return errorMsg.isDisplayed();
    }
}
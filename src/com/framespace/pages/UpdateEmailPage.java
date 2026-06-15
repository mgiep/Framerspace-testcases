package com.framespace.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;
import java.util.List;


public class UpdateEmailPage {

    WebDriver driver;

    public UpdateEmailPage(WebDriver driver) {
        this.driver = driver;
    }

    // Resume Popup Close
    By resumePopupClose =
            By.xpath("//button[.//*[contains(@data-testid,'CloseIcon')]]");

    // Profile Icon
    By profileIcon = By.cssSelector("div[aria-label='Profile']");
    
    By updateEmailOption =
            By.xpath("//div[contains(@class,'profileList') and normalize-space()='Update Email']");

    // Email Field inside popup
    By emailField =
            By.xpath("//input[@placeholder='Email']");

    // Save Email Button
    By saveEmailButton =
            By.xpath("//button[contains(text(),'Save Email')]");

    // Success Message (Update after checking actual toast)
    By successMessage =
            By.xpath("//*[contains(text(),'Your email has been successfully updated')]");
    
    By existingEmailError =
            By.xpath(
                "//*[contains(text(),'The email is already being used by other user')]");

    public void handlePopups() {

    WebDriverWait wait =
            new WebDriverWait(driver,
                    Duration.ofSeconds(5));

    try {

        while (true) {

            List<WebElement> closeButtons =
                    driver.findElements(
                            By.xpath(
                                "//button[.//*[contains(@data-testid,'CloseIcon')]]"));

            if (closeButtons.isEmpty()) {

                System.out.println(
                        "No more popups found");

                break;
            }

            WebElement closeBtn =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    closeButtons.get(0)));

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            closeBtn);

            System.out.println(
                    "Popup closed");

            Thread.sleep(2000);
        }

    } catch (Exception e) {

        System.out.println(
                "Popup handling completed");
    }
}
    public void openUpdateEmailPopup() {

    WebDriverWait wait =
            new WebDriverWait(driver,
                    Duration.ofSeconds(10));

    WebElement profile =
            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            profileIcon));

    ((JavascriptExecutor) driver)
            .executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    profile);

    ((JavascriptExecutor) driver)
            .executeScript(
                    "arguments[0].click();",
                    profile);

    System.out.println("Profile clicked");

    pause(2);

    WebElement updateEmail =
            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            updateEmailOption));

    ((JavascriptExecutor) driver)
            .executeScript(
                    "arguments[0].click();",
                    updateEmail);

    System.out.println("Update Email clicked");

    pause(2);
}
    private void pause(int seconds) {

        try {

            Thread.sleep(seconds * 1000);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }

   public void updateEmail(String email) {

    WebDriverWait wait =
            new WebDriverWait(driver,
                    Duration.ofSeconds(10));

    WebElement emailInput =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            emailField));

    emailInput.click();

    emailInput.sendKeys(Keys.CONTROL + "a");

    emailInput.sendKeys(Keys.BACK_SPACE);

    emailInput.sendKeys(email);

    System.out.println(
            "New Email Entered: " + email);

    pause(2);
}

    public void saveEmail() {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        WebElement saveBtn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                saveEmailButton));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        saveBtn);

        System.out.println("Save Email clicked");
    }

    public boolean isEmailUpdatedSuccessfully() {

    try {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(15));

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        successMessage))
                .isDisplayed();

    } catch (Exception e) {

        return false;
    }
}
    
    public boolean isExistingEmailErrorDisplayed() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(driver,
                            Duration.ofSeconds(15));

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            existingEmailError))
                    .isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }
}
package com.framespace.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

public class CertificateVerificationPage {

    WebDriver driver;

    public CertificateVerificationPage(WebDriver driver) {
        this.driver = driver;
    }

    // Login locators
    By email = By.id("email");
    By password = By.id("password");
    By loginButton = By.xpath("//button[contains(text(),'Login')]");

    // Popup
    By resumePopupClose =
            By.xpath("//button[.//*[contains(@data-testid,'CloseIcon')]]");
    // Verify Certificate
    By advancedDropdown =
            By.cssSelector(".advancedOption");

    By verifyCertificate =
    	    By.xpath("//div[contains(@class,'profileList') and normalize-space()='Verify Certificate']");;

    By certificateName =
            By.xpath("//input[@placeholder='Name on Certificate (Use English / Latin Script)']");

    By verificationCode =
            By.xpath("//input[@placeholder='Verification Code']");

    By verifyButton =
            By.xpath("//button[contains(text(),'Verify')]");

    // Update locator after checking actual success message
    By successMessage =
            By.xpath("//*[contains(text(),'The certificate with the provided verification code and the name exists.')]");

    public void handlePopups() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(driver,
                            Duration.ofSeconds(10));

            WebElement closeBtn =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    resumePopupClose));

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            closeBtn);

            System.out.println(
                    "Resume popup closed");

            pause(2);

        } catch (Exception e) {

            System.out.println(
                    "No popup found");
        }
    }
    
    private void pause(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void openVerifyCertificate() {

    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(30));

    WebElement advanceMenu =
            wait.until(ExpectedConditions.elementToBeClickable(
                    advancedDropdown));

    ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", advanceMenu);

    System.out.println("Advanced menu clicked");

    pause(2);

    // Debug: Print all menu items
    List<WebElement> items = driver.findElements(
        By.xpath("//div[contains(@class,'profileList')]"));

    System.out.println("Menu Items Found: " + items.size());

    for (WebElement item : items) {
        System.out.println("Item: " + item.getText());
    }

    WebElement verifyCert =
            wait.until(ExpectedConditions.elementToBeClickable(
                    verifyCertificate));

    ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", verifyCert);

    System.out.println("Verify Certificate clicked");

    pause(2);
}
    public void enterCertificateName(String name) {

        driver.findElement(certificateName).sendKeys(name);
    }

    public void enterVerificationCode(String code) {

        driver.findElement(verificationCode).sendKeys(code);
    }

    public void clickVerify() {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        WebElement verifyBtn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                verifyButton));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        verifyBtn);

        pause(5);
    }

    public boolean isVerificationSuccessful() {

        try {
            return driver.findElement(successMessage)
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
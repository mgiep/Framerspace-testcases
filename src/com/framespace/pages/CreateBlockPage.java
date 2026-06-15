package com.framespace.pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateBlockPage {

    WebDriver driver;
    WebDriverWait wait;

    public CreateBlockPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void selectBlock(String blockName) {

        WebElement block = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(text(),'" + blockName + "')]"));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", block);
    }

    public void fillRichText(String text) {

        WebElement editor = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'ql-editor')]")));

        editor.sendKeys(text);
    }

    public void saveBlock() {

        WebElement save = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Save Block')]")));

        save.click();
    }
}
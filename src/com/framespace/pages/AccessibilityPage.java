package com.framespace.test;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;

public class AccessibilityTest extends BaseTest {

   @BeforeMethod
public void setUpTest() {

    driver.get("https://fsui.framerspace.com/");

    driver.findElement(
        By.xpath("//*[@id='accessibility-widget-root']/div/button"))
        .click();
}

    @Test   
    public void verifyInvertColorsFeature() throws InterruptedException {

        By invertColorsCard = By.cssSelector(
            "div[aria-label='Select Invert Colors card']"
        );

        By invertColorsLevel = By.xpath(
            "//div[@aria-label='Select Invert Colors card']//span[contains(@class,'aw-option-level')]"
        );

        String beforeLevel =
                driver.findElement(invertColorsLevel).getText();

        System.out.println("Before Click : " + beforeLevel);

        driver.findElement(invertColorsCard).click();

        Thread.sleep(1000);

        String afterLevel =
                driver.findElement(invertColorsLevel).getText();

        System.out.println("After Click : " + afterLevel);

        Assert.assertNotEquals(
                afterLevel,
                beforeLevel,
                "Invert Colors level did not change");
    }
    
    private void verifyLevelCard(String cardName) throws InterruptedException {

        By card = By.cssSelector(
                "div[aria-label='Select " + cardName + " card']");

        By level = By.xpath(
                "//div[@aria-label='Select " + cardName +
                " card']//span[contains(@class,'aw-option-level')]");

        String before =
                driver.findElement(level).getText();

        driver.findElement(card).click();

        Thread.sleep(3000);

        String after =
                driver.findElement(level).getText();

        Assert.assertNotEquals(
                after,
                before,
                cardName + " level did not change");

        System.out.println("✅ " + cardName + " verified.");
    }

    private void verifyToggle(String toggleName)
            throws InterruptedException {

        By toggle = By.cssSelector(
                "button[aria-label='Toggle " + toggleName + "']");

        String before =
                driver.findElement(toggle).getText();

        driver.findElement(toggle).click();

        Thread.sleep(3000);

        String after =
                driver.findElement(toggle).getText();

        Assert.assertNotEquals(
                after,
                before,
                toggleName + " toggle did not change");

        System.out.println("✅ " + toggleName + " verified.");
    }
}
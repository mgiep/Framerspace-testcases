package com.framespace.test;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;

import org.testng.annotations.Listeners;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class AccessibilityTest extends BaseTest {

    @BeforeMethod
    public void setUpTest() {

        driver.get("https://fsui.framerspace.com/");

        // Open accessibility widget if needed
         driver.findElement(By.xpath("//*[@id=\"accessibility-widget-root\"]/div/button")).click();
    }

    
    
    private void verifyLevelCardLevels(String cardName)
        throws InterruptedException {
    	
    	// for test case test fail
    	
//    	 int x = 10 / 0;

    By card = By.cssSelector(
            "div[aria-label='Select " + cardName + " card']");

    By level = By.xpath(
            "//div[@aria-label='Select " + cardName +
            " card']//span[contains(@class,'aw-option-level')]");

    System.out.println("Initial : "
            + driver.findElement(level).getText());

    driver.findElement(card).click();
    Thread.sleep(500);

    System.out.println("After 1st click : "
            + driver.findElement(level).getText());

    driver.findElement(card).click();
    Thread.sleep(500);

    System.out.println("After 2nd click : "
            + driver.findElement(level).getText());

    driver.findElement(card).click();
    Thread.sleep(500);

    System.out.println("After 3rd click : "
            + driver.findElement(level).getText());
}

    private void verifyToggle(String toggleName)
            throws InterruptedException {

        By toggle = By.cssSelector(
                "button[aria-label='Toggle " + toggleName + "']");

        String before = driver.findElement(toggle).getText();

        driver.findElement(toggle).click();

        Thread.sleep(500);

        String after = driver.findElement(toggle).getText();

        Assert.assertNotEquals(after, before);

        System.out.println("✅ " + toggleName + " verified.");
    }
    
    @Test(priority = 3)
    public void verifyInvertColorsFeature() throws InterruptedException {

        By invertColorsCard = By.cssSelector(
                "div[aria-label='Select Invert Colors card']");

        By invertColorsLevel = By.xpath(
                "//div[@aria-label='Select Invert Colors card']//span[contains(@class,'aw-option-level')]");

        String beforeLevel =
                driver.findElement(invertColorsLevel).getText();

        System.out.println("Before Click : " + beforeLevel);

        driver.findElement(invertColorsCard).click();

        Thread.sleep(500);

        String afterLevel =
                driver.findElement(invertColorsLevel).getText();

        System.out.println("After Click : " + afterLevel);

        Assert.assertNotEquals(
                afterLevel,
                beforeLevel,
                "Invert Colors level did not change");

        System.out.println("✅ Invert Colors accessibility feature verified.");
    }

    @Test(priority = 4)
    public void verifyInvertColorsLevels() throws InterruptedException {

        By invertColorsCard = By.cssSelector(
                "div[aria-label='Select Invert Colors card']");

        By invertColorsLevel = By.xpath(
                "//div[@aria-label='Select Invert Colors card']//span[contains(@class,'aw-option-level')]");

        Assert.assertEquals(
                driver.findElement(invertColorsLevel).getText(),
                "Default");

        driver.findElement(invertColorsCard).click();
        Thread.sleep(500);

        Assert.assertEquals(
                driver.findElement(invertColorsLevel).getText(),
                "Low");

        driver.findElement(invertColorsCard).click();
        Thread.sleep(500);

        Assert.assertEquals(
                driver.findElement(invertColorsLevel).getText(),
                "Medium");

        driver.findElement(invertColorsCard).click();
        Thread.sleep(500);

        Assert.assertEquals(
                driver.findElement(invertColorsLevel).getText(),
                "High");

        System.out.println("✅ Invert Colors levels verified successfully.");
    }
    
    @Test(priority = 1)
    public void verifyBiggerText() throws InterruptedException {
        verifyLevelCardLevels("Bigger Text");
    }

    @Test(priority = 2)
    public void verifyContrast() throws InterruptedException {
        verifyLevelCardLevels("Contrast");
    }

    @Test(priority = 5)
    public void verifyGrayscale() throws InterruptedException {
        verifyLevelCardLevels("Grayscale");
    }

    @Test(priority = 6)
    public void verifyHighlightLinks() throws InterruptedException {
        verifyLevelCardLevels("Highlight Links");
    }

    @Test(priority = 7)
    public void verifyTextSpacing() throws InterruptedException {
        verifyLevelCardLevels("Text Spacing");
    }

    @Test(priority = 8)
    public void verifyLineHeight() throws InterruptedException {
        verifyLevelCardLevels("Line Height");
    }

    @Test(priority = 9)
    public void verifyTextAlign() throws InterruptedException {
        verifyLevelCardLevels("Text Align");
    }

    @Test(priority = 10)
    public void verifySaturation() throws InterruptedException {
        verifyLevelCardLevels("Saturation");
    }
    
    @Test(priority = 11)
    public void verifyBigCursor() throws InterruptedException {
        verifyToggle("Big Cursor");
    }

    @Test(priority = 12)
    public void verifyReadingGuide() throws InterruptedException {
        verifyToggle("Reading Guide");
    }

    @Test(priority = 13)
    public void verifyDyslexiaFriendly() throws InterruptedException {
        verifyToggle("Dyslexia Friendly");
    }

    @Test(priority = 14)
    public void verifyTooltips() throws InterruptedException {
        verifyToggle("Tooltips");
    }

    @Test(priority = 15)
    public void verifyHideImages() throws InterruptedException {
        verifyToggle("Hide Images");
    }

    @Test(priority = 16)
    public void verifyTextToSpeech() throws InterruptedException {
        verifyToggle("Text to Speech");
    }

    @Test(priority = 17)
    public void verifyAnimations() throws InterruptedException {
        verifyToggle("Animations");
    }
    
    @Test(priority = 18)
    public void verifyOversizedWidget() throws InterruptedException {

        By toggle =
            By.cssSelector("button[aria-label='Toggle oversized widget']");

        String before =
            driver.findElement(toggle).getAttribute("aria-pressed");

        driver.findElement(toggle).click();

        Thread.sleep(100);

        String after =
            driver.findElement(toggle).getAttribute("aria-pressed");

        Assert.assertNotEquals(after, before);

        System.out.println("✅ Oversized Widget verified.");
    }
    
    @Test(priority = 19)
    public void verifyResetAllSettings() throws InterruptedException {

        driver.findElement(
            By.cssSelector("div[aria-label='Select Invert Colors card']"))
            .click();

        Thread.sleep(100);

        driver.findElement(
            By.cssSelector("button.aw-reset-button"))
            .click();

        Thread.sleep(100);

        String level = driver.findElement(
            By.xpath("//div[@aria-label='Select Invert Colors card']//span[contains(@class,'aw-option-level')]"))
            .getText();

        Assert.assertEquals(level, "Default");

        System.out.println("✅ Reset All Settings verified.");
    }
}
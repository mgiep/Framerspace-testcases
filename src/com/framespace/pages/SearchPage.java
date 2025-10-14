package com.framespace.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Locators
    private By searchIcon = By.cssSelector(".MuiSvgIcon-root.MuiSvgIcon-fontSizeMedium.css-p8pisa");
    private By searchBox = By.id("standard-search");
    private By searchButton = By.cssSelector(
        ".MuiButtonBase-root.MuiButton-root.MuiButton-contained.MuiButton-containedPrimary." +
        "MuiButton-sizeMedium.MuiButton-containedSizeMedium.MuiButton-colorPrimary.css-1xu5yhq"
    );
//    private By biodiversityResult = By.xpath("//*[contains(text(), 'Biodiversity')]");
    private By goBackButton = By.cssSelector(
        ".MuiButtonBase-root.MuiButton-root.MuiButton-outlined.MuiButton-outlinedPrimary." +
        "MuiButton-sizeMedium.MuiButton-outlinedSizeMedium.MuiButton-colorPrimary.css-18aw0yr"
    );

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchIcon)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
    }

    public void enterSearchText(String text) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        input.sendKeys(text);
    }

    public void clickSearchButton() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

//    public boolean waitForBiodiversityResult() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(biodiversityResult)).isDisplayed();
//    }

    public void clearSearchBox() {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        input.sendKeys(Keys.BACK_SPACE);
    }

    public void searchWithSpecialSymbolAndHandleError(String specialSymbol) {
        clickSearch();
        clearSearchBox();
        enterSearchText(specialSymbol);
        clickSearchButton();

        // Just click "Go back" if it's available
        wait.until(ExpectedConditions.elementToBeClickable(goBackButton)).click();
    }
}
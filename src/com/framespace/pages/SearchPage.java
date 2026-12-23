package com.framespace.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Stable locators (avoid generated MUI css-* hashes)
    private By searchIcon = By.cssSelector("svg[data-testid='SearchIcon'], [aria-label*='search' i]");
    private By searchBox = By.id("standard-search");
    private By searchButton = By.xpath("//button[normalize-space()='Search']");
    private By biodiversityResult = By.xpath("//*[contains(text(), 'Biodiversity')]");
    private By goBackButton = By.xpath("//button[normalize-space()='Go Back']");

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

    public boolean waitForBiodiversityResult() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(biodiversityResult)).isDisplayed();
    }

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

        // Short 1.5s check instead of 5s since empty results don't render 'Go Back'
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofMillis(1500));
            shortWait.until(ExpectedConditions.elementToBeClickable(goBackButton)).click();
        } catch (TimeoutException e) {
            System.out.println("Go Back button is not available after special symbol search.");
        }
    }
}
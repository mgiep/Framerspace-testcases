package com.framespace.test;

//import java.time.Duration;

//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;
import com.framespace.pages.SearchPage;


public class SearchTest extends BaseTest {

    @Test
    public void testSearchFunctionality() throws InterruptedException {
        driver.get("https://fsui.framerspace.com/");
        SearchPage searchPage = new SearchPage(driver);
  
        // Step 1: Search for a valid term
        searchPage.clickSearch();
        searchPage.enterSearchText("Biodiversity");
        searchPage.clickSearchButton();
        Thread.sleep(5000);
//        Assert.assertTrue(searchPage.waitForBiodiversityResult(), "Biodiversity result not displayed!");

        // Step 2: Clear and search with special characters
//        searchPage.clearSearchBox();
//        searchPage.enterSearchText("!@#$%^&*()");
//        searchPage.clickSearchButton();

        // Step 3: Go back if error message appears (handled in page class)
        // You said no error assertion is needed, so just rely on method behavior
    }

    @Test
    public void testSearchWithSpecialSymbols() throws InterruptedException {
        driver.get("https://fsui.framerspace.com/");
        SearchPage searchPage = new SearchPage(driver);

        // Perform special symbol search and auto-handle error
        searchPage.searchWithSpecialSymbolAndHandleError("!@#$%^&*()");
        Thread.sleep(5000);
    }
}


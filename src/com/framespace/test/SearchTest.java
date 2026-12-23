package com.framespace.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;
import com.framespace.pages.SearchPage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class SearchTest extends BaseTest {

    private SearchPage searchPage;

    @BeforeClass
    public void initPage() {
        searchPage = new SearchPage(driver);
    }

    @Test(priority = 1)
    public void testSearchFunctionality() throws InterruptedException {
        driver.get("https://fsui.framerspace.com/");

        searchPage.clickSearch();
        searchPage.enterSearchText("Biodiversity");
        searchPage.clickSearchButton();

        Assert.assertTrue(searchPage.waitForBiodiversityResult(), "Biodiversity result not displayed!");
        Thread.sleep(2000); // Keep search results visible briefly before closing
    }

    @Test(priority = 2)
    public void testSearchWithSpecialSymbols() throws InterruptedException {
        driver.get("https://fsui.framerspace.com/");

        searchPage.searchWithSpecialSymbolAndHandleError("!@#$%^&*()");
        Thread.sleep(1500);
    }
}
package com.framespace.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPageFP{

    private WebDriver driver;

    // Locators
    private By loginButton = By.cssSelector(".buttonMain.null.secondary.undefined"); 
    private By forgotPasswordLink = By.cssSelector(".text-center.text-sm.font-medium.text-gray-600");

    // Constructor
    public LoginPageFP(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void clickForgotPasswordLink() {
        driver.findElement(forgotPasswordLink).click();
    }
}

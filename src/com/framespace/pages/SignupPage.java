package com.framespace.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class SignupPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By signupButtonHome = By.cssSelector(".buttonMain.primary"); 

    private By ageField = By.id("age");
    private By passwordField = By.id("password");
    private By confirmPasswordField = By.id("confirm_password");
    private By emailField = By.id("email");
    private By confirmEmailField = By.id("confirm_email");
    private By countryDropdown = By.id("country");
    private By stateDropdown = By.id("state");
    private By genderDropdown = By.id("sex");
    private By schoolField = By.id("school_name");
    private By termsCheckbox = By.id("consent");
    private By submitButton = By.xpath("//button[@type='submit' and contains(text(), 'Submit')]");

    public SignupPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openSignupModal() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement signupButton = driver.findElement(By.cssSelector(".buttonMain.primary"));
        signupButton.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("age")));
    }

    public void enterAge(String age) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ageField)).sendKeys(age);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordField)).sendKeys(confirmPassword);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
    }

    public void enterConfirmEmail(String confirmEmail) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmEmailField)).sendKeys(confirmEmail);
    }

    public void selectCountry(String country) {
        if (country == null || country.trim().isEmpty()) {
            return;
        }
        Select select = new Select(driver.findElement(By.id("country")));
        select.selectByVisibleText(country);
    }

    public void selectState(String state) {
        if (state == null || state.trim().isEmpty()) return;

        WebElement stateElement = driver.findElement(By.id("state"));
        if (!stateElement.isEnabled()) {
            System.out.println("Cannot select state because it is disabled.");
            return;
        }

        Select stateSelect = new Select(stateElement);
        stateSelect.selectByVisibleText(state);
    }

    public void selectGender(String gender) {
        if (gender == null || gender.trim().isEmpty()) return;

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement genderDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sex")));
        Select genderSelect = new Select(genderDropdown);
        genderSelect.selectByVisibleText(gender);
    }

    public void enterInstitutionName(String schoolName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(schoolField)).sendKeys(schoolName);
    }

    public void acceptTerms() {
        wait.until(ExpectedConditions.elementToBeClickable(termsCheckbox)).click();
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public void signUp(String age, String password, String confirmPassword, String email, String confirmEmail,
                       String country, String state, String gender, String institution) {
        enterAge(age);
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
        enterEmail(email);
        enterConfirmEmail(confirmEmail);
        selectCountry(country);
        selectState(state);
        selectGender(gender);
        enterInstitutionName(institution);
        acceptTerms();
        clickSubmit();
    }
}

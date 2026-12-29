package com.framespace.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UpdateProfilePage {

	WebDriver driver;
	WebDriverWait wait;

	public UpdateProfilePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Profile button/avatar & dropdown menu
	By profileIcon = By.cssSelector("[aria-label*='profile' i]");
	By profileMenu = By.cssSelector("ul[role='menu']");
	By accountOption = By
			.xpath("//ul[@role='menu']//li[contains(@class,'profileList') and normalize-space()='Account']");

	// Form Fields
	By fullName = By.xpath("//input[@placeholder='Full Name']");
	By jobTitle = By.xpath("//input[@placeholder='Class / Branch / Job Title']");
	By organisation = By.xpath("//input[@placeholder='School / University / Organisation']");
	By aboutYourself = By.xpath("//textarea");
	By profilePicture = By.xpath("//input[@type='file']");
	By saveImageButton = By.xpath("//button[normalize-space()='Save']");
	By city = By.xpath("//input[@placeholder='City']");
	By phoneNumber = By.xpath("//input[@placeholder='Phone Number']");
	By newPassword = By.xpath("//input[@placeholder='New Password']");
	By confirmPassword = By.xpath("//input[@placeholder='Confirm Password']");

	// Update Button & Success Toast
	By updateProfileButton = By.cssSelector("button.update_profile_button");
	By successMessage = By.xpath("//*[contains(text(),'successfully')]");

	public void openAccountPage() {
		WebElement profile = wait.until(ExpectedConditions.visibilityOfElementLocated(profileIcon));
		new Actions(driver).moveToElement(profile).click().perform();
		System.out.println("Profile icon clicked");

		wait.until(ExpectedConditions.visibilityOfElementLocated(profileMenu));

		WebElement account = wait.until(ExpectedConditions.elementToBeClickable(accountOption));
		account.click();
		System.out.println("Account clicked from dropdown");

		// Wait until the Account form finishes mounting before interacting with inputs
		wait.until(ExpectedConditions.visibilityOfElementLocated(fullName));
	}

	public void uploadProfilePicture(String filePath) {
		for (int attempt = 0; attempt < 2; attempt++) {
			try {
				WebElement uploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(profilePicture));
				((JavascriptExecutor) driver).executeScript("arguments[0].removeAttribute('hidden');", uploadInput);
				uploadInput.sendKeys(filePath);
				break;
			} catch (StaleElementReferenceException e) {
				if (attempt == 1) {
					throw e;
				}
			}
		}
		System.out.println("Image selected");

		WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(saveImageButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveButton);

		// Wait dynamically for crop dialog to close instead of sleeping 3s
		wait.until(ExpectedConditions.invisibilityOfElementLocated(saveImageButton));
		System.out.println("Image saved");
	}

	private void clearAndType(By locator, String value) {
		if (value == null || value.isEmpty()) {
			return;
		}
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		element.click();
		element.sendKeys(Keys.CONTROL + "a");
		element.sendKeys(Keys.BACK_SPACE);
		element.sendKeys(value);
	}

	public void selectDropdownOption(String fieldName, String value) {
		By dropdown = By.xpath("//label[normalize-space()='" + fieldName + "']/following::div[@role='combobox'][1]");
		WebElement dropdownElement = wait.until(ExpectedConditions.elementToBeClickable(dropdown));
		dropdownElement.click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='listbox']")));

		By option = By.xpath("//ul[@role='listbox']//li[normalize-space()='" + value + "']");
		WebElement optionElement = wait.until(ExpectedConditions.presenceOfElementLocated(option));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", optionElement);
		optionElement.click();

		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//ul[@role='listbox']")));
	}

	public void selectAutocompleteOption(String fieldId, String value) {
		WebElement input = wait.until(ExpectedConditions.elementToBeClickable(By.id(fieldId)));
		input.click();
		input.sendKeys(Keys.CONTROL + "a");
		input.sendKeys(Keys.BACK_SPACE);
		input.sendKeys(value);

		pauseMs(400);
		input.sendKeys(Keys.ARROW_DOWN);
		input.sendKeys(Keys.ENTER);
		pauseMs(300);
	}

	public void updateProfile(String name, String title, String org, String about, String cityName, String countryName,
			String stateName, String gender, String nativeLanguage, String preferredLanguage, String phone,
			String password, String confirmPwd) {

		clearAndType(fullName, name);
		clearAndType(jobTitle, title);
		clearAndType(organisation, org);
		clearAndType(aboutYourself, about);
		clearAndType(city, cityName);

		selectDropdownOption("Country", countryName);
		selectDropdownOption("State", stateName);
		selectDropdownOption("Gender", gender);

		selectAutocompleteOption("native_language", nativeLanguage);
		selectAutocompleteOption("preferred_language", preferredLanguage);

		clearAndType(phoneNumber, phone);
		clearAndType(newPassword, password);
		clearAndType(confirmPassword, confirmPwd);
	}

	public void clickUpdateProfile() {
		WebElement updateBtn = wait.until(ExpectedConditions.elementToBeClickable(updateProfileButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", updateBtn);
		System.out.println("Update Profile clicked");
	}

	public boolean isProfileUpdatedSuccessfully() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	private void pauseMs(long millis) {
		try {
			Thread.sleep(millis);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
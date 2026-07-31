package com.framespace.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UpdateProfilePage {

	WebDriver driver;
	WebDriverWait wait;

	public UpdateProfilePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Popups
	By popupCloseButton = By.xpath("//button[.//*[contains(@data-testid,'CloseIcon')]]");

	// Profile
	By profileIcon = By.cssSelector("div[aria-label='Profile']");

	// Account Option
	By accountOption = By.xpath("//div[contains(@class,'profileList') and normalize-space()='Account']");

	// Fields (Update these locators if needed)
	By fullName = By.xpath("//input[@placeholder='Full Name']");

	By jobTitle = By.xpath("//input[@placeholder='Class / Branch / Job Title']");

	By organisation = By.xpath("//input[@placeholder='School / University / Organisation']");

	By aboutYourself = By.xpath("//textarea");

	By profilePicture = By.xpath("//input[@type='file']");

	By saveImageButton = By.xpath("//button[normalize-space()='Save']");

	By city = By.xpath("//input[@placeholder='City']");

	By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[@role='combobox'][1]");

	By stateDropdown = By.xpath("//label[normalize-space()='State']/following::div[@role='combobox'][1]");

	By genderDropdown = By.xpath("//label[normalize-space()='Gender']/following::div[@role='combobox'][1]");

	By phoneNumber = By.xpath("//input[@placeholder='Phone Number']");

	By nativeLanguageDropdown = By
			.xpath("//label[normalize-space()='Native Language']/following::div[@role='combobox'][1]");

	By preferredLanguageDropdown = By
			.xpath("//label[normalize-space()='Preferred Language']/following::div[@role='combobox'][1]");

	By newPassword = By.xpath("//input[@placeholder='New Password']");

	By confirmPassword = By.xpath("//input[@placeholder='Confirm Password']");

	// Update Button
	By updateProfileButton = By.cssSelector("button.update_profile_button");

	// Success Message
	By successMessage = By.xpath("//*[contains(text(),'successfully')]");

	public void handlePopups() {

		try {

			while (true) {

				List<WebElement> closeButtons = driver.findElements(popupCloseButton);

				if (closeButtons.isEmpty()) {

					System.out.println("No more popups found");
					break;
				}

				WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(closeButtons.get(0)));

				((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtn);

				System.out.println("Popup closed");

				Thread.sleep(1000);
			}

		} catch (Exception e) {

			System.out.println("Popup handling completed");
		}
	}

	public void uploadProfilePicture(String filePath) {

		WebElement uploadInput = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));

		((JavascriptExecutor) driver).executeScript("arguments[0].removeAttribute('hidden');", uploadInput);

		uploadInput.sendKeys(filePath);

		System.out.println("Image selected");

		// Wait for crop popup Save button
		WebElement saveButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Save']")));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveButton);

		System.out.println("Image saved");

		pause(3);
	}

	public void openAccountPage() {

		WebElement profile = wait.until(ExpectedConditions.elementToBeClickable(profileIcon));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", profile);

		System.out.println("Profile clicked");

		pause(2);

		WebElement account = wait.until(ExpectedConditions.elementToBeClickable(accountOption));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", account);

		System.out.println("Account clicked");

		pause(3);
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

    By dropdown = By.xpath(
        "//label[normalize-space()='" + fieldName + "']/following::div[@role='combobox'][1]");

    WebElement dropdownElement =
            wait.until(ExpectedConditions.elementToBeClickable(dropdown));

    dropdownElement.click();

    wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//ul[@role='listbox']")));

    By option = By.xpath(
            "//ul[@role='listbox']//li[normalize-space()='" + value + "']");

    WebElement optionElement =
            wait.until(ExpectedConditions.presenceOfElementLocated(option));

    ((JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView({block:'center'});", optionElement);

    optionElement.click();

    wait.until(ExpectedConditions.invisibilityOfElementLocated(
            By.xpath("//ul[@role='listbox']")));
}

	public void selectAutocompleteOption(String fieldId, String value) {

		WebElement input = wait.until(ExpectedConditions.elementToBeClickable(By.id(fieldId)));

		input.click();

		input.sendKeys(Keys.CONTROL + "a");

		input.sendKeys(Keys.BACK_SPACE);

		input.sendKeys(value);

		pause(1);

		input.sendKeys(Keys.ARROW_DOWN);

		input.sendKeys(Keys.ENTER);

		pause(1);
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
//		pause(1);

		selectDropdownOption("State", stateName);
//		pause(1);

		selectDropdownOption("Gender", gender);
//		pause(1);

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

	private void pause(int seconds) {

		try {

			Thread.sleep(seconds * 1000);

		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}
}
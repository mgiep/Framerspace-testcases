package com.framespace.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCoursePage {
	private final WebDriver driver;
	private final WebDriverWait defaultWait;

	public CreateCoursePage(WebDriver driver) {
		this.driver = driver;
		this.defaultWait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	// ==========================
	// LOCATORS
	// ==========================

	// Login elements
	private final By loginButton = By.cssSelector(".buttonMain.null.secondary.undefined");
	private final By emailField = By.id("email");
	private final By passwordField = By.id("password");
	private final By submitLogin = By.cssSelector("button[type='submit']");

	// Popups & Dialogs
	private final By popupResumeHeader = By.xpath("//h2[contains(.,'Do you want to resume your course?')]");
	private final By popupClose = By.xpath("//button[.//*[contains(@data-testid,'CloseIcon')]]");
	private final By courseModalDialog = By.xpath("//div[@role='dialog'][.//*[contains(text(),'Create new course')]]");

	// Navigation & Menus
	private final By advancedDropdown = By.cssSelector(".advancedOption");
	private final By createNewCourseOption = By.xpath("//*[contains(text(),'Create New Course')]");
	private final By managedCoursesOption = By.xpath("//*[contains(text(),'Managed Courses')]");
	private final By editCourseButton = By.xpath("//button[@aria-label='Edit course profile']");

	// Course Creation Form Fields
	private final By courseNameField = By.name("title");
	private final By courseDescription = By.xpath("//div[contains(@class,'ql-editor')]");
	private final By audienceDropdown = By.id("select-audience");
	private final By languageField = By.id("combo-box-demo");
	private final By durationField = By.id("course-duration-hour");

	// Feature Toggles (Checkboxes inside MUI Switches)
	private final By discussionToggle = By.xpath("//input[@aria-label='Show Discussion Forum']");
	private final By dashboardToggle = By.xpath("//input[@aria-label='Enable Learner Dashboard']");
	// Course Cover Image Input (targets the hidden <input type="file"> directly)
	private final By courseCoverImageInput = By.cssSelector(".course-cover-card input[type='file'].file-upload");

	// Save button
	private final By saveButton = By.cssSelector("button.save_cohort_button");

	// ==========================
	// ACTIONS
	// ==========================

	public void login(String email, String password) {
		defaultWait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

		WebElement emailInput = defaultWait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
		WebElement passwordInput = driver.findElement(passwordField);

		emailInput.clear();
		emailInput.sendKeys(email);

		passwordInput.clear();
		passwordInput.sendKeys(password);
		passwordInput.sendKeys(Keys.TAB);

		WebElement loginBtn = defaultWait.until(ExpectedConditions.elementToBeClickable(submitLogin));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginBtn);
	}

	public void handlePopups() {
		try {
			WebDriverWait quickWait = new WebDriverWait(driver, Duration.ofSeconds(3));
			quickWait.until(ExpectedConditions.visibilityOfElementLocated(popupResumeHeader));
			WebElement closeBtn = quickWait.until(ExpectedConditions.elementToBeClickable(popupClose));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtn);
			System.out.println("Resume popup closed");
		} catch (Exception e) {
			System.out.println("Resume popup not found");
		}
	}

	public void openCourseCreation() {
		WebElement advanceMenu = defaultWait.until(ExpectedConditions.elementToBeClickable(advancedDropdown));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", advanceMenu);
		System.out.println("Advanced menu clicked");

		WebElement createCourse = defaultWait.until(ExpectedConditions.elementToBeClickable(createNewCourseOption));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", createCourse);
		System.out.println("Create Course clicked");

		// Wait until course creation form is visible
		defaultWait.until(ExpectedConditions.visibilityOfElementLocated(courseNameField));
	}

	// Keep existing signature working without cover image if needed
	public void fillCourseDetails(String courseName, String description, String audience, String language,
			String duration, boolean enableDiscussion, boolean enableDashboard) {
		fillCourseDetails(courseName, description, audience, language, duration, enableDiscussion, enableDashboard,
				null);
	}

	// Overloaded method that accepts coverImagePath from your test data
	public void fillCourseDetails(String courseName, String description, String audience, String language,
			String duration, boolean enableDiscussion, boolean enableDashboard, String coverImagePath) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// 1. Course Name (Atomic setter + dispatch events)
		WebElement courseField = defaultWait.until(ExpectedConditions.elementToBeClickable(courseNameField));
		courseField.click();
		js.executeScript(
				"var setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;"
						+ "setter.call(arguments[0], arguments[1]);"
						+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
						+ "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
				courseField, courseName);

		// 2. Course Description (Quill rich-text editor)
		WebElement descriptionField = defaultWait.until(ExpectedConditions.elementToBeClickable(courseDescription));
		descriptionField.click();
		descriptionField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		descriptionField.sendKeys(description);

		// 3. Upload Cover Image (Required field *)
		uploadCourseCoverImage(coverImagePath);

		// 4. Audience Dropdown (MUI Select Multiple)
		WebElement audienceElem = defaultWait.until(ExpectedConditions.presenceOfElementLocated(audienceDropdown));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", audienceElem);
		defaultWait.until(ExpectedConditions.elementToBeClickable(audienceElem)).click();

		WebElement audienceOption = defaultWait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'" + audience + "')]")));
		audienceOption.click();
		driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);

		// 5. Language Field (MUI Autocomplete)
		WebElement langInput = defaultWait
				.until(ExpectedConditions.visibilityOfElementLocated(By.id("combo-box-demo")));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", langInput);

		try {
			WebElement openIndicator = driver.findElement(By.xpath(
					"//*[@id='combo-box-demo']/following-sibling::div//button[contains(@class,'MuiAutocomplete-popupIndicator')]"));
			js.executeScript("arguments[0].click();", openIndicator);
		} catch (Exception ignored) {
			langInput.sendKeys(Keys.ARROW_DOWN);
		}

		js.executeScript("var setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;"
				+ "setter.call(arguments[0], arguments[1]);"
				+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
				+ "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", langInput, language);

		try {
			WebElement langOption = defaultWait.until(ExpectedConditions.elementToBeClickable(By.xpath(
					"//ul[@role='listbox' or contains(@class,'MuiAutocomplete-listbox')]//li[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
							+ language.toLowerCase().trim() + "')]")));
			js.executeScript("arguments[0].click();", langOption);
		} catch (Exception e) {
			langInput.sendKeys(Keys.ENTER);
			driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);
		}

		// 6. Course Duration
		WebElement durationInput = defaultWait.until(ExpectedConditions.visibilityOfElementLocated(durationField));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", durationInput);
		durationInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		durationInput.sendKeys(duration);

		// 7. Feature Toggles
		if (enableDiscussion) {
			WebElement toggle = driver.findElement(discussionToggle);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", toggle);
			if (!toggle.isSelected()) {
				js.executeScript("arguments[0].click();", toggle);
			}
		}
		if (enableDashboard) {
			WebElement toggle = driver.findElement(dashboardToggle);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", toggle);
			if (!toggle.isSelected()) {
				js.executeScript("arguments[0].click();", toggle);
			}
		}
	}

	public void updateCourseDetails(String courseName, String description, String duration) {
		// Course Name
		WebElement courseField = defaultWait.until(ExpectedConditions.elementToBeClickable(courseNameField));
		courseField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		courseField.sendKeys(courseName);

		// Description
		WebElement descriptionField = defaultWait.until(ExpectedConditions.elementToBeClickable(courseDescription));
		descriptionField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		descriptionField.sendKeys(description);

		// Duration
		WebElement durationInput = defaultWait.until(ExpectedConditions.visibilityOfElementLocated(durationField));
		durationInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		durationInput.sendKeys(duration);
	}

	public void uploadCourseCoverImage(String imagePath) {
		if (imagePath == null || imagePath.trim().isEmpty()) {
			return;
		}

		java.io.File imageFile = new java.io.File(imagePath);
		String absolutePath = imageFile.getAbsolutePath();

		if (!imageFile.exists()) {
			throw new RuntimeException("Course cover image not found at: " + absolutePath);
		}

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// 1. Locate the file input inside .course-cover-card (works for both initial
		// upload & Change Image input)
		By coverInputLocator = By
				.xpath("(//div[@role='dialog']//div[contains(@class,'course-cover-card')]//input[@type='file']"
						+ " | //div[contains(@class,'course-cover-card')]//input[@type='file'])[last()]");

		WebElement fileInput = defaultWait.until(ExpectedConditions.presenceOfElementLocated(coverInputLocator));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", fileInput);

		// Make hidden input interactable so Chromium registers sendKeys in both Create
		// and Edit modes
		js.executeScript("arguments[0].removeAttribute('hidden');" + "arguments[0].style.display='block';"
				+ "arguments[0].style.visibility='visible';" + "arguments[0].style.opacity='1';"
				+ "arguments[0].style.width='100px';" + "arguments[0].style.height='30px';", fileInput);

		// 2. Attach the image file
		fileInput.sendKeys(absolutePath);
		System.out.println("Course cover image selected: " + absolutePath);

		// 3. If the inner image Save popup appears (Create mode), click Save; if in
		// Edit/Change Image mode where no inner Save shows, skip cleanly
		By imageSaveButton = By.xpath(
				"(//button[@type='button' and normalize-space()='Save' and not(contains(@class,'save_cohort_button'))])[last()]");

		try {
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
			WebElement imgSaveBtn = shortWait.until(ExpectedConditions.elementToBeClickable(imageSaveButton));
			js.executeScript("arguments[0].click();", imgSaveBtn);
			System.out.println("Image upload Save button clicked.");

			shortWait.until(ExpectedConditions.invisibilityOf(imgSaveBtn));
		} catch (Exception e) {
			System.out.println(
					"No separate image Save popup appeared (Change Image / direct mode); proceeding to main Save.");
		}
	}

	public void saveCourse() {
		WebElement save = defaultWait.until(ExpectedConditions.elementToBeClickable(saveButton));
		((JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", save);

		// Wait for modal and backdrop to disappear so subsequent clicks are not
		// intercepted
		try {
			defaultWait.until(ExpectedConditions.invisibilityOfElementLocated(courseModalDialog));
		} catch (Exception ignored) {
			// Modal may unmount instantly
		}
	}

	public void openManagedCourses() {
		WebElement advanceMenu = defaultWait.until(ExpectedConditions.elementToBeClickable(advancedDropdown));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", advanceMenu);

		WebElement managed = defaultWait.until(ExpectedConditions.elementToBeClickable(managedCoursesOption));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", managed);
	}

	public void editCourse() {
		WebElement edit = defaultWait.until(ExpectedConditions.elementToBeClickable(editCourseButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", edit);

		// Wait until edit form inputs are ready
		defaultWait.until(ExpectedConditions.visibilityOfElementLocated(courseNameField));
	}
}
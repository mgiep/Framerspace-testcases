package com.framespace.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class AccessibilityTest extends BaseTest {

	private WebDriverWait wait;

	@BeforeMethod
	public void setUpTest() {

		driver.get("https://fsui.framerspace.com/");
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		By widgetBtnLocator = By.cssSelector("button.widget-toggle[aria-label='Open Accessibility Menu'], "
				+ "button[aria-label*='Accessibility' i], " + "button.widget-toggle");

		WebElement widgetToggle = wait.until(ExpectedConditions.visibilityOfElementLocated(widgetBtnLocator));
		((JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", widgetToggle);

		String expanded = widgetToggle.getAttribute("aria-expanded");
		if (!"true".equalsIgnoreCase(expanded)) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(widgetToggle)).click();
			} catch (Exception e) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", widgetToggle);
			}
		}

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.widget-panel")));
	}

	private By levelCardLocator(String cardName) {
		return By.xpath(
				"//div[contains(@class,'aw-options-grid')]//button[starts-with(@aria-label, '" + cardName + ",')]");
	}

	private By levelTextLocator(String cardName) {
		return By.xpath("//div[contains(@class,'aw-options-grid')]//button[starts-with(@aria-label, '" + cardName
				+ ",')]//span[contains(@class,'aw-option-level')]");
	}

	private void safeClick(By locator) {
		WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		((JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", el);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(el)).click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
		}
	}

	private void verifyLevelCardLevels(String cardName) {
		By card = levelCardLocator(cardName);
		By level = levelTextLocator(cardName);

		WebElement cardEl = wait.until(ExpectedConditions.visibilityOfElementLocated(card));
		String initialAria = cardEl.getAttribute("aria-label");
		String initialTitle = cardEl.getAttribute("data-aw-title");
		String initialText = driver.findElement(level).getText().trim();
		System.out.println(cardName + " Initial : " + initialText + " (" + initialAria + ") | " + initialTitle);

		for (int i = 1; i <= 3; i++) {
			String prevAria = driver.findElement(card).getAttribute("aria-label");
			String prevTitle = driver.findElement(card).getAttribute("data-aw-title");
			safeClick(card);
			wait.until(d -> {
				WebElement current = d.findElement(card);
				String curAria = current.getAttribute("aria-label");
				String curTitle = current.getAttribute("data-aw-title");
				return !prevAria.equals(curAria) || (prevTitle != null && !prevTitle.equals(curTitle));
			});
			WebElement updated = driver.findElement(card);
			String currentAria = updated.getAttribute("aria-label");
			String currentTitle = updated.getAttribute("data-aw-title");
			String currentText = driver.findElement(level).getText().trim();
			System.out.println(cardName + " After click " + i + " : " + currentText + " (" + currentAria + ") | " + currentTitle);
		}
	}

	private void verifyToggle(String toggleName) {
		By toggle = By.cssSelector("button[role='switch'][aria-label='" + toggleName + "']");

		WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(toggle));
		String beforeChecked = el.getAttribute("aria-checked");

		safeClick(toggle);

		wait.until(d -> !beforeChecked.equals(d.findElement(toggle).getAttribute("aria-checked")));
		String afterChecked = driver.findElement(toggle).getAttribute("aria-checked");

		Assert.assertNotEquals(afterChecked, beforeChecked, toggleName + " toggle did not change");
		System.out.println("✅ " + toggleName + " verified (" + beforeChecked + " -> " + afterChecked + ").");
	}

	@Test(priority = 1)
	public void verifyBiggerText() {
		verifyLevelCardLevels("Bigger Text");
	}

	@Test(priority = 2)
	public void verifyContrast() {
		verifyLevelCardLevels("Contrast");
	}

	@Test(priority = 3)
	public void verifyInvertColorsFeature() {
		By invertColorsCard = levelCardLocator("Invert Colors");
		By invertColorsLevel = levelTextLocator("Invert Colors");

		String beforeLevel = wait.until(ExpectedConditions.visibilityOfElementLocated(invertColorsLevel)).getText()
				.trim();
		System.out.println("Before Click : " + beforeLevel);

		safeClick(invertColorsCard);

		wait.until(d -> !d.findElement(invertColorsLevel).getText().trim().equals(beforeLevel));
		String afterLevel = driver.findElement(invertColorsLevel).getText().trim();
		System.out.println("After Click : " + afterLevel);

		Assert.assertNotEquals(afterLevel, beforeLevel, "Invert Colors level did not change");
		System.out.println("✅ Invert Colors accessibility feature verified.");
	}

	@Test(priority = 4)
	public void verifyInvertColorsLevels() {
		By invertColorsCard = levelCardLocator("Invert Colors");
		By invertColorsLevel = levelTextLocator("Invert Colors");

		Assert.assertEquals(
				wait.until(ExpectedConditions.visibilityOfElementLocated(invertColorsLevel)).getText().trim(),
				"Default");

		safeClick(invertColorsCard);
		wait.until(ExpectedConditions.textToBe(invertColorsLevel, "Low"));

		safeClick(invertColorsCard);
		wait.until(ExpectedConditions.textToBe(invertColorsLevel, "Medium"));

		safeClick(invertColorsCard);
		wait.until(ExpectedConditions.textToBe(invertColorsLevel, "High"));

		System.out.println("✅ Invert Colors levels verified successfully.");
	}

	@Test(priority = 5)
	public void verifyGrayscale() {
		verifyLevelCardLevels("Grayscale");
	}

	@Test(priority = 6)
	public void verifyHighlightLinks() {
		verifyLevelCardLevels("Highlight Links");
	}

	@Test(priority = 7)
	public void verifyTextSpacing() {
		verifyLevelCardLevels("Text Spacing");
	}

	@Test(priority = 8)
	public void verifyLineHeight() {
		verifyLevelCardLevels("Line Height");
	}

	@Test(priority = 9)
	public void verifyTextAlign() {
		verifyLevelCardLevels("Text Align");
	}

	@Test(priority = 10)
	public void verifySaturation() {
		verifyLevelCardLevels("Saturation");
	}

	@Test(priority = 11)
	public void verifyBigCursor() {
		verifyToggle("Big Cursor");
	}

	@Test(priority = 12)
	public void verifyReadingGuide() {
		verifyToggle("Reading Guide");
	}

	@Test(priority = 13)
	public void verifyDyslexiaFriendly() {
		verifyToggle("Dyslexia Friendly");
	}

	@Test(priority = 14)
	public void verifyTooltips() {
		verifyToggle("Tooltips");
	}

	@Test(priority = 15)
	public void verifyHideImages() {
		verifyToggle("Hide Images");
	}

	@Test(priority = 16)
	public void verifyTextToSpeech() {
		verifyToggle("Text to Speech");
	}

	@Test(priority = 17)
	public void verifyAnimations() {
		verifyToggle("Animations");
	}

	@Test(priority = 18)
	public void verifyOversizedWidget() {
		By toggle = By.cssSelector("button[role='switch'][aria-label='Oversized Widget']");

		String before = wait.until(ExpectedConditions.visibilityOfElementLocated(toggle)).getAttribute("aria-checked");
		safeClick(toggle);

		wait.until(d -> !before.equals(d.findElement(toggle).getAttribute("aria-checked")));
		String after = driver.findElement(toggle).getAttribute("aria-checked");

		Assert.assertNotEquals(after, before, "Oversized Widget toggle did not change");
		System.out.println("✅ Oversized Widget verified (" + before + " -> " + after + ").");
	}

	@Test(priority = 19)
	public void verifyResetAllSettings() {
		By invertColorsCard = levelCardLocator("Invert Colors");
		By invertColorsLevel = levelTextLocator("Invert Colors");

		safeClick(invertColorsCard);
		wait.until(d -> !d.findElement(invertColorsLevel).getText().trim().equals("Default"));

		safeClick(By.cssSelector("button.aw-reset-button"));
		wait.until(ExpectedConditions.textToBe(invertColorsLevel, "Default"));

		String level = driver.findElement(invertColorsLevel).getText().trim();
		Assert.assertEquals(level, "Default");

		System.out.println("✅ Reset All Settings verified.");
	}
}
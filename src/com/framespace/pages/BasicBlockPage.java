package com.framespace.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasicBlockPage {

	WebDriver driver;

	public BasicBlockPage(WebDriver driver) {
		this.driver = driver;
	}

	private By moduleContainer = By.xpath("//div[@role='button'][.//span[normalize-space()='Module Container']]");

	private By coverImageUpload = By.cssSelector("input[type='file']");

	private By titleField = By.xpath("//input[@placeholder='Title']");

	private By descriptionField = By.xpath("//textarea[@placeholder='Description']");

	private By saveButton = By.xpath("//button[normalize-space()='Save']");

	private By saveBlockButton = By.xpath("//button[normalize-space()='Save Block']");

	private By richTextBlock = By.xpath("//div[@role='button'][.//span[normalize-space()='Rich Text']]");

	private By richTextEditor = By.cssSelector("div.ql-editor");

	private By listBlock = By.xpath("//div[@role='button'][.//span[normalize-space()='List']]");

	private By itemTextField = By.xpath("//input[@placeholder='Item Text']");

	private By addItemButton = By.xpath("//button[normalize-space()='Add Item']");

	private By isRightCheckbox = By.xpath("(//input[@type='checkbox'])[2]");

	private By toggleListBlock = By.xpath("//div[@role='button'][.//span[normalize-space()='Toggle List']]");

	private By questionEditor = By.xpath("(//div[contains(@class,'ql-editor')])[1]");

	private By answerEditor = By.xpath("(//div[contains(@class,'ql-editor')])[2]");

	private By dividerBlock = By.xpath("//div[@role='button'][.//span[normalize-space()='Divider']]");

	private By dividerText = By.xpath("//input[@placeholder='Text']");

	private By waitTime = By.xpath("//input[@placeholder='Wait time in seconds']");

	private By gridBlock = By.xpath("//div[@role='button'][.//span[normalize-space()='Grid']]");

	private By buttonBlock = By.xpath("//div[@role='button'][.//span[normalize-space()='Button']]");

	private By buttonTextField = By.xpath("//input[@placeholder='Button Text']");

	private By buttonNumberField = By.xpath("//input[@placeholder='Button Number']");

	private By urlField = By.xpath("//input[@placeholder='URL']");

	private By sectionBreakBlock = By.xpath("//div[@role='button'][.//span[normalize-space()='Section Break']]");

	private By blockCarouselBlock = By.xpath("//div[@role='button'][.//span[normalize-space()='Block Carousel']]");

	// Matches 'Automation Module' regardless of tag (div, span, h3, etc.) or extra classes
	private By createdModuleContainer = By.xpath("//*[normalize-space()='Automation Module']");

	private void pause(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	private void checkIsRight() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(isRightCheckbox));

		if (!checkbox.isSelected()) {

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

			pause(1);

			System.out.println("'Is Right' checked");
		}
	}

	public void saveBlock() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement saveBlockBtn = wait.until(ExpectedConditions.elementToBeClickable(saveBlockButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBlockBtn);

		pause(1);

		System.out.println("Block saved");
	}

	public void selectModuleContainer() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement module = wait.until(ExpectedConditions.elementToBeClickable(moduleContainer));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", module);

		pause(1);

		System.out.println("Module Container selected");
	}

	public void createModuleContainer(String imagePath, String title, String description) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Upload Image
		WebElement upload = wait.until(ExpectedConditions.presenceOfElementLocated(coverImageUpload));

		upload.sendKeys(imagePath);

		pause(1);

		// Click Save after image upload
		WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(saveButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBtn);

		pause(3);

		// Title
		WebElement titleInput = wait.until(ExpectedConditions.visibilityOfElementLocated(titleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		pause(1);

		// Description
		WebElement descInput = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionField));

		descInput.clear();
		descInput.sendKeys(description);

		pause(1);

		saveBlock();

		System.out.println("Module Container data entered and saved");
	}

	public void selectRichText() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement richText = wait.until(ExpectedConditions.elementToBeClickable(richTextBlock));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", richText);

		pause(1);

		System.out.println("Rich Text selected");
	}

	public void createRichText(String content) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement editor = wait.until(ExpectedConditions.visibilityOfElementLocated(richTextEditor));

		editor.click();
		editor.sendKeys(content);

		pause(1);

		saveBlock();

		System.out.println("Rich Text data entered and saved");
	}

	public void selectList() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement list = wait.until(ExpectedConditions.elementToBeClickable(listBlock));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", list);

		pause(1);

		System.out.println("List block selected");
	}

	private void addListItem(String itemText) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement itemInput = wait.until(ExpectedConditions.visibilityOfElementLocated(itemTextField));

		itemInput.clear();
		itemInput.sendKeys(itemText);

		checkIsRight();

		WebElement addItem = wait.until(ExpectedConditions.elementToBeClickable(addItemButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addItem);

		pause(1);

		System.out.println("Added Item: " + itemText);
	}

	public void createList(String title, String description, String... items) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement titleInput = wait.until(ExpectedConditions.visibilityOfElementLocated(titleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		WebElement descInput = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionField));

		descInput.clear();
		descInput.sendKeys(description);

		for (String item : items) {
			addListItem(item);
		}

		saveBlock();

		System.out.println("List block created successfully");
	}

	public void selectToggleList() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement toggleList = wait.until(ExpectedConditions.elementToBeClickable(toggleListBlock));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggleList);

		pause(1);

		System.out.println("Toggle List selected");
	}

	private void addToggleItem(String question, String answer) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement questionBox = wait.until(ExpectedConditions.visibilityOfElementLocated(questionEditor));

		questionBox.click();
		questionBox.sendKeys(question);

		WebElement answerBox = wait.until(ExpectedConditions.visibilityOfElementLocated(answerEditor));

		answerBox.click();
		answerBox.sendKeys(answer);

		WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addItemButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

		pause(1);

		System.out.println("Added Toggle Item : " + question);
	}

	public void createToggleList(String q1, String a1, String q2, String a2, String q3, String a3) {

		addToggleItem(q1, a1);
		addToggleItem(q2, a2);
		addToggleItem(q3, a3);

		saveBlock();

		System.out.println("Toggle List created successfully");
	}

	public void selectDivider() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement divider = wait.until(ExpectedConditions.elementToBeClickable(dividerBlock));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", divider);

		pause(1);

		System.out.println("Divider block selected");
	}

	public void createDivider(String text, String seconds, String animation) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement textBox = wait.until(ExpectedConditions.visibilityOfElementLocated(dividerText));

		textBox.clear();
		textBox.sendKeys(text);

		WebElement waitBox = wait.until(ExpectedConditions.visibilityOfElementLocated(waitTime));

		waitBox.clear();
		waitBox.sendKeys(seconds);

		// Select animation
		By animationChip = By.xpath("//span[normalize-space()='" + animation + "']");

		WebElement chip = wait.until(ExpectedConditions.elementToBeClickable(animationChip));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", chip);

		pause(1);

		saveBlock();

		System.out.println("Divider created successfully");
	}

	public void createDividerWithMusic(String text, String seconds, String music) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.findElement(dividerText).sendKeys(text);
		driver.findElement(waitTime).sendKeys(seconds);

		By musicChip = By.xpath("//span[normalize-space()='" + music + "']");

		WebElement chip = wait.until(ExpectedConditions.elementToBeClickable(musicChip));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", chip);

		saveBlock();
	}

	public void selectGrid() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement grid = wait.until(ExpectedConditions.elementToBeClickable(gridBlock));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", grid);

		pause(1);

		System.out.println("Grid block selected");
	}

	private void addGridItem(String itemText) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement itemInput = wait.until(ExpectedConditions.visibilityOfElementLocated(itemTextField));

		itemInput.clear();
		itemInput.sendKeys(itemText);

		WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addItemButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

		pause(1);

		System.out.println("Added Grid Item : " + itemText);
	}

	public void createGrid(String title, String description, String... items) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement titleInput = wait.until(ExpectedConditions.visibilityOfElementLocated(titleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		WebElement descInput = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionField));

		descInput.clear();
		descInput.sendKeys(description);

		for (String item : items) {
			addGridItem(item);
		}

		saveBlock();

		System.out.println("Grid block created successfully");
	}

	public void selectButton() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement button = wait.until(ExpectedConditions.elementToBeClickable(buttonBlock));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

		pause(1);

		System.out.println("Button block selected");
	}

	public void createButton(String text, String blockNumber) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement textBox = wait.until(ExpectedConditions.elementToBeClickable(buttonTextField));

		textBox.clear();
		textBox.sendKeys(text);

		WebElement numberBox = wait.until(ExpectedConditions.elementToBeClickable(buttonNumberField));

		numberBox.clear();
		numberBox.sendKeys(blockNumber);

		saveBlock();

		System.out.println("Button block created");
	}

	public void createButtonWithUrl(String text, String url) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement textBox = wait.until(ExpectedConditions.elementToBeClickable(buttonTextField));

		textBox.clear();
		textBox.sendKeys(text);

		WebElement urlBox = wait.until(ExpectedConditions.elementToBeClickable(urlField));

		urlBox.clear();
		urlBox.sendKeys(url);

		saveBlock();

		System.out.println("Button URL created");
	}

	public void selectSectionBreak() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement sectionBreak = wait.until(ExpectedConditions.elementToBeClickable(sectionBreakBlock));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", sectionBreak);

		pause(1);

		System.out.println("Section Break selected");
	}

	public void createSectionBreak(String title) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement titleInput = wait.until(ExpectedConditions.visibilityOfElementLocated(titleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		pause(1);

		saveBlock();

		System.out.println("Section Break created successfully");
	}

	public void selectBlockCarousel() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement carousel = wait.until(ExpectedConditions.elementToBeClickable(blockCarouselBlock));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", carousel);

		pause(1);

		System.out.println("Block Carousel selected");
	}

	public void createBlockCarousel(String title, String description) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement titleInput = wait.until(ExpectedConditions.visibilityOfElementLocated(titleField));

		titleInput.clear();
		titleInput.sendKeys(title);

		WebElement descInput = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionField));

		descInput.clear();
		descInput.sendKeys(description);

		pause(1);

		saveBlock();

		System.out.println("Block Carousel created successfully");
	}

	public void openCreatedModuleContainer() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		wait.until(ExpectedConditions.presenceOfElementLocated(createdModuleContainer));

		List<WebElement> modules = driver.findElements(createdModuleContainer);
		WebElement module = modules.get(modules.size() - 1);

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", module);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", module);

		pause(2);

		System.out.println("Opened Module Container");
	}

}
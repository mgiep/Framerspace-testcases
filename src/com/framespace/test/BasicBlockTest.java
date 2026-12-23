package com.framespace.test;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class BasicBlockTest extends BaseCourseEditorTest {
	
	@Test(priority = 1)
	public void createModuleContainer() {
		String imagePath = java.nio.file.Paths.get(System.getProperty("user.dir"), "testdata", "Course2.png")
				.toAbsolutePath().toString();

		openBasicBlock();
		basic.selectModuleContainer();
		basic.createModuleContainer(imagePath, "Automation Testing Module",
				"This is a module container created through selenium automation.");
		System.out.println("Module Container Created Successfully");
	}

	@Test(priority = 2)
	public void createRichText() {
		openBasicBlock();
		basic.selectRichText();
		basic.createRichText("This is rich text content added by Selenium automation.");
		System.out.println("Rich Text Created Successfully");
	}

	@Test(priority = 3)
	public void createListBlock() {
		openBasicBlock();
		basic.selectList();
		basic.createList("Programming Languages", "List created through Selenium automation", "Java", "Python",
				"JavaScript", "TypeScript");
		System.out.println("List Block Created Successfully");
	}

	@Test(priority = 4)
	public void createToggleListBlock() {
		openBasicBlock();
		basic.selectToggleList();
		basic.createToggleList("What is Java?", "Java is a programming language.", "What is Selenium?",
				"Selenium is a test automation tool.", "What is TestNG?", "TestNG is a testing framework.");
		System.out.println("Toggle List Created Successfully");
	}

	@Test(priority = 5)
	public void createDividerBlock() {
		openBasicBlock();
		basic.selectDivider();
		basic.createDivider("Take a deep breath", "10", "Wave");
		System.out.println("Divider Block Created Successfully");
	}

	@Test(priority = 6)
	public void createGridBlock() {
		openBasicBlock();
		basic.selectGrid();
		basic.createGrid("Programming Languages", "Grid created through Selenium automation", "Java", "Python",
				"JavaScript", "TypeScript");
		System.out.println("Grid Block Created Successfully");
	}

	@Test(priority = 7)
	public void createButtonUrlBlock() {
		openBasicBlock();
		basic.selectButton();
		basic.createButtonWithUrl("Open Google", "https://youtu.be/Bsq_yJAGqZU?si=ItruEpw7aLeQNT2E");
		System.out.println("Button URL Block Created Successfully");
	}

	@Test(priority = 8)
	public void createSectionBreakBlock() {
		openBasicBlock();
		basic.selectSectionBreak();
		basic.createSectionBreak("Automation Testing Section");
		System.out.println("Section Break Block Created Successfully");
	}

	@Test(priority = 9)
	public void createBlockCarousel() {
		openBasicBlock();
		basic.selectBlockCarousel();
		basic.createBlockCarousel("Programming Concepts", "This carousel was created through Selenium automation.");
		System.out.println("Block Carousel Created Successfully");
	}
}
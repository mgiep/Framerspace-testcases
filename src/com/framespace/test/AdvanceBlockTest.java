package com.framespace.test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.framespace.pages.AdvanceBlockPage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class AdvanceBlockTest extends BaseCourseEditorTest {

	private AdvanceBlockPage advance;

	@BeforeClass(dependsOnMethods = "setupCourseEditor")
	public void initAdvancePage() {
		advance = new AdvanceBlockPage(driver);
	}

	@Test(priority = 1)
	public void createPasteBlock() {
		openAdvancedBlock();
		advance.selectPasteBlock();
		advance.createPasteBlock("Kh2NRmm850");
		System.out.println("Paste Block Created Successfully");
	}

	@Test(priority = 2)
	public void createGandhiBotBlock() {
		openAdvancedBlock();
		advance.selectGandhiBotBlock();
		advance.createGandhiBotBlock("Automation GandhiBot");
		System.out.println("GandhiBot Block Created Successfully");
	}

	@Test(priority = 3)
	public void createComicStripTextBlock() {
		openAdvancedBlock();
		advance.selectComicStripBlock();
		advance.createComicStripWithText("This comic strip was created through Selenium automation.");
		System.out.println("Comic Strip Text Block Created Successfully");
	}

	@Test(priority = 4)
	public void createComicStripImageBlock() {
		openAdvancedBlock();
		advance.selectComicStripBlock();
		advance.createComicStripWithImage(getTestDataFilePath("images.jpg"));
		System.out.println("Comic Strip Image Block Created Successfully");
	}

	@Test(priority = 5)
	public void createComicStripBlock() {
		openAdvancedBlock();
		advance.selectComicStripBlock();
		advance.createComicStrip(getTestDataFilePath("images.jpg"),
				"Comic created through Selenium automation.");
		System.out.println("Comic Strip Created Successfully");
	}

	@Test(priority = 6)
	public void createNativeEmbedYoutubeBlock() {
		openAdvancedBlock();
		advance.selectNativeEmbedBlock();
		advance.createNativeEmbedBlock("Selenium Tutorial", "Youtube", "https://www.youtube.com/watch?v=4XTsAAHW_Tc");
		System.out.println("Native Embed Youtube Block Created Successfully");
	}

	@Test(priority = 7)
	public void createNativeEmbedPadletBlock() {
		openAdvancedBlock();
		advance.selectNativeEmbedBlock();
		advance.createNativeEmbedBlock("My Padlet", "Padlet", "https://padlet.com/example");
		System.out.println("Native Embed Padlet Block Created Successfully");
	}

	@Test(priority = 8)
	public void createEmbededCodeBlock() {
		openAdvancedBlock();
		advance.selectEmbededCodeBlock();
		advance.createEmbededCodeBlock("Google Map", "<iframe src='https://www.google.com/maps/embed?...'></iframe>");
		System.out.println("Embeded Code Block Created Successfully");
	}

	@Test(priority = 9)
	public void createYoutubeIframeBlock() {
		openAdvancedBlock();
		advance.selectEmbededCodeBlock();
		advance.createEmbededCodeBlock("YouTube Video",
				"<iframe width='560' height='315' src='https://www.youtube.com/embed/dQw4w9WgXcQ'></iframe>");
		System.out.println("YouTube Embedded Code Block Created Successfully");
	}

	@Test(priority = 10)
	public void createScormBlock() {
		openAdvancedBlock();
		advance.selectScormBlock();
		advance.createScormBlock(getTestDataFilePath("courseicon.jpg"), "Automation SCORM",
				"This SCORM package was created through Selenium automation.",
				"https://example.com/scorm/index.html");
		advance.saveBlock();
		System.out.println("SCORM Block Created Successfully");
	}

	@Test(priority = 11)
	public void createRequiredScormBlock() {
		openAdvancedBlock();
		advance.selectScormBlock();
		advance.createScormBlock(getTestDataFilePath("Course2.png"), "Automation SCORM",
				"This SCORM package was created through Selenium automation.",
				"https://example.com/scorm/index.html");
		advance.markScormAsRequired();
		advance.saveBlock();
		System.out.println("Required SCORM Block Created Successfully");
	}
}
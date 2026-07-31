package com.framespace.test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import com.framespace.base.BaseTest;
import com.framespace.pages.BasicBlockPage;
import com.framespace.pages.CourseEditorPage;
import com.framespace.pages.CreateCoursePage;
import com.framespace.pages.AdvanceBlockPage;
import com.framespace.pages.MediaBlockPage;
import com.framespace.pages.UserInputBlockPage;

public class CourseEditorTest extends BaseTest {

	private CreateCoursePage course;
	private CourseEditorPage editor;
	private BasicBlockPage basic;
	private AdvanceBlockPage advance;
	private MediaBlockPage media;
	private UserInputBlockPage userInput;

	private void openCourseEditor() {

		driver.get("https://fsui.framerspace.com/");

		course = new CreateCoursePage(driver);
		editor = new CourseEditorPage(driver);
		basic = new BasicBlockPage(driver);
		advance = new AdvanceBlockPage(driver);
		media = new MediaBlockPage(driver);
		userInput = new UserInputBlockPage(driver);

		course.login("testuser1@gmail.com", "Harsh@123");

		course.handlePopups();
		course.openManagedCourses();

		editor.clickViewAsEditor();
		editor.switchToNewTab();

		System.out.println("Current URL After Editor = " + driver.getCurrentUrl());
	}

	@BeforeClass
	public void setupCourse() {

		openCourseEditor();

		editor.clickAddBlock();

		basic.selectModuleContainer();

		basic.createModuleContainer("C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\course.png", "Automation Module",
				"Module created by Selenium");

		basic.openCreatedModuleContainer();
	}

	// ==========================
	// Helper Method
	// ==========================

	private void openBasicBlock() {
		editor.clickAddBlock();
//        editor.clickBasicBlocks();
	}

	private void openAdvancedBlock() {
		editor.clickAddBlock();
		editor.clickAdvancedBlocks();
	}

	private void openMediaBlock() {
		editor.clickAddBlock();
		editor.clickMediaBlocks();
	}

	private void openUserInputBlock() {
		editor.clickAddBlock();
		editor.clickUserInputBlocks();
	}

	@Test(priority = 1)
	public void createModuleContainer() {

		openBasicBlock();

		editor.clickAddBlock();

		basic.selectModuleContainer();

		basic.createModuleContainer("C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\course.png",
				"Automation Testing Module", "This is a module container created through selenium automation.");

		System.out.println("Module Container Created Successfully");
	}

//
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

//
	@Test(priority = 4)
	public void createToggleListBlock() {

		editor.clickAddBlock();

		basic.selectToggleList();

		basic.createToggleList("What is Java?", "Java is a programming language.", "What is Selenium?",
				"Selenium is a test automation tool.", "What is TestNG?", "TestNG is a testing framework.");

		System.out.println("Toggle List Created Successfully");
	}

	@Test(priority = 5)
	public void createDividerBlock() {

		editor.clickAddBlock();

		basic.selectDivider();

		basic.createDivider("Take a deep breath", "10", "Wave");

		System.out.println("Divider Block Created Successfully");
	}

//
	@Test(priority = 6)
	public void createGridBlock() {

		editor.clickAddBlock();

		basic.selectGrid();

		basic.createGrid("Programming Languages", "Grid created through Selenium automation", "Java", "Python",
				"JavaScript", "TypeScript");

		System.out.println("Grid Block Created Successfully");
	}

	@Test(priority = 7)
	public void createButtonUrlBlock() {

		editor.clickAddBlock();

		basic.selectButton();

		basic.createButtonWithUrl("Open Google", "https://youtu.be/Bsq_yJAGqZU?si=ItruEpw7aLeQNT2E");

		System.out.println("Button URL Block Created Successfully");
	}

	@Test(priority = 8)
	public void createSectionBreakBlock() {

		editor.clickAddBlock();

		basic.selectSectionBreak();

		basic.createSectionBreak("Automation Testing Section");

		System.out.println("Section Break Block Created Successfully");
	}

//
	@Test(priority = 9)
	public void createBlockCarousel() {

		editor.clickAddBlock();

		basic.selectBlockCarousel();

		basic.createBlockCarousel("Programming Concepts", "This carousel was created through Selenium automation.");

		System.out.println("Block Carousel Created Successfully");
	}

	// Advance Block //

	@Test(priority = 10)
	public void createPasteBlock() {

		openAdvancedBlock();

		advance.selectPasteBlock();

		advance.createPasteBlock("Kh2NRmm850");

		System.out.println("Paste Block Created Successfully");
	}

	@Test(priority = 11)
	public void createGandhiBotBlock() {

		openAdvancedBlock();

		advance.selectGandhiBotBlock();

		advance.createGandhiBotBlock("Automation GandhiBot");

		System.out.println("GandhiBot Block Created Successfully");
	}

	@Test(priority = 12)
	public void createComicStripTextBlock() {

		openAdvancedBlock();

		advance.selectComicStripBlock();

		advance.createComicStripWithText("This comic strip was created through Selenium automation.");

		System.out.println("Comic Strip Text Block Created Successfully");
	}

//	
	@Test(priority = 13)
	public void createComicStripImageBlock() {

		openAdvancedBlock();

		advance.selectComicStripBlock();

		advance.createComicStripWithImage("C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\ephonoLogo.jpeg");

		System.out.println("Comic Strip Image Block Created Successfully");
	}

	@Test(priority = 14)
	public void createComicStripBlock() {

		openAdvancedBlock();

		advance.selectComicStripBlock();

		advance.createComicStrip("C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\ephonoLogo.jpeg",
				"Comic created through Selenium automation.");

		System.out.println("Comic Strip Created Successfully");
	}


	@Test(priority = 15)
	public void createNativeEmbedYoutubeBlock() {

		openAdvancedBlock();

		advance.selectNativeEmbedBlock();

		advance.createNativeEmbedBlock("Selenium Tutorial", "Youtube", "https://www.youtube.com/watch?v=4XTsAAHW_Tc");

		System.out.println("Native Embed Youtube Block Created Successfully");
	}
//
//
	@Test(priority = 16)
	public void createNativeEmbedPadletBlock() {

		openAdvancedBlock();

		advance.selectNativeEmbedBlock();

		advance.createNativeEmbedBlock("My Padlet", "Padlet", "https://padlet.com/example");

		System.out.println("Native Embed Padlet Block Created Successfully");
	}

//
	@Test(priority = 17)
	public void createEmbededCodeBlock() {

		openAdvancedBlock();

		advance.selectEmbededCodeBlock();

		advance.createEmbededCodeBlock("Google Map", "<iframe src='https://www.google.com/maps/embed?...'></iframe>");

		System.out.println("Embeded Code Block Created Successfully");
	}

////
	@Test(priority = 18)
	public void createYoutubeIframeBlock() {

		openAdvancedBlock();

		advance.selectEmbededCodeBlock();

		advance.createEmbededCodeBlock("YouTube Video",
				"<iframe width='560' height='315' src='https://www.youtube.com/embed/dQw4w9WgXcQ'></iframe>");

		System.out.println("YouTube Embedded Code Block Created Successfully");
	}

//
	@Test(priority = 19)
	public void createScormBlock() {

	    openAdvancedBlock();

	    advance.selectScormBlock();

	    advance.createScormBlock(
	        "C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\l.webp",
	        "Automation SCORM",
	        "This SCORM package was created through Selenium automation.",
	        "https://example.com/scorm/index.html");

	    advance.saveBlock();

	    System.out.println("SCORM Block Created Successfully");
	}
//
	@Test(priority = 20)
	public void createRequiredScormBlock() {

	    openAdvancedBlock();
	    System.out.println("1");

	    advance.selectScormBlock();
	    System.out.println("2");

	    advance.createScormBlock(
	        "C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\l.webp",
	        "Automation SCORM",
	        "This SCORM package was created through Selenium automation.",
	        "https://example.com/scorm/index.html");
	    System.out.println("3");

	    advance.markScormAsRequired();
	    System.out.println("4");

	    advance.saveBlock();
	    System.out.println("5");

	    System.out.println("Required SCORM Block Created Successfully");
	}

	// Media Block //

	@Test(priority = 21)
	public void createImageWithTextBlock() {

		openMediaBlock();

		media.selectImagesBlock();

		media.createImageBlock("Automation Image", "C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\profile.jpg");

		System.out.println("Image With Text Block Created Successfully");
	}

	@Test(priority = 22)
	public void createWebBookmarkBlock() {

		openMediaBlock();

		media.selectWebBookmarksBlock();

		media.createWebBookmarksBlock("https://youtu.be/20BcC2wO-iw?si=JwPblOiTaEMFUdEF");

		System.out.println("Web Bookmark Block Created Successfully");
	}

	@Test(priority = 23)
	public void createVideoBlock() {

		openMediaBlock();

		media.selectVideoBlock();

		media.createVideoBlock("Automation Video", "C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\vide2.mp4");

		System.out.println("Video Block Created Successfully");
	}

	@Test(priority = 24)
	public void createAudioBlock() {

		openMediaBlock();

		media.selectAudioBlock();

		media.createAudioBlock("Audio Test", "C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\sample-15s.mp3");

		System.out.println("Audio Block Created");
	}

	@Test(priority = 25)
	public void createFileBlock() {

		openMediaBlock();

		media.selectFileBlock();

		media.createFileBlock("Sample PDF", "C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\INVM-10433.pdf");

		System.out.println("File Block Created");
	}

	@Test(priority = 26)
	public void createGifBlock() {

		openMediaBlock();

		media.selectGifBlock();

		media.createGifBlock("cat");

		System.out.println("GIF Block Created");
	}
	
	@Test(priority = 27)
	public void createMCQBlock() {

	    System.out.println("===== MCQ TEST START =====");

	    openUserInputBlock();
	    System.out.println("Step 1 : User Input Block Opened");

	    userInput.selectMCQBlock();
	    System.out.println("Step 2 : MCQ Block Selected");

	    userInput.createMCQBlock(
	            "What is the capital of India?",
	            "New Delhi",
	            "Mumbai",
	            "Lucknow",
	            "Kolkata");
	    System.out.println("Step 3 : MCQ Data Filled");

	    userInput.openAdvanceOptions();
	    System.out.println("Step 4 : Advance Options Opened");

	    userInput.markAsRequired();
	    System.out.println("Step 5 : Marked As Required");

	    userInput.saveBlock();
	    System.out.println("Step 6 : Block Saved");

	    System.out.println("===== MCQ BLOCK CREATED SUCCESSFULLY =====");
	}
	
	@Test(priority = 28)
	public void createFillInTheBlanksBlock() {

		openUserInputBlock();

		userInput.selectFillInTheBlanksBlock();

		userInput.createFillInTheBlanksBlock(

				"Fill in the blanks", "Complete the sentence correctly.",

				"Framespace", "2", "Automation", "2", "Testing", "2", "Selenium", "2"

		);

		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("Fill In The Blanks Block Created Successfully");
	}

	@Test(priority = 29)
	public void createAdvancedFillInTheBlanksBlock() {

	    System.out.println("TEST START");

	    openUserInputBlock();

	    System.out.println("After openUserInputBlock");

	    userInput.selectAdvancedFillInTheBlanksBlock();

	    System.out.println("After selectAdvancedFillInTheBlanksBlock");

	    userInput.createAdvancedFillInTheBlanksBlock(
	            "India's capital is ____.",
	            "Choose the correct answer.",
	            "New Delhi",
	            "New Delhi",
	            "Mumbai",
	            "Lucknow",
	            "Kolkata");

	    System.out.println("After createAdvancedFillInTheBlanksBlock");

	    userInput.openAdvanceOptions();
	    userInput.markAsRequired();
	    userInput.saveBlock();

	    System.out.println("TEST END");
	}

	@Test(priority = 30)
	public void createMatchTheFollowingBlock() {

		openUserInputBlock();

		userInput.selectAdvancedMatchTheFollowingBlock();

		userInput.selectMatchTheFollowingBlock();

		userInput.createMatchTheFollowingBlock("Match the Places", "Match the image with the correct place.",

				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\india.jpg", "India",
				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\delhi.avif", "Delhi",

				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\japan.avif", "Japan",
				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\tokyo.avif", "Tokyo");
//
		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("Match the Following Block Created Successfully");
	}

	@Test(priority = 31)
	public void createAdvancedMatchTheFollowingHorizontalBlock() {

		openUserInputBlock();

		userInput.selectAdvancedMatchTheFollowingBlock();

		userInput.createAdvancedMatchTheFollowingBlock("Match Countries", "Match image with country.",

				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\india.jpg", "India",

				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\delhi.avif", "Delhi",

				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\japan.avif", "Japan",

				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\tokyo.avif", "Tokyo");

		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("Advanced Match The Following Horizontal Block Created");
	}

	@Test(priority = 32)
	public void createAdvancedMatchTheFollowingVerticalBlock() {

		openUserInputBlock();

		userInput.selectAdvancedMatchTheFollowingBlock();

		userInput.selectVerticalStyle();

		userInput.createAdvancedMatchTheFollowingBlock("Match Countries", "Match image with country.",

				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\india.jpg", "India",

				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\delhi.avif", "Delhi",

				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\japan.avif", "Japan",

				"C:\\Users\\Work\\OneDrive\\Pictures\\Invoice\\tokyo.avif", "Tokyo");

		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("Advanced Match The Following Vertical Block Created");
	}

	@Test(priority = 33)
	public void createTextResponseBlock() {

		openUserInputBlock();

		userInput.selectTextResponseBlock();
//
		userInput.createTextResponseBlock("What is Artificial Intelligence?", "Write your answer in your own words.",
				"AI, Artificial Intelligence, Machine Learning");

		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("Text Response Block Created");
	}

	@Test(priority = 34)
	public void createAITextResponseBlock() {

		openUserInputBlock();

		userInput.selectAITextResponseBlock();

		userInput.createAITextResponseBlock("Explain Artificial Intelligence.", "Write your answer in detail.", "7",
				"Artificial Intelligence is the simulation of human intelligence by machines.");

		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("AI Text Response Block Created");
	}

//    
	@Test(priority = 35)
	public void createPeerEvaluationBlock() {

		openUserInputBlock();

		userInput.selectPeerEvaluationBlock();

		userInput.createPeerEvaluationBlock("Explain Artificial Intelligence", "Write your answer in detail.", "3", "3",
				"24");

		// Optional
		// userInput.clickGenerateAIResponses();

		userInput.openAdvanceOptions();
		userInput.saveBlock();

		System.out.println("Peer Evaluation Block Created");
	}

	@Test(priority = 36)
	public void createAudioRecordingBlock() {

		openUserInputBlock();

		userInput.selectAudioRecordingBlock();

		userInput.createAudioRecordingBlock("Audio Recording Activity", "Record your response in your own voice.");

		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("Audio Recording Block Created");
	}

//	
	@Test(priority = 37)
	public void createVideoRecordingBlock() {

		openUserInputBlock();

		userInput.selectVideoRecordingBlock();

		userInput.createVideoRecordingBlock("Video Recording Activity", "Record a short video explaining your answer.");

		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("Video Recording Block Created");
	}

	@Test(priority = 38)
	public void createUploadFileBlock() {

		openUserInputBlock();

		userInput.selectUploadFileBlock();

		userInput.createUploadFileBlock("Assignment Submission", "Upload your assignment in PDF or DOCX format.");

		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("Upload File Block Created");
	}

	@Test(priority = 39)
	public void createFSFormBlock() {

		openUserInputBlock();

		userInput.selectFSFormBlock();

		userInput.createFSFormBlock("https://fsforms-staging.framerspace.com/9FSG9r-test-4?uniqueid=",
				"Employee Feedback Form");

		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("FS Form Block Created");
	}

	@Test(priority = 40)
	public void createSurveyMonkeyBlock() {

		openUserInputBlock();

		userInput.selectSurveyMonkeyBlock();

		userInput.createSurveyMonkeyBlock(
				"https://www.surveymonkey.com/r/TEST123?uniqueId=${uniqueId}&courseId=${courseId}",
				"Course Feedback Survey");

		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();

		System.out.println("Survey Monkey Block Created");
	}

	@Test(priority = 41)
	public void createEmpathyGameBlock() {

		openUserInputBlock();

		userInput.selectEmpathyGameBlock();

		userInput.createEmpathyGameBlock("https://your-empathy-game-url.com");

		userInput.saveBlock();

		System.out.println("Empathy Game Block Created");
	}

}
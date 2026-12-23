package com.framespace.test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.framespace.pages.UserInputBlockPage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class UserInputBlockTest extends BaseCourseEditorTest {

	private UserInputBlockPage userInput;

	@BeforeClass(dependsOnMethods = "setupCourseEditor")
	public void initUserInputPage() {
		userInput = new UserInputBlockPage(driver);
	}

	@Test(priority = 1)
	public void createMCQBlock() {
		openUserInputBlock();
		userInput.selectMCQBlock();
		userInput.createMCQBlock("What is the capital of India?", "New Delhi", "Mumbai", "Lucknow", "Kolkata");
		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("MCQ Block Created Successfully");
	}

	@Test(priority = 2)
	public void createFillInTheBlanksBlock() {
		openUserInputBlock();
		userInput.selectFillInTheBlanksBlock();
		userInput.createFillInTheBlanksBlock("Fill in the blanks", "Complete the sentence correctly.", "Framespace",
				"2", "Automation", "2", "Testing", "2", "Selenium", "2");
		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("Fill In The Blanks Block Created Successfully");
	}

	@Test(priority = 3)
	public void createAdvancedFillInTheBlanksBlock() {
		openUserInputBlock();
		userInput.selectAdvancedFillInTheBlanksBlock();
		userInput.createAdvancedFillInTheBlanksBlock("India's capital is ____.", "Choose the correct answer.",
				"New Delhi", "New Delhi", "Mumbai", "Lucknow", "Kolkata");
		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("Advanced Fill In The Blanks Block Created Successfully");
	}

	@Test(priority = 4)
	public void createMatchTheFollowingBlock() {
		openUserInputBlock();
		userInput.selectAdvancedMatchTheFollowingBlock();
		userInput.selectMatchTheFollowingBlock();
		userInput.createMatchTheFollowingBlock("Match the Places", "Match the image with the correct place.",
				getTestDataFilePath("india.jpg"), "India",
				getTestDataFilePath("delhi.avif"), "Delhi",
				getTestDataFilePath("japan.avif"), "Japan",
				getTestDataFilePath("tokyo.avif"), "Tokyo");
		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("Match the Following Block Created Successfully");
	}

	@Test(priority = 5)
	public void createAdvancedMatchTheFollowingHorizontalBlock() {
		openUserInputBlock();
		userInput.selectAdvancedMatchTheFollowingBlock();
		userInput.createAdvancedMatchTheFollowingBlock("Match Countries", "Match image with country.",
				getTestDataFilePath("india.jpg"), "India",
				getTestDataFilePath("delhi.avif"), "Delhi",
				getTestDataFilePath("japan.avif"), "Japan",
				getTestDataFilePath("tokyo.avif"), "Tokyo");
		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("Advanced Match The Following Horizontal Block Created");
	}

	@Test(priority = 6)
	public void createAdvancedMatchTheFollowingVerticalBlock() {
		openUserInputBlock();
		userInput.selectAdvancedMatchTheFollowingBlock();
		userInput.selectVerticalStyle();
		userInput.createAdvancedMatchTheFollowingBlock("Match Countries", "Match image with country.",
				getTestDataFilePath("india.jpg"), "India",
				getTestDataFilePath("delhi.avif"), "Delhi",
				getTestDataFilePath("japan.avif"), "Japan",
				getTestDataFilePath("tokyo.avif"), "Tokyo");
		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("Advanced Match The Following Vertical Block Created");
	}

	@Test(priority = 7)
	public void createTextResponseBlock() {
		openUserInputBlock();
		userInput.selectTextResponseBlock();
		userInput.createTextResponseBlock("What is Artificial Intelligence?", "Write your answer in your own words.",
				"AI, Artificial Intelligence, Machine Learning");
		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("Text Response Block Created");
	}

	@Test(priority = 8)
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

	@Test(priority = 9)
	public void createPeerEvaluationBlock() {
		openUserInputBlock();
		userInput.selectPeerEvaluationBlock();
		userInput.createPeerEvaluationBlock("Explain Artificial Intelligence", "Write your answer in detail.", "3", "3",
				"24");
		userInput.openAdvanceOptions();
		userInput.saveBlock();
		System.out.println("Peer Evaluation Block Created");
	}

	@Test(priority = 10)
	public void createAudioRecordingBlock() {
		openUserInputBlock();
		userInput.selectAudioRecordingBlock();
		userInput.createAudioRecordingBlock("Audio Recording Activity", "Record your response in your own voice.");
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("Audio Recording Block Created");
	}

	@Test(priority = 11)
	public void createVideoRecordingBlock() {
		openUserInputBlock();
		userInput.selectVideoRecordingBlock();
		userInput.createVideoRecordingBlock("Video Recording Activity", "Record a short video explaining your answer.");
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("Video Recording Block Created");
	}

	@Test(priority = 12)
	public void createUploadFileBlock() {
		openUserInputBlock();
		userInput.selectUploadFileBlock();
		userInput.createUploadFileBlock("Assignment Submission", "TestPdf.pdf");
		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("Upload File Block Created");
	}

	@Test(priority = 13)
	public void createFSFormBlock() {
		openUserInputBlock();
		userInput.selectFSFormBlock();
		userInput.createFSFormBlock("https://fsforms-staging.framerspace.com/M0Eovn-test-3?uniqueid=",
				"Employee Feedback Form");
		userInput.openAdvanceOptions();
		userInput.markAsRequired();
		userInput.saveBlock();
		System.out.println("FS Form Block Created");
	}

	@Test(priority = 14)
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

	@Test(priority = 15)
	public void createEmpathyGameBlock() {
		openUserInputBlock();
		userInput.selectEmpathyGameBlock();
		userInput.createEmpathyGameBlock("https://your-empathy-game-url.com");
		userInput.saveBlock();
		System.out.println("Empathy Game Block Created");
	}
}
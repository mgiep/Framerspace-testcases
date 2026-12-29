package com.framespace.test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.framespace.pages.MediaBlockPage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class MediaBlockTest extends BaseCourseEditorTest {

	private MediaBlockPage media;

	@BeforeClass(dependsOnMethods = "setupCourseEditor")
	public void initMediaPage() {
		media = new MediaBlockPage(driver);
	}

	@Test(priority = 1)
	public void createImageWithTextBlock() {
		openMediaBlock();
		media.selectImagesBlock();
		media.createImageBlock("Automation Image", getTestDataFilePath("profile.jpg"));
		System.out.println("Image With Text Block Created Successfully");
	}

	@Test(priority = 2)
	public void createWebBookmarkBlock() {
		openMediaBlock();
		media.selectWebBookmarksBlock();
		media.createWebBookmarksBlock("https://youtu.be/20BcC2wO-iw?si=JwPblOiTaEMFUdEF");
		System.out.println("Web Bookmark Block Created Successfully");
	}

	@Test(priority = 3)
	public void createVideoBlock() {
		openMediaBlock();
		media.selectVideoBlock();
		media.createVideoBlock("Automation Video", getTestDataFilePath("vide2.mp4"));
		System.out.println("Video Block Created Successfully");
	}

	@Test(priority = 4)
	public void createAudioBlock() {
		openMediaBlock();
		media.selectAudioBlock();
		media.createAudioBlock("Audio Test", getTestDataFilePath("sample-15s.mp3"));
		System.out.println("Audio Block Created");
	}

	@Test(priority = 5)
	public void createFileBlock() {
		openMediaBlock();
		media.selectFileBlock();
		media.createFileBlock("Sample PDF", getTestDataFilePath("TestPdf.pdf"));
		System.out.println("File Block Created");
	}

	@Test(priority = 6)
	public void createGifBlock() {
		openMediaBlock();
		media.selectGifBlock();
		media.createGifBlock("cat");
		System.out.println("GIF Block Created");
	}
}
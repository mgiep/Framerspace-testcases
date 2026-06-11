package com.framespace.test;

import com.framespace.pages.CreateCoursePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.annotations.Test;
import com.framespace.utils.TestListener;

import java.time.Duration;
@Listeners(TestListener.class)
public class CreateCourseTest {

    WebDriver driver;
    CreateCoursePage coursePage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://fsui.framerspace.com/");
        coursePage = new CreateCoursePage(driver); // Pass driver to page class
    }

    @Test
    public void testCourseCreationFlow() {
        coursePage.login("harsh@ephonon.com", "Harsh@123");
        coursePage.handlePopups();
        coursePage.openCourseCreation();

        // Fill course details with specific values
        coursePage.fillCourseDetails(
            "Digital Citizenship Essentials",     // Course Name
            "This is an automated test course description.", // Description
            "Private",                            // Privacy
            "Facilitated",                        // Cohort Visibility
            "Teachers",                           // Audience
            "English",                            // Language
            "60",                                  // Duration
            true, true, true,                      // Toggles: Discussion, Dashboard, Certification
            1, 1                                   // Certification dropdown indices
        );

        coursePage.saveCourse();
    }
    
    @Test

public void testCourseUpdateFlow() {

    coursePage.login("harsh@ephonon.com", "Harsh@123");

    coursePage.handlePopups();

    coursePage.openManagedCourses();

    coursePage.editCourse();

    coursePage.updateCourseDetails(
            "Digital Citizenship Essentials Updated",
            "Updated by Selenium Automation",
            "90");

    coursePage.saveCourse();
}
    @AfterMethod
    public void tearDown() throws InterruptedException{
    	Thread.sleep(5000);
        driver.quit();
    }
}
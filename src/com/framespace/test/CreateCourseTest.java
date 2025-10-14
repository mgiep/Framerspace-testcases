package com.framespace.test;

import com.framespace.pages.CreateCoursePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class CreateCourseTest {

    WebDriver driver;
    CreateCoursePage coursePage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://fsui.framerspace.com/");
        coursePage = new CreateCoursePage(driver); // Pass driver to page class
    }

    @Test
    public void testCourseCreationFlow() {
        coursePage.login("compulsory-badger-violet-courtney", "qwerty@1");
        coursePage.handlePopups();
        coursePage.openCourseCreation();

        // Fill course details with specific values
        coursePage.fillCourseDetails(
            "Digital Citizenship Essentials",     // Course Name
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

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
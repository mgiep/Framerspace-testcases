package com.framespace.test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;
import com.framespace.pages.CreateCoursePage;
import com.framespace.pages.PopupPage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class CreateCourseTest extends BaseTest {

    private CreateCoursePage coursePage;
    private PopupPage popupPage;

    @BeforeClass
    public void setupCreateCourse() {
        driver.get("https://fsui.framerspace.com/");

        coursePage = new CreateCoursePage(driver);
        popupPage = new PopupPage(driver);

        // 1. Login using the verified flow
        coursePage.login("testuser1@gmail.com", "Harsh@123");

        // 2. Clear any blocking modal/resume dialogs
        popupPage.closeAllPopups(2);

        System.out.println("Login completed and post-login popups handled.");
    }

    @DataProvider(name = "courseCreationData")
    public Object[][] getCourseCreationData() {
        return new Object[][] {
            {
                "Digital Citizenship Essentials",                // courseName
                "This is an automated test course description.", // description
                "Teachers",                                      // audience
                "English",                                       // language
                "60",                                            // duration
                true,                                            // enableDiscussion
                true,                                            // enableDashboard
                "testdata/Course1.jpg"   // coverImagePath
            }
        };
    }

    @DataProvider(name = "courseUpdateData")
    public Object[][] getCourseUpdateData() {
        return new Object[][] {
            {
                "Digital Citizenship Essentials Updated",        // updatedCourseName
                "Updated by Selenium Automation",                // updatedDescription
                "90",                                            // updatedDuration
                "testdata/Course2.jpg" // updatedCoverImagePath (set null if not updating image)
            }
        };
    }

    @Test(priority = 1, dataProvider = "courseCreationData")
    public void testCourseCreationFlow(String courseName, String description, String audience,
            String language, String duration, boolean enableDiscussion,
            boolean enableDashboard, String coverImagePath) {

        // Defensive check: clear any unexpected residual dialogs
        if (popupPage.isPopupDisplayed()) {
            popupPage.closeAllPopups(1);
        }

        // Open Course Creation modal
        coursePage.openCourseCreation();

        // Fill course details including cover image from test data
        coursePage.fillCourseDetails(
            courseName,
            description,
            audience,
            language,
            duration,
            enableDiscussion,
            enableDashboard,
            coverImagePath
        );

        // Save course
        coursePage.saveCourse();
        System.out.println("Course creation completed successfully.");
    }

    @Test(priority = 2, dependsOnMethods = "testCourseCreationFlow", dataProvider = "courseUpdateData")
    public void testCourseUpdateFlow(String updatedName, String updatedDescription,
            String updatedDuration, String updatedCoverImagePath) {

        // Defensive check: clear any unexpected residual dialogs
        if (popupPage.isPopupDisplayed()) {
            popupPage.closeAllPopups(1);
        }

        // Navigate to Managed Courses
        coursePage.openManagedCourses();

        // Edit course
        coursePage.editCourse();

        // Update details
        coursePage.updateCourseDetails(
            updatedName,
            updatedDescription,
            updatedDuration
        );

        // Update cover image if provided in test data
        coursePage.uploadCourseCoverImage(updatedCoverImagePath);

        // Save updates
        coursePage.saveCourse();
        System.out.println("Course update completed successfully.");
    }
}
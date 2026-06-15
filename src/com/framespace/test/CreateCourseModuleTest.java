package com.framespace.test;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;
import com.framespace.pages.CreateBlockPage;
import com.framespace.pages.CreateCoursePage;

public class CreateCourseModuleTest extends BaseTest {

    @DataProvider(name = "blocks")
    public Object[][] blocks() {

        return new Object[][] {

                {"Rich Text"},
                {"List"},
                {"Toggle List"},
                {"Divider"},
                {"Grid"},
                {"Button"},
                {"Block Carousel"}

        };
    }

    @Test(dataProvider = "blocks")
    public void addAllModules(String blockName) {

        driver.get("https://fsui.framerspace.com");

        CreateCoursePage coursePage =
                new CreateCoursePage(driver);

        coursePage.login(
                "harsh@ephonon.com",
                "Harsh@123");

        coursePage.handlePopups();

        coursePage.openCourseCreation();

        coursePage.fillCourseDetails(
                "Automation Course",
                "Automation Description",
                "Private",
                "Facilitated",
                "Teachers",
                "English",
                "60",
                true,
                true,
                true,
                1,
                1);

        String courseId = coursePage.saveCourse();

        driver.get(
                "https://framerspace.com/course/createblock/?cid="
                        + courseId);

        CreateBlockPage blockPage =
                new CreateBlockPage(driver);

        blockPage.selectBlock(blockName);

        switch (blockName) {

        case "Rich Text":
            blockPage.fillRichText(
                    "Automation Rich Text");
            break;

        case "List":
            blockPage.fillRichText(
                    "List Item");
            break;

        case "Toggle List":
            blockPage.fillRichText(
                    "Toggle Content");
            break;
        }

        blockPage.saveBlock();
    }
}
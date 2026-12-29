package com.framespace.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.framespace.base.BaseTest;
import com.framespace.pages.CertificateVerificationPage;
import com.framespace.pages.CreateCoursePage;
import com.framespace.pages.PopupPage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class CertificateVerificationTest extends BaseTest {

    private CreateCoursePage course;
    private PopupPage popupPage;
    private CertificateVerificationPage certificatePage;

    @BeforeClass
    public void setupCertificateVerification() {
        driver.get("https://fsui.framerspace.com/");

        course = new CreateCoursePage(driver);
        popupPage = new PopupPage(driver);
        certificatePage = new CertificateVerificationPage(driver);

        // 1. Login using the verified flow
        course.login("testuser1@gmail.com", "Harsh@123");

        // 2. Clear any blocking modal/resume dialogs
        popupPage.closeAllPopups(2);

        System.out.println("Login completed and post-login popups handled.");
    }

    @Test
    public void verifyCertificateTest() {
        // Defensive check: clear any unexpected residual dialogs
        if (popupPage.isPopupDisplayed()) {
            popupPage.closeAllPopups(1);
        }

        // Open Verify Certificate modal/view
        certificatePage.openVerifyCertificate();

        // Enter certificate details
        certificatePage.enterCertificateName("Harsh Dwivedi");
        certificatePage.enterVerificationCode("94ba402a-24c8-4f55-8b10-25f2c248f3fb");

        // Submit verification
        certificatePage.clickVerify();

        // Check verification success
        boolean isSuccess = certificatePage.isVerificationSuccessful();

        // --- PAUSE HERE TO VIEW THE RESULT ON SCREEN ---
        try {
            System.out.println("Verification submitted! Pausing 7 seconds so you can inspect the result...");
            Thread.sleep(7000L); // Keeps browser open for 7 seconds so you can see the result
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Assertion
        Assert.assertTrue(
                isSuccess,
                "Certificate verification failed: confirmation or valid certificate details not displayed.");
    }
}
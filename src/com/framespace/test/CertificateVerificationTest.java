package com.framespace.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.framespace.pages.CertificateVerificationPage;
import com.framespace.pages.LoginPage;
import com.framespace.utils.TestListener;

@Listeners(TestListener.class)
public class CertificateVerificationTest {

    WebDriver driver;
    LoginPage loginPage;
    CertificateVerificationPage certificatePage;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://fsui.framerspace.com/");

        loginPage = new LoginPage(driver);
        certificatePage = new CertificateVerificationPage(driver);
    }

    @Test
    public void verifyCertificateTest() {

        // Open Login Modal
        loginPage.clickLoginButtonOnHome();

        // Login
        loginPage.loginAs(
                "harsh@ephonon.com",
                "Harsh@123");

        // Handle Resume popup if needed
        certificatePage.handlePopups();

        // Open Verify Certificate
        certificatePage.openVerifyCertificate();

        // Enter certificate details
        certificatePage.enterCertificateName("Harsh Dwivedi");
        certificatePage.enterVerificationCode("94ba402a-24c8-4f55-8b10-25f2c248f3fb");

        // Click Verify
        certificatePage.clickVerify();

        // Assertion
        Assert.assertTrue(
                certificatePage.isVerificationSuccessful(),
                "Certificate verification failed");
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {

        Thread.sleep(5000);

        driver.quit();
    }
}
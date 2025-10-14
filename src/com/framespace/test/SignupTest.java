package com.framespace.test;

import com.framespace.base.BaseTest;
import com.framespace.pages.SignupPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SignupTest extends BaseTest {

    private SignupPage signupPage;

    @BeforeMethod
    public void setUpTest() {
        driver.get("https://fsui.framerspace.com/");
        signupPage = new SignupPage(driver);
    }

    //Valid test
    @Test(priority = 1)
    public void testValidSignup() {
        signupPage.openSignupModal();
        signupPage.signUp(
            "18",
            "StrongPass@123",
            "StrongPass@123",
            "user@gmail.com",
            "user@gmail.com",
            "India",
            "Telangana",
            "Female",
            "XYZ School"
        );
        System.out.println("✅ Valid Sign-Up submitted successfully.");
    }

    //Invalid Age (Empty)
    @Test(priority = 2)
    public void testInvalidSignupEmptyAge() {
        signupPage.openSignupModal();
        signupPage.signUp(
            "",  // invalid age
            "StrongPass@123",
            "StrongPass@123",
            "user@gmail.com",
            "user@gmail.com",
            "India",
            "Telangana",
            "Female",
            "XYZ School"
        );
        System.out.println("❌ Sign-Up failed due to empty age.");
    }

    //Invalid Password (Too short)
    @Test(priority = 3)
    public void testInvalidSignupShortPassword() {
        signupPage.openSignupModal();
        signupPage.signUp(
            "18",
            "123",  // too short
            "123",
            "user@gmail.com",
            "user@gmail.com",
            "India",
            "Telangana",
            "Female",
            "XYZ School"
        );
        System.out.println("❌ Sign-Up failed due to weak password.");
    }

    //Password and Confirm Password mismatch
    @Test(priority = 4)
    public void testInvalidSignupPasswordMismatch() {
        signupPage.openSignupModal();
        signupPage.signUp(
            "18",
            "StrongPass@123",
            "WrongPass@123",  // mismatch
            "user@gmail.com",
            "user@gmail.com",
            "India",
            "Telangana",
            "Female",
            "XYZ School"
        );
        System.out.println("❌ Sign-Up failed due to password mismatch.");
    }

    //Invalid Email format
    @Test(priority = 5)
    public void testInvalidSignupBadEmail() {
        signupPage.openSignupModal();
        signupPage.signUp(
            "18",
            "StrongPass@123",
            "StrongPass@123",
            "bademail@",  // invalid email
            "bademail@",
            "India",
            "Telangana",
            "Female",
            "XYZ School"
        );
        System.out.println("❌ Sign-Up failed due to invalid email format.");
    }

    //Email and Confirm Email mismatch
    @Test(priority = 6)
    public void testInvalidSignupEmailMismatch() {
        signupPage.openSignupModal();
        signupPage.signUp(
            "18",
            "StrongPass@123",
            "StrongPass@123",
            "user1@gmail.com",
            "user2@gmail.com",  // mismatch
            "India",
            "Telangana",
            "Female",
            "XYZ School"
        );
        System.out.println("❌ Sign-Up failed due to email mismatch.");
    }

    //Country not selected
    @Test(priority = 7)
    public void testInvalidSignupNoCountry() {
        signupPage.openSignupModal();
        signupPage.signUp(
            "18",
            "StrongPass@123",
            "StrongPass@123",
            "user@gmail.com",
            "user@gmail.com",
            "",  // no country
            "Telangana",
            "Female",
            "XYZ School"
        );
        System.out.println("❌ Sign-Up failed due to missing country.");
    }

    //Gender not selected
    @Test(priority = 8)
    public void testInvalidSignupNoGender() {
        signupPage.openSignupModal();
        signupPage.signUp(
            "18",
            "StrongPass@123",
            "StrongPass@123",
            "user@gmail.com",
            "user@gmail.com",
            "India",
            "Telangana",
            "",  // no gender
            "XYZ School"
        );
        System.out.println("❌ Sign-Up failed due to missing gender.");
    }

    //Institution empty
    @Test(priority = 9)
    public void testInvalidSignupEmptyInstitution() {
        signupPage.openSignupModal();
        signupPage.signUp(
            "18",
            "StrongPass@123",
            "StrongPass@123",
            "user@gmail.com",
            "user@gmail.com",
            "India",
            "Telangana",
            "Female",
            ""  // empty institution
        );
        System.out.println("❌ Sign-Up failed due to missing institution.");
    }

    //Terms not accepted
    @Test(priority = 10)
    public void testInvalidSignupWithoutAcceptingTerms() {
        signupPage.openSignupModal();
        // Manually fill all fields without accepting terms
        signupPage.enterAge("18");
        signupPage.enterPassword("StrongPass@123");
        signupPage.enterConfirmPassword("StrongPass@123");
        signupPage.enterEmail("user@gmail.com");
        signupPage.enterConfirmEmail("user@gmail.com");
        signupPage.selectCountry("India");
        signupPage.selectState("Telangana");
        signupPage.selectGender("Female");
        signupPage.enterInstitutionName("XYZ School");

        // Intentionally skip `signupPage.acceptTerms();`
        signupPage.clickSubmit();

        System.out.println("Sign-Up failed due to not accepting terms.");
    }
}
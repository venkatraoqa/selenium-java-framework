package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import Pages.RegistrationPage;
import utils.RandomData;
import utils.UserData;

public class RegistrationTest extends BaseTest {

    @Test
    public void verifyRegistration() {

        RegistrationPage register =
            new RegistrationPage(driver);

        // Step 1: Navigate to Signup/Login page
        register.clickSignupLogin();

        // Step 2: Generate random email and store for later use
        String email = RandomData.getEmail();
        UserData.email = email;
        System.out.println("Generated Email: " + UserData.email);
        System.out.println("Password: " + UserData.password);

        // Step 3: Enter name and email for signup
        register.enterSignupDetails("Venkat", email);

        // Step 4: Fill complete registration form
        register.completeRegistration();

        // Step 5: Verify account created successfully
        Assert.assertTrue(
            register.isAccountCreated(),
            "Account creation failed!"
        );
        System.out.println("Registration Successful");

        // Step 6: Click Continue to go to Home page
        register.clickContinue();

        // Step 7: Logout so LoginTest can run fresh
        register.clickLogout();

        // Step 8: Verify logout successful - login page should appear
        Assert.assertTrue(
            register.isLogoutSuccessful(),
            "Logout failed - login page did not appear!"
        );
        System.out.println("Logout Successful - Ready for LoginTest");
    }
}
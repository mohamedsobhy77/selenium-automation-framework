package login;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SecureAreaPage;

import static org.testng.Assert.*;
// This class contains a test method that verifies the successful login functionality of the application.
// It extends the BaseTests class, which sets
public class LoginTests extends BaseTests {

    // This method tests the successful login scenario by performing the following steps:
    // 1. It clicks on the "Form Authentication" link on the home page to navigate to the login page.
    // 2. It sets the username and password fields with valid credentials ("tomsmith" and "SuperSecretPassword!").
    // 3. It clicks the login button and captures the resulting SecureAreaPage.
    // 4. It asserts that the success message displayed on the SecureAreaPage contains the expected text "You logged into a secure area!".
    // If the assertion fails, it will display the message "The message is not correct".
    // This test verifies that the login functionality works correctly when valid credentials are provided.
    // The test method is annotated with @Test, which indicates that it is a test case that should be executed by the TestNG framework.

    @Test
    public void testSuccessfulLogin(){

        LoginPage loginPage = homePage.clickFormAuthentication();
        loginPage.setUsername("tomsmith");
        loginPage.setPassword("SuperSecretPassword!");
        SecureAreaPage secureAreaPage =  loginPage.clickLoginButton();
        assertTrue(secureAreaPage.getSuccessMessage().contains("You logged into a secure area!"),
                "The message is not correct");
    }

}

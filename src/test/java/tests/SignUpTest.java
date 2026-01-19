package tests;

import loginproject.base.BaseTest;
import loginproject.pages.LoginPage;
import loginproject.pages.SignUpPage;
import org.testng.annotations.Test;

public class SignUpTest extends BaseTest {

    @Test
    public void signUpAndLogin() {
        String username = "ana.salas18";
        String password = "Password!";

        SignUpPage signUp = new SignUpPage(driver);
        signUp.visitSignUpPage();
        signUp.openSignUpModal();
        signUp.sendUsername(username);
        signUp.sendPassword(password);
        signUp.clickSignUpButton();
        signUp.validateSignAlert("Sign up successful.");
        LoginPage loginpage = new LoginPage(driver);
        loginpage.loginTestFunctionality(username,password);
    }

    @Test
    public void testUserExist(){
        SignUpPage signUp = new SignUpPage(driver);
        signUp.signUser("laura.6", "Test123", "Sign up successful.");
        signUp.signUser("laura.6", "Test123", "This user already exist.");
    }

    @Test
    public void emptyFields(){
        SignUpPage signPage = new SignUpPage(driver);
        signPage.visitSignUpPage();
        signPage.openSignUpModal();
        signPage.sendUsername("");
        signPage.sendPassword("");
        signPage.clickSignUpButton();
        signPage.validateSignAlert("Please fill out Username and Password.");
        signPage.sendUsername("Test");
        signPage.sendPassword("");
        signPage.clickSignUpButton();
        signPage.validateSignAlert("Please fill out Username and Password.");
        signPage.clearUsername();
        signPage.sendUsername("");
        signPage.sendPassword("Pass123");
        signPage.clickSignUpButton();
        signPage.validateSignAlert("Please fill out Username and Password.");
    }
}

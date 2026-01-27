package tests;

import loginproject.base.BaseTest;
import loginproject.pages.LoginPage;
import loginproject.pages.SignUpPage;
import loginproject.utils.UserGenerator;
import org.testng.annotations.Test;

public class SignUpTest extends BaseTest {

    @Test
    public void signUpAndLogin() {
        SignUpPage signUp = new SignUpPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        UserGenerator userData = new UserGenerator();

        String username = userData.userDateFormatter();
        String password = "Password!";

        signUp.visitSignUpPage();
        signUp.openSignUpModal();
        signUp.sendUsername(username);
        signUp.sendPassword(password);
        signUp.clickSignUpButton();
        signUp.validateAndAcceptSignAlert("Sign up successful.");
        loginPage.successfulLoginFunctionality(username,password);
    }

    @Test
    public void testUserExist(){
        SignUpPage signUp = new SignUpPage(driver);
        UserGenerator userData = new UserGenerator();
        String username = userData.userDateFormatter();
        String password = "Test123";

        signUp.signUser(username, password, "Sign up successful.");
        signUp.signUser(username, password, "This user already exist.");
    }

    @Test
    public void UserNameAndPasswordEmpty(){
        SignUpPage signPage = new SignUpPage(driver);
        signPage.signUser("","","Please fill out Username and Password." );
    }

    @Test
    public void UserNameEmpty(){
        SignUpPage signPage = new SignUpPage(driver);
        signPage.signUser("","Test1234","Please fill out Username and Password." );
    }

    @Test
    public void PasswordEmpty(){
        SignUpPage signPage = new SignUpPage(driver);
        UserGenerator userData = new UserGenerator();
        String username = userData.userDateFormatter();
        signPage.signUser(username,"","Please fill out Username and Password." );
    }
}

package tests;


import loginproject.base.BaseTest;
import loginproject.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void test(){
        LoginPage login = new LoginPage(driver);
        login.loginTestFunctionality("test", "password123!"); // Encapsulate method for future Test Cases
        /*login.visitLoginPage();
        login.openLoginModal();
        login.enterUsername("ana");
        login.enterPassword("Password123!");
        login.clickLoginButton();
        login.validateAlert();*/

    }
}


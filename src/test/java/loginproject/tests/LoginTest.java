package loginproject.tests;


import loginproject.base.BaseTest;
import loginproject.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void test(){
        LoginPage login = new LoginPage(driver);
        login.visitLoginPage();  // Encapsular metodo para futuros Test Cases.,
        login.openLoginModal();
        login.enterUsername("ana");
        login.enterPassword("Password123!");
        login.clickLoginButton();
        login.validateAlert();

    }
}


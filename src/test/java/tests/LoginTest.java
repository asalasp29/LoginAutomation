package tests;


import loginproject.base.BaseTest;
import loginproject.pages.LoginPage;
import loginproject.pages.SignUpPage;
import loginproject.utils.UserGenerator;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {


    @Test
    public void testLoginHappyPath(){
        String username = "laura.salas2";
        String password = "TestPassword";
        LoginPage login = new LoginPage(driver);
        login.visitLoginPage();
        login.openLoginModal();
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLoginButton();
        login.verifySuccessfulLogin(username);
    }

   @Test
    public void testUserNoExist(){
        LoginPage login = new LoginPage(driver);
        UserGenerator userData = new UserGenerator();
        String username = userData.userDateFormatter();
        login.loginEdgeScenarios(username,"Password", "User does not exist1234.");
    }

    @Test
    public void testWrongPassword(){
        LoginPage login = new LoginPage(driver);
        SignUpPage sign = new SignUpPage(driver);
        UserGenerator userData = new UserGenerator();
        String username = userData.userDateFormatter();
        sign.signUser(username, "TestPassword","Sign up successful." );
        login.loginEdgeScenarios(username,"123", "Wrong password.");
    }

    @Test
    public void testLogout(){
        LoginPage login = new LoginPage(driver);
        login.successfulLoginFunctionality("laura.salas4", "TestPassword");
        login.verifySuccessfulLogout();
    }

    @Test
    public void UserNameAndPasswordEmpty() {
        LoginPage login = new LoginPage(driver);
        login.loginEdgeScenarios("","","Please fill out Username and Password.");
    }

    @Test
    public void UserNameEmpty() {
        LoginPage login = new LoginPage(driver);
        login.loginEdgeScenarios("","Pass123","Please fill out Username and Password.");
    }

    @Test
    public void PasswordEmpty() {
        LoginPage login = new LoginPage(driver);
        UserGenerator userData = new UserGenerator();
        String username = userData.userDateFormatter();
        login.loginEdgeScenarios(username,"","Please fill out Username and Password.");
    }
}

/*Es mejor crear instancia del Page or Test?
Como ver el valor de un field con selenium? que nos se invoque en el test?
Siento que tengo un tema con los datos, setearlos asi de "quemados"
Como funciona por ejemplo validar el formato de correo o field mayor de edad
me confundi con crear un metodo para validar si los campos son vacios, required fields.
 */
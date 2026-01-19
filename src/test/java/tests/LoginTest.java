package tests;


import loginproject.base.BaseTest;
import loginproject.pages.LoginPage;
import loginproject.pages.SignUpPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(LoginTest.class);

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
        String expectedLocatorMsg = "Welcome " + username;
        Assert.assertEquals(login.successfullLogin(), expectedLocatorMsg);
    }

   @Test
    public void testUserNoExist(){
        LoginPage login = new LoginPage(driver);
        login.loginEdgeScenarios("ana.salas1@gmail.com","Password", "User does not exist.");
    }

    @Test
    public void testWrongPassword(){
        SignUpPage sign = new SignUpPage(driver);
        sign.signUser("laura.salas4", "TestPassword","Sign up successful." );
        LoginPage login = new LoginPage(driver);
        login.loginEdgeScenarios("laura.salas4","123", "Wrong password.");
    }

    @Test
    public void testLogout(){
        LoginPage login = new LoginPage(driver);
        login.loginTestFunctionality("laura.salas4", "TestPassword");
        login.clickLogoutLink();
    }

    @Test
    public void emptyFields(){
        LoginPage login = new LoginPage(driver);
        login.visitLoginPage();
        login.openLoginModal();
        login.enterUsername("");
        login.enterPassword("");
        login.clickLoginButton();
        login.validateAlert("Please fill out Username and Password.");
        login.enterUsername("Test");
        login.enterPassword("");
        login.clickLoginButton();
        login.validateAlert("Please fill out Username and Password.");
        login.clearUsername();
        login.enterUsername("");
        login.enterPassword("Pass123");
        login.clickLoginButton();
        login.validateAlert("Please fill out Username and Password.");
    }
}

/*Es mejor crear instancia del Page or Test?
Como ver el valor de un field con selenium? que nos se invoque en el test?
Siento que tengo un tema con los datos, setearlos asi de "quemados"
Como funciona por ejemplo validar el formato de correo o field mayor de edad
me confundi con crear un metodo para validar si los campos son vacios, required fields.
 */
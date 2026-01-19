package loginproject.pages;

import loginproject.base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage extends BasePage {

    private final By loginLink = By.id("login2");
    private final By userName = By.xpath("//input[@id='loginusername']");
    private final By userPassword = By.cssSelector("#loginpassword");
    private final By loginButton = By.xpath("//button[@onclick='logIn()']");
    private final By loginNameOfUser = By.id("nameofuser");
    private final By logoutLink = By.xpath("//a[@id='logout2']");
    private Alert alert;

    //private final WebElement userName1 = driver.findElement(By.xpath("//input[@id=loginusername]"));
    //@FindBy(css = "button.onclick=logIn()") private  WebElement buttonLogin;

    public LoginPage(WebDriver driver){
        super(driver); // super() -> This calls BasePage Constructor
    }

    public void visitLoginPage(){
        super.visitPage("https://www.demoblaze.com/");
    }
    public void openLoginModal (){
        waitForElementToBeVisible(loginLink);
        clickElement(loginLink);
    }

   public void enterUsername (String username) {
       waitForElementToBeVisible(userName);
       sendTextElement(userName, username);
    }

    public void  clearUsername(){
        waitForElementToBeVisible(userName);
        clearTextElement(userName);
    }

    public void enterPassword(String password){
        waitForElementToBeVisible(userPassword);
        sendTextElement(userPassword,password);
    }

    public void clickLoginButton(){
        clickElement(loginButton);
    }

    public void clickLogoutLink(){
        clickElement(logoutLink);
    }

    public void validateAlert(String expectedMessage) {
        waitForAlertToBeVisible();
        alert = driver.switchTo().alert();
        String actualMessage = alert.getText();
        Assert.assertEquals(actualMessage, expectedMessage);
        acceptAlert();
    }

    public String successfullLogin(){
        waitForElementToBeVisible(loginNameOfUser);
        String actualLocatorMsg= getElementText(loginNameOfUser);
        return actualLocatorMsg;
    }

    public void loginTestFunctionality(String username, String password){
        visitLoginPage();
        openLoginModal();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        String expectedLocatorMsg = "Welcome " + username;
        Assert.assertEquals(successfullLogin(), expectedLocatorMsg);

    }

    public void loginEdgeScenarios(String username, String password, String expectedMessage){
        visitLoginPage();
        openLoginModal();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        validateAlert(expectedMessage);
    }

}

/*
Questions
1 - Why with @FINAL we can't use the 'private constant'
2 - PageFactory.initElements(driver, this); (BasePage or Login Page)?
Amazon Correto??  que es
 */
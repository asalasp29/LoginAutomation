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
        validateLoginPage();
    }

    public void validateLoginPage(){
        waitForElementToBeVisible(loginLink);
        String actualLoginLocator= getElementText(loginLink);
        String expectedLoginLocator = "Log in";
        Assert.assertEquals(actualLoginLocator, expectedLoginLocator, "Error - The actual Locator is: " + actualLoginLocator + " ,but the systems expects: " + expectedLoginLocator);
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

    public void verifySuccessfulLogout(){
        waitForElementToBeVisible(logoutLink);
        clickLogoutLink();
        validateLoginPage();
    }

    public void validateAlert(String expectedMessage) {
        waitForAlertToBeVisible();
        alert = driver.switchTo().alert();
        String actualMessage = alert.getText();
        Assert.assertEquals(actualMessage, expectedMessage,"Error - The actual message is: " + actualMessage + " ,but the systems expects: " + expectedMessage);
    }

    public void validateAndAcceptAlert(String expectedMessage){
        validateAlert(expectedMessage);
        acceptAlert();
    }

    public void validateAndCloseAlert(String expectedMessage){
        validateAlert(expectedMessage);
        dismissAlert();
    }

    public void verifySuccessfulLogin(String username){
        waitForElementToBeVisible(loginNameOfUser);
        String actualLocatorMsg= getElementText(loginNameOfUser);
        String expectedLocatorMsg = "Welcome " + username;
        Assert.assertEquals(actualLocatorMsg, expectedLocatorMsg, "Error - The actual message is: " + actualLocatorMsg + " ,but the systems expects: " + expectedLocatorMsg);
    }

    public void loginHappyPath(String username, String password){
        visitLoginPage();
        openLoginModal();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public void successfulLoginFunctionality(String username, String password){
        loginHappyPath(username, password);
        verifySuccessfulLogin(username);
    }

    public void loginEdgeScenarios(String username, String password, String expectedMessage){
        loginHappyPath(username, password);
        validateAndAcceptAlert(expectedMessage);
    }

}

/*
Questions
1 - Why with @FINAL we can't use the 'private constant'
2 - PageFactory.initElements(driver, this); (BasePage or Login Page)?
Amazon Correto??  que es
 */
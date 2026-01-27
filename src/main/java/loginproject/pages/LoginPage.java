package loginproject.pages;

import loginproject.base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By loginLink = By.id("login2");
    private final By userName = By.xpath("//input[@id='loginusername']");
    private final By userPassword = By.cssSelector("#loginpassword");
    private final By loginButton = By.xpath("//button[@onclick='logIn()']");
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

    public void enterPassword(String password){
        waitForElementToBeVisible(userPassword);
        sendTextElement(userPassword,password);
    }

    public void clickLoginButton(){
        clickElement(loginButton);
    }

    public void validateAlert(){
        waitForAlertToBeVisible();
         driver.switchTo().alert();
    }

    public void loginTestFunctionality(String username, String password){
        visitLoginPage();
        openLoginModal();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        validateAlert();
    }

}

/*
Questions
1 - Why with @FINAL we can't use the 'private constant'
2 - PageFactory.initElements(driver, this); (BasePage or Login Page)?
Amazon Correto??  que es
 */
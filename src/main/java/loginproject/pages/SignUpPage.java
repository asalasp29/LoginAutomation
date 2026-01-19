package loginproject.pages;

import loginproject.base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class SignUpPage extends BasePage {

    private final By signUpLink = By.id("signin2");
    private final By userName = By.xpath("//input[@id='sign-username']");
    private final By password =  By.cssSelector("#sign-password");
    private final By signUpButton = By.cssSelector("[type='button'][onclick='register()']");
    private Alert signAlert;


    public SignUpPage (WebDriver driver){
        super(driver);
    }

    public void visitSignUpPage(){
        super.visitPage("https://www.demoblaze.com/");
    }

    public void openSignUpModal(){
        waitForElementToBeVisible(signUpLink);
        clickElement(signUpLink);
    }

    public void sendUsername(String signUsername){
        waitForElementToBeVisible(userName);
        sendTextElement(userName,signUsername);
    }

    public void clearUsername(){
        waitForElementToBeVisible(userName);
        clearTextElement(userName);
    }

    public void sendPassword(String signPassword){
        waitForElementToBeVisible(password);
        sendTextElement(password,signPassword);
    }

    public void clickSignUpButton(){
        clickElement(signUpButton);
    }

    public void validateSignAlert(String expectedMessage) {
        waitForAlertToBeVisible();
        signAlert = driver.switchTo().alert();
        String actualmessage = signAlert.getText();
        Assert.assertEquals(actualmessage,expectedMessage);
        acceptAlert();
    }

    public void signUser(String username, String password, String expectedMessage){
        SignUpPage signUp = new SignUpPage(driver);
        signUp.visitSignUpPage();
        signUp.openSignUpModal();
        signUp.sendUsername(username);
        signUp.sendPassword(password);
        signUp.clickSignUpButton();
        signUp.validateSignAlert(expectedMessage);
    }

}

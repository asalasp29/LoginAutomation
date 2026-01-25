package loginproject.base;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait  explicitWait;
    protected Alert alert;


    public BasePage (WebDriver driver){
        this.driver = driver;
        //PageFactory.initElements(driver, this);
        this.explicitWait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    protected void visitPage(String url){
        driver.get(url);
    }

    protected WebElement waitForElementToBeVisible(By locator){
        String msg = String.format("Test timed out element visibility: %s", locator.toString());
        return explicitWait.withMessage(msg).until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement waitForElementToBeVisible(By locator, int timeout1){
        String msg = String.format("Test timed out element visibility: %s, Time: %d seconds", locator.toString(), timeout1);
        return (WebElement) (new WebDriverWait(this.driver, Duration.ofSeconds(timeout1))).withMessage(msg).until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected Alert waitForAlertToBeVisible(){
        String msg = String.format("Test timed out Alert visibility");
        return explicitWait.withMessage(msg).until(ExpectedConditions.alertIsPresent());

    }

    protected Alert waitForAlertToBeVisible(int timeout){
        String msg = String.format("Test timed out Alert visibility: Time %d seconds", timeout);
        return (Alert) (new WebDriverWait(this.driver, Duration.ofSeconds(timeout))).withMessage(msg).until(ExpectedConditions.alertIsPresent());
    }

    protected void acceptAlert(){
        waitForAlertToBeVisible().accept();
    }
    protected void dismissAlert(){
        waitForAlertToBeVisible().dismiss();
    }

    protected void clickElement(By locator){
        try {
            waitForElementToBeVisible(locator);
            driver.findElement(locator).click();
        }catch (Exception e){
            Assert.fail(String.format("Element not clickable: %s | Exception message: %s", locator.toString(), e.getMessage()));
        }
    }

    //Assert vs Assertion?

    protected void sendTextElement(By locator, String text){
        try{
            waitForElementToBeVisible(locator);
            driver.findElement(locator).sendKeys(text);
        }catch (Exception e){
            Assert.fail(String.format("Failed to send text %s to %s | Exception: %s", text, locator.toString(), e.getMessage()));
        }
    }

    protected void clearTextElement(By locator){
        try{
            waitForElementToBeVisible(locator);
            driver.findElement(locator).clear();
        }catch (Exception e){
            Assert.fail(String.format("Failed to clear text %s | Exception: %s", locator.toString(), e.getMessage()));
        }
    }

    protected String getElementText(By locator) {
        return driver.findElement(locator).getText();
    }

}


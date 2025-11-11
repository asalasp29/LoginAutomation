package loginproject.base;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait  explicitWait;
    protected Alert alert;


    public BasePage (WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.explicitWait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    protected void visitPage(String url){
        driver.get(url);
    }

    protected WebElement waitForElementToBeVisible(By locator){  //Agregar mensaje que maneje exeception y que reciba parametro de timeout
         return explicitWait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected Alert waitForAlertToBeVisible(){//Agregar mensaje que maneje exeception y que reciba parametro de timeout
        return explicitWait.until(ExpectedConditions.alertIsPresent());
    }

    protected void clickElement(By locator){ //Agregar mensaje que maneje exeception
        waitForElementToBeVisible(locator);
         driver.findElement(locator).click();
    }

    protected void sendTextElement(By locator, String text){ //Agregar mensaje que maneje exeception
        waitForElementToBeVisible(locator);
        driver.findElement(locator).sendKeys(text);
    }

}


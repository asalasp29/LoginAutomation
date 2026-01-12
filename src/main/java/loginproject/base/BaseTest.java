package loginproject.base;

import loginproject.Interface.ChromeDriverImplementation;
import loginproject.Interface.IDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseTest {

    protected IDriverManager driverImplementation;
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp(){
        driverImplementation = new ChromeDriverImplementation();
        driver = driverImplementation.createDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        driverImplementation.quit();
    }
}

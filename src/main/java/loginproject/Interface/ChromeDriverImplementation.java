package loginproject.Interface;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeDriverImplementation implements IDriverManager{

    protected WebDriver driverChrome;

    @Override
    public WebDriver createDriver() {
        driverChrome = new ChromeDriver();
        return driverChrome;
    }

    @Override
    public void quit() {
        driverChrome.quit();
    }
}

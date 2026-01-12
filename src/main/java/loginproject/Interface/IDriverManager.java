package loginproject.Interface;

import org.openqa.selenium.WebDriver;

public interface IDriverManager {
    WebDriver createDriver();
    void quit ();
}

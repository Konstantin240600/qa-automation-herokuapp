package herokuappTests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import static org.example.driver_manager.DriverManager.*;

public class BaseTest {
    protected WebDriver driver;
    @BeforeMethod(alwaysRun = true)
    public void init(){
        createDriver();
        this.driver = getDriver();
    }
    @AfterMethod(alwaysRun = true)
    public void quit(){
        killDriver();
    }
}

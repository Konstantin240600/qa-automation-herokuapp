package herokuappTests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import static org.example.driver_manager.DriverManager.createDriver;
import static org.example.driver_manager.DriverManager.killDriver;

public class BaseTest {
    @BeforeMethod(alwaysRun = true)
    public void init(){
        createDriver();
    }
    @AfterMethod(alwaysRun = true)
    public void quit(){
        killDriver();
    }
}

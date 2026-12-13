package org.example.driver_manager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverManager {
    private static WebDriver driver;
    public static WebDriver createDriver(){
        driver = new ChromeDriver();
        return driver;
    }
    public static WebDriver getDriver() {
        return driver;
    }
    public static void killDriver(){
        driver.quit();

    }
}

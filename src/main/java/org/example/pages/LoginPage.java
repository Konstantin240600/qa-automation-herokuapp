package org.example.pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
@Log4j2
public class LoginPage extends BasePage {
    private final By PAGE_HEADER = By.tagName("h2");
    private final By BUTTON_LOGIN = By.className("radius");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderText() {
        return driver.findElement(PAGE_HEADER).getText();
    }
    public void setUsername (String username){
        log.info("Ввод логина");
        driver.findElement(By.id("username")).sendKeys(username);
    }
    public  void setPassword (String password){
        log.info("Ввод пароля");
        driver.findElement(By.id("password")).sendKeys(password);
    }
    public void buttonLoginClick(){
        log.info("Нажимаем на кнопку логин");
        wait.until(ExpectedConditions.elementToBeClickable(BUTTON_LOGIN)).click();
    }
}

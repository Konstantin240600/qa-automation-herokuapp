package org.example.pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
@Log4j2
public class SecureAreaPage extends BasePage{
    private final By TEXT_SUCCESS_LOGIN = By.id("flash");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    public String getSuccessMessageText() {
        log.info("Получаем текст успешного входа");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(TEXT_SUCCESS_LOGIN)).getText();
    }
    public String getUnsuccessfulMessageText(){
        log.info("Получаем текст о неуспешном входе");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(TEXT_SUCCESS_LOGIN)).getText();
    }
}

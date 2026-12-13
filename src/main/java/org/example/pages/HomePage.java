package org.example.pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
@Log4j2
public class HomePage extends BasePage{
    private final By FORM_AUTHENTICATION_PAGE = By.xpath("//*[@href='/login']");
    private String HomePageHeroKuapp = "https://the-internet.herokuapp.com/";

    public HomePage(WebDriver driver) {
        super(driver);
    }
public void openWebsiteHerokuapp(){
        log.info("Открытие страницы {}",HomePageHeroKuapp);
        driver.get(HomePageHeroKuapp);
}
    public void openFormAuthentication(){
        log.info("Переход на странице на ссылку {}",FORM_AUTHENTICATION_PAGE);
        driver.findElement(FORM_AUTHENTICATION_PAGE).click();
    }
}

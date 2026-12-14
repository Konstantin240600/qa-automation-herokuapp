package herokuappTests;

import dataProviders.LoginDataProvider;
import org.example.driver_manager.DriverManager;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.example.pages.SecureAreaPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FormAuthenticationTest extends BaseTest {
    HomePage homePage;
    LoginPage loginPage;
    SecureAreaPage secureAreaPage;

    //tomsmith
    //SuperSecretPassword!
    @BeforeMethod
    public void initPages() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        secureAreaPage = new SecureAreaPage(driver);
    }

    @Test(testName = "Авторизация пользователя")
    public void loginTest() {
        homePage.openWebsiteHerokuapp();
        homePage.openFormAuthentication();
        Assert.assertEquals(loginPage.getHeaderText(), "Login Page", "Ошибка ожидался заголовок Login Page");
        loginPage.setUsername("tomsmith");
        loginPage.setPassword("SuperSecretPassword!");
        loginPage.buttonLoginClick();
        String textSuccessLoginActual = secureAreaPage.getSuccessMessageText();
        Assert.assertTrue(textSuccessLoginActual.contains("You logged into a secure area!"),
                "Ошибка: несовпадение актуального и ожидаемого текста");
    }

    @Test(testName = "TC-2: Неуспешная авторизация с неверным именем пользователя")
    public void invalidUsernameTest() {
        homePage.openWebsiteHerokuapp();
        homePage.openFormAuthentication();
        loginPage.setUsername("wrongUser");
        loginPage.setPassword("SuperSecretPassword!");
        loginPage.buttonLoginClick();
        String textUnsuccessfulLoginActual = secureAreaPage.getUnsuccessfulMessageText();
        Assert.assertTrue(textUnsuccessfulLoginActual.contains("Your username is invalid!"), "Ошибка: несовпадение актуального и ожидаемого текста");
    }

    @Test(dataProvider = "logindataProvider",dataProviderClass = LoginDataProvider.class)
    public void loginTestwithDataProvider(String username, String password) {
        homePage.openWebsiteHerokuapp();
        homePage.openFormAuthentication();
        Assert.assertEquals(loginPage.getHeaderText(), "Login Page", "Ошибка ожидался заголовок Login Page");
        loginPage.setUsername(username);
        loginPage.setPassword(password);
        loginPage.buttonLoginClick();
        String textSuccessLoginActual = secureAreaPage.getSuccessMessageText();
        Assert.assertTrue(textSuccessLoginActual.contains("You logged into a secure area!"),
                "Ошибка: несовпадение актуального и ожидаемого текста");
    }
}

package dataProviders;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {
    @DataProvider(name = "logindataProvider")
    public static Object[][] dataProvider(){
        return new Object[][]{
                {"tomsmith","SuperSecretPassword!"},
                {"tomsmith","qwerty123"}
        };
    }
}

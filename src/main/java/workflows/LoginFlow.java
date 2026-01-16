package workflows;

import pages.LoginPage;
import org.openqa.selenium.*;

public class LoginFlow {
    private WebDriver driver;
    private LoginPage loginPage;

    public LoginFlow(WebDriver driver) {
        this.driver = driver;
        loginPage = new LoginPage(driver);
    }

    public void loginSuccess(String username, String password) {
        loginPage.openLoginPage();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
//        loginPage.verifyLoginSuccess();
    }

    public void loginFail(String username, String password) {
        loginPage.openLoginPage();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
        loginPage.verifyLoginErrorDisplayed();
    }
}


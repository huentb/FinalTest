package workflows;

import org.openqa.selenium.*;
import pages.HomePage;
import pages.LoginPage;

public class AddToCartFlow {
    private WebDriver driver;
    private HomePage home;
    private LoginPage loginPage;

    public AddToCartFlow(WebDriver driver) {
        this.driver = driver;
        home = new HomePage(driver);
        loginPage = new LoginPage(driver);
    }

    public void addToCartSuccess(String username, String password) {
        loginPage.openLoginPage();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
        home.clickFirstAddButton();
    }

}

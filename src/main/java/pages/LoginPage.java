package pages;

import common.BasePage;
import org.openqa.selenium.*;

public class LoginPage extends BasePage {

    // === Locators ===
    private By txtUsername = By.id("user-name");
    private By txtPassword = By.id("password");
    private By btnLogin = By.id("login-button");
    private By lblErrorMessage = By.xpath("//h3[@data-test='error']");

    // === Constructor ===
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // === Page Actions ===
    public void openLoginPage() {
        openUrl("https://www.saucedemo.com/");
    }

    public void enterUsername(String username) {
        type(txtUsername, username);
    }

    public void enterPassword(String password) {
        type(txtPassword, password);
    }

    public void clickLoginButton() {
        click(btnLogin);
    }

    // === Verify / Asserts ===
    public void verifyLoginErrorDisplayed() {
        if (!isDisplayed(lblErrorMessage)) {
            throw new AssertionError("Expected login error message but not displayed!");
        }
    }

}

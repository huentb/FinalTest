package login;

import common.BaseTest;
import org.openqa.selenium.*;
import org.testng.*;
import org.testng.annotations.*;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginStandardUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Test
    public void testLoginWithLockedOutUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("locked_out_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        Assert.assertTrue(driver.findElement(By.xpath("//h3[@data-test='error']"))
                .getText().trim().equals("Epic sadface: Sorry, this user has been locked out."));
    }

    @Test
    public void testLoginWithProblemUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("problem_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Test
    public void testLoginWhenBlankAllFields() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLoginButton();
        Assert.assertTrue(driver.findElement(By.xpath("//h3[@data-test='error']"))
                .getText().trim().equals("Epic sadface: Username is required"));
    }

    @Test
    public void testLoginWhenBlankUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("");
        loginPage.enterPassword("password");
        loginPage.clickLoginButton();
        Assert.assertTrue(driver.findElement(By.xpath("//h3[@data-test='error']"))
                .getText().trim().equals("Epic sadface: Username is required"));
    }

    @Test
    public void testLoginWhenBlankPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard-user");
        loginPage.enterPassword("");
        loginPage.clickLoginButton();
        Assert.assertTrue(driver.findElement(By.xpath("//h3[@data-test='error']"))
                .getText().trim().equals("Epic sadface: Password is required"));
    }

    @Test
    public void testLoginWithWrongPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard-user");
        loginPage.enterPassword("123456789");
        loginPage.clickLoginButton();
        Assert.assertTrue(driver.findElement(By.xpath("//h3[@data-test='error']"))
                .getText().trim().contains("Username and password do not match"));
    }
}

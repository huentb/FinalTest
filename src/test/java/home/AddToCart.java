package home;

import common.BaseTest;
import common.DriverFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.testng.*;
import org.testng.annotations.*;
import pages.HomePage;
import pages.LoginPage;

public class AddToCart extends BaseTest {

    private HomePage homePage;

    @BeforeMethod
    public void loginBefore() {
        super.setUp();

        LoginPage login = new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLoginButton();

        homePage = new HomePage(driver);
    }

    @Test
    public void testAddToCart() {
        homePage.clickFirstAddButton();
        Assert.assertTrue(driver.findElement(By.xpath("//button[text()='Remove']")).isDisplayed(),
                "Remove button is displayed.");
        Assert.assertEquals(driver.findElement(By.className("shopping_cart_badge")).getText(), "1");

    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}

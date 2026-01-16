package pages;

import common.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class HomePage extends BasePage {

    // === Locators ===
    private By btnAdd = By.xpath("//button[contains(@class,'btn_inventory') and text()='Add to cart']");
    private By btnRemove = By.xpath("//button[text()='Remove']");
    private By sort = By.className("product_sort_container");
    private By cartIcon = By.id("shopping_cart_container");
    private By productImg = By.className("inventory_item_img");
    private By productName = By.className("inventory_item_name ");


    // === Constructor ===
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // === Page Actions ===
    public void clickFirstAddButton() {
        driver.findElements(btnAdd).get(0).click();
    }

    public void clickRemove() {
        click(btnRemove);
    }

    public void clickCartIcon() {
        click(cartIcon);
    }

    public void clickSort() {
        click(sort);
    }

    public void clickProductImg() {
        click(productImg);
    }

    public void clickProductName() {
        click(productName);
    }

    // === Verify / Asserts ===

}
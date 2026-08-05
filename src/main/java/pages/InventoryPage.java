package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtil;

import java.util.List;

public class InventoryPage extends BasePage {

    private WaitUtil wait;

    //Inventory page locators
    private By InventoryPageTitle = By.className("title");
    private By inventoryItems = By.cssSelector("[data-test='inventory-item']");

    public InventoryPage (WebDriver driver) {
        super(driver);
        this.wait = new WaitUtil(driver);
    }

    public String getInventoryPageTitle() {
        return wait.waitForVisibility(InventoryPageTitle).getText();
    }


    public int getInventoryItemCount() {
        return driver.findElements(inventoryItems).size();
    }

    public boolean isUrlCorrect () {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    public boolean isCartIconDisplayed () {
        return driver.findElement(By.className("shopping_cart_link")).isDisplayed();
    }

    public InventoryPage addProductToCart(String productName) {

    }
}

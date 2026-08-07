package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage extends BasePage {

    //Inventory page locators
    private By InventoryPageTitle = By.className("title");
    private By inventoryItems = By.cssSelector("[data-test='inventory-item']");

    public InventoryPage (WebDriver driver) {
        super(driver);
    }

    public String getInventoryPageTitle() {
        return waitUtil.waitForVisibility(InventoryPageTitle).getText();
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
        WebElement addToCartBtn = driver.findElement(
                By.xpath("//div[@class='inventory_item_name ' and text()='" + productName + "']" +
                        "/ancestor::div[@class='inventory_item']" +
                        "//button")
        );

        addToCartBtn.click();
        return this;
    }

    public String getButtonText(String itemName) {
        WebElement button = driver.findElement(
                By.xpath("//div[@data-test='inventory-item-name' and normalize-space()='" + itemName + "']" +
                        "/ancestor::div[@class='inventory_item']" +
                        "//button")
        );

        return button.getText();
    }

    private By itemPriceLocator(String itemName) {
        return By.xpath(
                "//div[@data-test='inventory-item-name' and normalize-space()='" + itemName + "']" +
                        "/ancestor::div[@class='inventory_item']" +
                        "//div[@class='inventory_item_price']");
    }

    public double getItemPrice(String itemName) {
        String priceText = driver.findElement(itemPriceLocator(itemName)).getText();
        return Double.parseDouble(priceText.replace("$", ""));
    }

    public double calculateExpectedTotal(List<String> productNames) {
        double total = 0;

        for (String product : productNames) {
            total += getItemPrice(product);
        }
        return total;
    }

    public String getNumberOnCartIcon() {
        return driver.findElement(cartBage).getText();
    }
}

package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {
    //Page Locators
    private By cartTitle = By.xpath("//span[contains(.,'Cart')]");
    private By cartItems = By.className("cart_item");
    private By continueShoppingButton = By.cssSelector("button[data-test='continue-shopping']");
    private By checkoutButton = By.xpath("(//*[@class='cart_footer']//button)[2]");
    private By qtyLabel = By.className("cart_quantity_label");
    private By descLabel = By.xpath("//div[@id='cart_contents_container']//div[@class='cart_desc_label']");

    // Locator for all product names inside the cart
    private By cartItemNames = By.className("inventory_item_name");

    //Constructor to map the webdriver with this class webdriver
    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage clickOnSocialLinks(String text) {
        driver.findElement(By.xpath("//a[contains(.,'" + text + "')]")).click();
        windowUtil.switchToNewTab();
        return this;
    }

    public CartPage returnToCartPage() {
        windowUtil.closeCurrentTabAndSwitchToMain();
        return this;
    }

    public boolean isUrlContains(String url) {
        return driver.getCurrentUrl().contains(url);
    }

    public boolean isCartEmpty() {
        waitUtil.waitForVisibility(cartTitle);
        List <WebElement> items = driver.findElements(By.className("cart_item"));
        return items.size() == 0 ? true : false;
    }

    /**
     * Extracts all product names currently displayed in the cart in order.
     * @return List of product names in the order they appear on screen.
     */
    public List<String> getCartItemNames() {
        List<WebElement> elements = driver.findElements(cartItemNames);
        List<String> actualItemNames = new ArrayList<>();

        for (WebElement element : elements) {
            actualItemNames.add(element.getText().trim());
        }
        return actualItemNames;
    }

    public CartPage removeItemFromCart(String itemName) {
        WebElement removeButton =
                driver.findElement(By.xpath("//div[@class='inventory_item_name' and " +
                        "text()= '"+itemName+"']/ancestor::div[@class='cart_item']//button"));
        removeButton.click();
        return this;
    }

    public InventoryPage goContinueShopping() {
        driver.findElement(continueShoppingButton).click();
        return new InventoryPage(driver);
    }

    public CheckoutPage goToCheckoutPage() {
        driver.findElement(checkoutButton).click();
        return new CheckoutPage(driver);
    }

    public double calculateCartTotal() {
        List<WebElement> prices = driver.findElements(
                By.className("inventory_item_price"));

        double total = 0;

        for (WebElement price : prices) {
            total += Double.parseDouble(
                    price.getText().replace("$", ""));
        }
        return total;
    }


}

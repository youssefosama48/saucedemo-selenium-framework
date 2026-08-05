package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtil;
import utils.WindowUtil;

import java.util.List;
import java.util.Set;

public class CartPage extends BasePage {
    //Page Locators
    private By cartTitle = By.xpath("//span[contains(.,'Cart')]");
    private By cartItems = By.className("cart_item");
    private By continueShoppingButton = By.cssSelector("button[data-test='continue-shopping']");
    private By checkoutButton = By.xpath("(//*[@class='cart_footer']//button)[2]");
    private By qtyLabel = By.className("cart_quantity_label");
    private By descLabel = By.xpath("//div[@id='cart_contents_container']//div[@class='cart_desc_label']");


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
}

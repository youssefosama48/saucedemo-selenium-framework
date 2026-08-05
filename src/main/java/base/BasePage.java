package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.CartPage;
import utils.WaitUtil;
import utils.WindowUtil;

public class BasePage {

    protected WebDriver driver;
    protected By cartIcon = By.className("shopping_cart_link");
    protected WaitUtil waitUtil;
    protected WindowUtil windowUtil;

    public BasePage (WebDriver driver)
    {
        this.driver = driver ;
        this.waitUtil = new WaitUtil(driver);
        this.windowUtil = new WindowUtil(driver);
    }

    public CartPage openCart() {
        waitUtil.waitForVisibility(cartIcon).click();
        return new CartPage(driver);
    }
}

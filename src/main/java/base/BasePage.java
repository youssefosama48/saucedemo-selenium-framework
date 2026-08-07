package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.CartPage;
import pages.LoginPage;
import utils.JsonReader;
import utils.WaitUtil;
import utils.WindowUtil;

import java.time.Duration;

public class BasePage {
    //Shared Locators across website pages
    protected By cartIcon = By.className("shopping_cart_link");
    protected By cartBage = By.className("shopping_cart_badge");
    protected By menuButton = By.id("react-burger-menu-btn");
    protected By logoutLink = By.id("logout_sidebar_link");

    protected WebDriver driver;
    protected WaitUtil waitUtil;
    protected WindowUtil windowUtil;
    protected JsonReader jsonReader ;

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

    public LoginPage logout() {
        driver.findElement(menuButton).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(logoutLink))
                .click();

        return new LoginPage(driver);
    }
}

package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    //Locators
    private By checkoutTitle = By.className("title");

    public CheckoutPage (WebDriver driver) {
        super(driver);
    }

    public boolean isTitleDisplayed() {
        return driver.findElement(checkoutTitle).isDisplayed();
    }
}

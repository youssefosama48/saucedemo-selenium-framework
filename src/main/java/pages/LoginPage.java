package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.JsonReader;
import utils.WaitUtil;

public class LoginPage extends BasePage {

    //Wait
    private WaitUtil wait;

    //Login page locators
    private By loginPageTitle = By.className("login_logo");
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMsg = By.cssSelector("[data-test=\"error\"]");

    public LoginPage (WebDriver driver) {
        super(driver);
        this.wait = new WaitUtil(driver);
    }

    public LoginPage enterUsername (String username) {
        wait.waitForVisibility(usernameField).sendKeys(username);
        return this;
    }

    public LoginPage enterPassword (String password) {
        wait.waitForVisibility(passwordField).sendKeys(password);
        return this;
    }

    public InventoryPage clickLoginButton () {
        wait.waitForVisibility(loginButton).click();
        return new InventoryPage(driver);
    }

    public  InventoryPage loginWithValidCredentials () {
        enterUsername(new JsonReader("testData").getJsonData("validlogin.username"));
        enterPassword(new JsonReader("testData").getJsonData("validlogin.password"));
        return clickLoginButton();
    }

    public boolean isErrorMessageDisplayed() {
        return wait.waitForVisibility(errorMsg).isDisplayed();
    }

    public String getErrorMsg () {
        return wait.waitForVisibility(errorMsg).getText();
    }
}

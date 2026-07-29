package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.JsonReader;

public class LoginTests extends BaseTest {

    @Test
    public void verifySuccessfulLogin () {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.enterUsername(new JsonReader("testData").getJsonData("validlogin.username"))
                .enterPassword(new JsonReader("testData").getJsonData("validlogin.password"))
                .clickLoginButton();
        Assert.assertTrue(inventoryPage.isUrlCorrect());
    }

    @Test
    public void verifyInvalidLogin () {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(new JsonReader("testData").getJsonData("invalidlogin.username"))
                .enterPassword(new JsonReader("testData").getJsonData("invalidlogin.password"))
                .clickLoginButton();
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
        Assert.assertEquals(loginPage.getErrorMsg(), new JsonReader("testData").getJsonData("errorMsgs.invalidCredentials"));
    }

    @Test
    public void verifyLoginWithEmptyPassword () {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(new JsonReader("testData").getJsonData("validlogin.username"))
                .enterPassword("")
                .clickLoginButton();
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
        Assert.assertEquals(loginPage.getErrorMsg(), new JsonReader("testData").getJsonData("errorMsgs.emptyPassword"));
    }
}

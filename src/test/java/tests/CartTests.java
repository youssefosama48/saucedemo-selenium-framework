package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.CartPage;
import pages.LoginPage;
import utils.JsonReader;
import utils.WaitUtil;

public class CartTests extends BaseTest {

    @Test
    public void verifySocialLinksAreWorking() {
        CartPage cartPage = new LoginPage(driver)
                .loginWithValidCredentials()
                .openCart();

        SoftAssert softAssert = new SoftAssert();
        cartPage.clickOnSocialLinks("Facebook");
        softAssert.assertTrue(cartPage.isUrlContains("facebook"));
        cartPage.returnToCartPage();

        cartPage.clickOnSocialLinks("Twitter");
        softAssert.assertTrue(cartPage.isUrlContains("x.com"));
        cartPage.returnToCartPage();

        cartPage.clickOnSocialLinks("LinkedIn");
        softAssert.assertTrue(cartPage.isUrlContains("linkedin"));
        cartPage.returnToCartPage();

        softAssert.assertAll();
    }

    @Test
    public void verifyCartIsEmpty() {
        CartPage cartPage =
                new LoginPage(driver)
                        .loginWithValidCredentials()
                        .openCart();
        Assert.assertTrue(cartPage.isCartEmpty());
    }


}



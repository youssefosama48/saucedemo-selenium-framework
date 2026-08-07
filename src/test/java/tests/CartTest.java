package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.JsonReader;

import java.util.List;


public class CartTest extends BaseTest {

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


    @Test
    public void verifyDataDrivenCartAddition() {
        // 1. Fetch Data (Test responsibility)
        JsonReader reader = new JsonReader("testData");
        List<String> expectedProducts = reader.getJsonData("$.cartProducts");

        // 2. Iterate and interact (Test orchestrates, Page executes)
        InventoryPage productsPage =
                new LoginPage(driver).loginWithValidCredentials();
        for (String product : expectedProducts) {
            productsPage.addProductToCart(product);
        }

        // 3. Navigate
        CartPage cartPage =
                productsPage.openCart();

        // 4. Assertions will go here
        List<String> actualProducts = cartPage.getCartItemNames();

        // 5. Verify the same 3 items are added, in the exact same order
        Assert.assertEquals(actualProducts, expectedProducts,
                "The products in the cart do not match the expected items or order!");
    }

    @Test
    public void checkRemovingItemFromCart() {
        // 1. Fetch Data (Test responsibility)
        JsonReader reader = new JsonReader("testData");
        List<String> expectedProducts = reader.getJsonData("$.cartProducts");

        // 2. Iterate and interact (Test orchestrates, Page executes)
        InventoryPage productsPage =
                new LoginPage(driver).loginWithValidCredentials();
        for (String product : expectedProducts) {
            productsPage.addProductToCart(product);
        }

        // 3. Navigate
        CartPage cartPage =
                productsPage.openCart();

        InventoryPage inventoryPage =
                cartPage
                        .removeItemFromCart(expectedProducts.get(1))
                        .goContinueShopping();
        Assert.assertEquals(
                inventoryPage.getButtonText(expectedProducts.get(1)), "Add to cart",
                "The item was not removed successfully"
        );

        Assert.assertEquals(
                inventoryPage.getButtonText(expectedProducts.get(0)), "Remove",
                "There is an bug while removing an item from cart"
        );

        Assert.assertEquals(
                inventoryPage.getButtonText(expectedProducts.get(2)), "Remove",
                "There is an bug while removing an item from cart"
        );

    }

    @Test
    public void verifyCartPriceCalculations() {
        // 1. Fetch Data (Test responsibility)
        JsonReader reader = new JsonReader("testData");
        List<String> expectedProducts = reader.getJsonData("$.cartProducts");

        // 2. Iterate and interact (Test orchestrates, Page executes)
        InventoryPage productsPage =
                new LoginPage(driver).loginWithValidCredentials();
        for (String product : expectedProducts) {
            productsPage.addProductToCart(product);
        }

        double actualItemsTotalPrice =
                productsPage.
                        calculateExpectedTotal(expectedProducts);

        // Navigate to cart then calculate the total price
        double expectedCartTotalPrice =
                productsPage
                        .openCart().calculateCartTotal();
        Assert.assertEquals(expectedCartTotalPrice, actualItemsTotalPrice);
    }

    @Test
    public void testCheckingOutWithEmptyCartShouldShowsAnError () {
        CheckoutPage checkoutPage =
                new LoginPage(driver)
                        .loginWithValidCredentials()
                        .openCart()
                        .goToCheckoutPage();
        Assert.assertFalse(checkoutPage.isTitleDisplayed());
    }

    @Test
    public void checkCartStateIsNotChangedAfterLoggingOut () {
        JsonReader reader = new JsonReader("testData");
        List<String> expectedProducts = reader.getJsonData("$.cartProducts");

        InventoryPage inventoryPage =
                new LoginPage(driver)
                        .loginWithValidCredentials()
                        .addProductToCart(expectedProducts.get(1));
        String cartStateBeforeLogout =
                inventoryPage
                        .getNumberOnCartIcon();

        String cartStateAfterLoginAgain =
                inventoryPage
                        .logout()
                        .loginWithValidCredentials()
                        .getNumberOnCartIcon();

        Assert.assertEquals(cartStateAfterLoginAgain, cartStateBeforeLogout, "Wrong Cart Functionality");
    }
}



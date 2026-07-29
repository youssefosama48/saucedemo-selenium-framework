package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.JsonReader;

public class InventoryTests extends BaseTest {

    @Test
    public void verifyInventoryPageElements () {
        InventoryPage inventory = new LoginPage(driver).loginWithValidCredentials(
                new JsonReader("testData").getJsonData("validlogin.username"),
                new JsonReader("testData").getJsonData("validlogin.password")
        );
        Assert.assertTrue(inventory.isUrlCorrect());
        Assert.assertTrue(inventory.isCartIconDisplayed());
        Assert.assertEquals(inventory.getInventoryPageTitle(), new JsonReader("testData").getJsonData("inventoryPage.title"));
        Assert.assertEquals(inventory.getInventoryItemCount(), new JsonReader("testData").getJsonInt("inventoryPage.itemCount"));
    }
}

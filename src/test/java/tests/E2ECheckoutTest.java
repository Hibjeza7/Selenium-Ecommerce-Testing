package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class E2ECheckoutTest extends BaseTest {

    @Test
    public void e2e_purchaseBackpack_shouldCompleteOrder() {
        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce"); // :contentReference[oaicite:4]{index=4}

        InventoryPage inventory = new InventoryPage(driver);
        inventory.waitUntilLoaded();
        inventory.addBackpackToCart();
        Assert.assertEquals(inventory.getCartCount(), 1);

        inventory.openCart();

        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.hasItems());
        cart.checkout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.fillInfo("Hiba", "QA", "12345");
        checkout.finish();

        Assert.assertTrue(checkout.getCompleteHeader().toUpperCase().contains("THANK YOU"));
    }
}

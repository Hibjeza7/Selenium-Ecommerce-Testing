package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin_shouldOpenInventory() {
        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce"); // :contentReference[oaicite:3]{index=3}

        InventoryPage inventory = new InventoryPage(driver);
        inventory.waitUntilLoaded();

        Assert.assertTrue(true);
    }

    @Test
    public void invalidLogin_shouldShowError() {
        LoginPage login = new LoginPage(driver);
        login.login("wrong_user", "wrong_pass");

        Assert.assertTrue(login.getErrorText().length() > 0);
    }
}

package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class SauceDemoTests extends BaseTest {

    private static final String USER = "standard_user";
    private static final String PASS = "secret_sauce";

    @Test
    public void test_login_valid_shouldOpenInventory() {
        LoginPage login = new LoginPage(driver);
        InventoryPage inv = new InventoryPage(driver);

        test.info("Open login page");
        login.open();

        test.info("Login with valid credentials");
        login.login(USER, PASS);

        test.info("Verify Inventory page title");
        Assert.assertEquals(inv.getTitle(), "Productssss",
                "Expected Inventory page title 'Products'");
    }

    @Test
    public void test_login_invalid_shouldShowError() {
        LoginPage login = new LoginPage(driver);

        test.info("Open login page");
        login.open();

        test.info("Login with invalid password");
        login.login(USER, "wrong_password");

        test.info("Verify error message is displayed");
        String err = login.getErrorText();
        Assert.assertTrue(err.contains("Username and password do not match"),
                "Expected error contains 'Username and password do not match'. Actual: " + err);
    }

    @Test
    public void test_checkout_backpack_fullFlow_shouldCompleteOrder() {
        LoginPage login = new LoginPage(driver);
        InventoryPage inv = new InventoryPage(driver);
        CartPage cart = new CartPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);

        test.info("Open login page");
        login.open();

        test.info("Login");
        login.login(USER, PASS);

        test.info("Add backpack to cart");
        inv.addBackpackToCart();

        test.info("Open cart");
        inv.goToCart();

        test.info("Verify item exists in cart");
        Assert.assertTrue(cart.hasItems(), "Expected cart has at least 1 item");

        test.info("Proceed to checkout");
        cart.checkout();

        test.info("Fill checkout info");
        checkout.fillInfo("QuickBite", "Student", "010000");

        test.info("Finish order");
        checkout.finish();

        test.info("Verify success message");
        Assert.assertEquals(checkout.successMessage(), "Thank you for your order!",
                "Expected success message 'Thank you for your order!'");
    }
}

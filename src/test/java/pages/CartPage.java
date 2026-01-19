package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private final WebDriver driver;
    private final By checkoutBtn = By.id("checkout");
    private final By cartItem = By.cssSelector(".cart_item");

    public CartPage(WebDriver driver) { this.driver = driver; }

    public boolean hasItems() { return !driver.findElements(cartItem).isEmpty(); }

    public void checkout() { driver.findElement(checkoutBtn).click(); }
}

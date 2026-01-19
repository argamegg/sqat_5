package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private final WebDriver driver;

    private final By title = By.cssSelector(".title");
    private final By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartLink = By.cssSelector(".shopping_cart_link");
    private final By menuBtn = By.id("react-burger-menu-btn");
    private final By logout = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) { this.driver = driver; }

    public String getTitle() { return driver.findElement(title).getText(); }

    public void addBackpackToCart() { driver.findElement(addBackpack).click(); }

    public void goToCart() { driver.findElement(cartLink).click(); }

    public void logout() {
        driver.findElement(menuBtn).click();
        driver.findElement(logout).click();
    }
}

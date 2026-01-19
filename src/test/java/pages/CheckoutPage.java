package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    private final WebDriver driver;

    private final By firstName = By.id("first-name");
    private final By lastName  = By.id("last-name");
    private final By zip       = By.id("postal-code");
    private final By contBtn   = By.id("continue");
    private final By finishBtn = By.id("finish");
    private final By success   = By.cssSelector(".complete-header");

    public CheckoutPage(WebDriver driver) { this.driver = driver; }

    public void fillInfo(String fn, String ln, String z) {
        driver.findElement(firstName).sendKeys(fn);
        driver.findElement(lastName).sendKeys(ln);
        driver.findElement(zip).sendKeys(z);
        driver.findElement(contBtn).click();
    }

    public void finish() { driver.findElement(finishBtn).click(); }

    public String successMessage() { return driver.findElement(success).getText(); }
}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.BasePage;

public class InventoryPage extends BasePage {
    private By pageHeader = By.cssSelector("[data-test='title']");
    private By addToCartBtn = By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']");
    private By cartBadge = By.cssSelector(".shopping_cart_badge");
    private By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private By checkoutBtn = By.cssSelector("[data-test='shopping-cart-complete-header']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getPageHeader() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader));
        return driver.findElement(pageHeader).getText();
    }

    public void addBackpackToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        driver.findElement(addToCartBtn).click();
    }

    public String getCartBadgeCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
        return driver.findElement(cartBadge).getText();
    }

    public void clickCartIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(cartBadge));
        driver.findElement(cartBadge).click();
    }
}

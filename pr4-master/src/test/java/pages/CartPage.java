package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.BasePage;

public class CartPage extends BasePage {
    private By checkoutBtn = By.cssSelector("[data-test='checkout']");
    private By itemName = By.cssSelector("[data-test='inventory-item-name']");
    private By itemPrice = By.cssSelector("[data-test='inventory-item-price']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn));
        driver.findElement(checkoutBtn).click();
    }

    public String getItemName() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(itemName));
        return driver.findElement(itemName).getText();
    }

    public String getItemPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(itemPrice));
        return driver.findElement(itemPrice).getText();
    }
}

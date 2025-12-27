package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.BasePage;

public class CheckoutPage extends BasePage {
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueBtn = By.id("continue");
    private By finishBtn = By.id("finish");
    private By completeHeader = By.cssSelector("[data-test='complete-header']");
    private By orderCompleteMsg = By.cssSelector(".complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void enterFirstName(String first) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
        driver.findElement(firstName).sendKeys(first);
    }

    public void enterLastName(String last) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName));
        driver.findElement(lastName).sendKeys(last);
    }

    public void enterPostalCode(String code) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode));
        driver.findElement(postalCode).sendKeys(code);
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
        driver.findElement(continueBtn).click();
    }

    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishBtn));
        driver.findElement(finishBtn).click();
    }

    public String getOrderCompleteMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderCompleteMsg));
        return driver.findElement(orderCompleteMsg).getText();
    }

    public void fillCheckoutForm(String first, String last, String code) {
        enterFirstName(first);
        enterLastName(last);
        enterPostalCode(code);
    }
}

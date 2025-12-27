package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class SaucedemoTests {
    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        // Run in guest/incognito mode and suppress password manager dialogs
        options.addArguments("--guest");
        options.addArguments("--incognito");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");
        options.addArguments("--no-default-browser-check");
        options.addArguments("--disable-features=PasswordImport,AutofillServerCommunication");
        options.setExperimentalOption("prefs", java.util.Map.of(
            "credentials_enable_service", false,
            "profile.password_manager_enabled", false
        ));

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testPositiveLogin() {
        loginPage.login("standard_user", "secret_sauce");
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/inventory.html"), 
            "Expected: URL contains /inventory.html, but got: " + currentUrl);
        
        String headerText = inventoryPage.getPageHeader();
        Assert.assertEquals(headerText, "Products", 
            "Expected: Products, but got: " + headerText);
    }

    @Test
    public void testNegativeLogin() {
        loginPage.login("locked_out_user", "secret_sauce");
        
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Sorry, this user has been locked out"), 
            "Expected: Error message contains 'Sorry, this user has been locked out', but got: " + errorMessage);
    }

    @Test
    public void testAddToCart() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addBackpackToCart();
        
        String cartBadgeCount = inventoryPage.getCartBadgeCount();
        Assert.assertEquals(cartBadgeCount, "1", 
            "Expected: 1, but got: " + cartBadgeCount);
        
        inventoryPage.clickCartIcon();
        
        String itemName = cartPage.getItemName();
        Assert.assertEquals(itemName, "Sauce Labs Backpack", 
            "Expected: Sauce Labs Backpack, but got: " + itemName);
        
        String itemPrice = cartPage.getItemPrice();
        Assert.assertEquals(itemPrice, "$29.99", 
            "Expected: $29.99, but got: " + itemPrice);
    }

    @Test
    public void testCompleteOrder() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addBackpackToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutForm("John", "Doe", "12345");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();
        
        String completeMessage = checkoutPage.getOrderCompleteMessage();
        Assert.assertEquals(completeMessage, "Thank you for your order!", 
            "Expected: Thank you for your order!, but got: " + completeMessage);
    }
}

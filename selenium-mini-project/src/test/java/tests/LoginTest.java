package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

// A small, beginner-friendly test suite for saucedemo.com's login page.
// It covers 3 common scenarios: valid login, invalid login, and a locked-out user.
public class LoginTest {

    WebDriver driver;
    LoginPage loginPage;

    // Runs before every single @Test method: opens a fresh browser each time
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void validLoginShouldGoToProductsPage() {
        loginPage.loginAs("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Expected to land on the products page after valid login");
        Assert.assertEquals(productsPage.getPageTitle(), "Products");
    }

    @Test(priority = 2)
    public void invalidPasswordShouldShowError() {
        loginPage.loginAs("standard_user", "wrong_password");

        String actualError = loginPage.getErrorMessage();

        Assert.assertTrue(actualError.contains("Username and password do not match"),
                "Expected an error message for invalid credentials");
    }

    @Test(priority = 3)
    public void lockedOutUserShouldShowError() {
        loginPage.loginAs("locked_out_user", "secret_sauce");

        String actualError = loginPage.getErrorMessage();

        Assert.assertTrue(actualError.contains("Sorry, this user has been locked out"),
                "Expected a locked-out error message");
    }

    // Runs after every single @Test method: closes the browser
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}

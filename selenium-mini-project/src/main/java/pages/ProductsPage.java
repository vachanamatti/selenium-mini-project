package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// Represents the Products page (inventory.html) that appears after a
// successful login. We just need to confirm we landed here correctly.
public class ProductsPage {

    WebDriver driver;

    By pageTitle = By.className("title");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        WebElement title = driver.findElement(pageTitle);
        return title.getText();
    }

    public boolean isProductsPageDisplayed() {
        return driver.getCurrentUrl().contains("inventory.html");
    }
}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// This class represents the Login Page of saucedemo.com
// Every element and action on this page lives here (Page Object Model),
// so our test class stays clean and just reads like plain English.
public class LoginPage {

    WebDriver driver;

    // Locators for the elements on the login page
    By usernameField = By.id("user-name");
    By passwordField = By.id("password");
    By loginButton = By.id("login-button");
    By errorMessage = By.cssSelector("[data-test='error']");

    // Constructor: every page object receives the driver from the test
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        WebElement usernameBox = driver.findElement(usernameField);
        usernameBox.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passwordBox = driver.findElement(passwordField);
        passwordBox.sendKeys(password);
    }

    public void clickLogin() {
        WebElement loginBtn = driver.findElement(loginButton);
        loginBtn.click();
    }

    // Convenience method that does all 3 steps in one call
    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        WebElement error = driver.findElement(errorMessage);
        return error.getText();
    }
}

package tests;





import base.BaseTest;
import pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import org.testng.Assert;

public class LoginTest extends BaseTest {

    public boolean isLoginErrorDisplayed() {
        try {
            // Try to find error message element or check if still on login page
            return driver.getPageSource().toLowerCase().contains("could not be verified")
                || driver.getCurrentUrl().contains("login")
                || driver.findElements(By.linkText("Log Out")).isEmpty();
        } catch (NoSuchElementException e) {
            return true;
        }
    }

    @Test(priority = 1)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");
        Assert.assertTrue(driver.getPageSource().contains("Accounts Overview"),
                "❌ Login failed with valid credentials");
    }

    
    @Test(priority = 2)
    public void testEmptyUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "demo");
        Assert.assertTrue(isLoginErrorDisplayed(),
                "❌ Error message not shown for empty username");
    }

    @Test(priority = 3)
    public void testEmptyPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "");
        Assert.assertTrue(isLoginErrorDisplayed(),
                "❌ Error message not shown for empty password");
    }

    @Test(priority = 4)
    public void testEmptyUsernameAndPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");
        Assert.assertTrue(isLoginErrorDisplayed(),
                "❌ Error message not shown for empty credentials");
    }
}
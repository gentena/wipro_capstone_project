package tests;





import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

import java.time.Duration;
import java.util.List;

public class FundTransferTest extends BaseTest {

    @Test
    public void fundTransferTest() {
        test = extent.createTest("Fund Transfer Test");

        // Step 1: Login
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        // Step 2: Navigate to Transfer Funds page using fresh locator
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Transfer Funds"))).click();

        // Step 3: Wait for dropdowns and amount field
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("fromAccountId")));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("toAccountId")));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("amount")));

        // Step 4: Re-locate dropdowns AFTER wait to avoid stale reference
        Select fromDropdown = new Select(driver.findElement(By.id("fromAccountId")));
        Select toDropdown = new Select(driver.findElement(By.id("toAccountId")));

        // Step 5: Ensure dropdowns have enough options
        List<WebElement> fromOptions = fromDropdown.getOptions();
        List<WebElement> toOptions = toDropdown.getOptions();

        Assert.assertTrue(fromOptions.size() > 0, "From Account dropdown is empty");
        Assert.assertTrue(toOptions.size() > 1, "To Account dropdown must have at least 2 options");

        // Step 6: Select accounts
        fromDropdown.selectByIndex(0);
        toDropdown.selectByIndex(1); // Ensure different account

        // Step 7: Enter amount and submit
        driver.findElement(By.id("amount")).sendKeys("100");
        driver.findElement(By.xpath("//input[@value='Transfer']")).click();

        // Step 8: Wait for confirmation message
        WebElement confirmationMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[contains(text(),'Transfer Complete')]")
        ));

        // Step 9: Validate confirmation
        Assert.assertTrue(confirmationMessage.isDisplayed(), "Transfer confirmation not found");
    }
}
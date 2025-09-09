package tests;






import base.BaseTest;
import pages.LoginPage;
import pages.FundTransferPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class TransactionTest extends BaseTest {

    @Test
    public void validateTransactionHistory() {
        test = extent.createTest("Transaction History Validation");

        // Step 1: Login
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        // Step 2: Perform Fund Transfer
        FundTransferPage transfer = new FundTransferPage(driver);
        String transferAmount = "10000"; // Make sure this matches the actual transfer
        transfer.transferFunds(transferAmount);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Step 3: Navigate to Accounts Overview
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Accounts Overview"))).click();

        // Step 4: Click first account number
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//table[@id='accountTable']//a"))).click();

        // Step 5: Wait for transaction table to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("transactionTable")));

        // Step 6: Re-locate amount cells after DOM stabilizes
        By amountCellLocator = By.xpath("//table[@id='transactionTable']//tr/td[3]");
        List<WebElement> amountCells = safeFindElements(amountCellLocator);

        boolean isRecorded = false;
        for (WebElement cell : amountCells) {
            String rawText = cell.getText().trim();
            String normalized = rawText.replaceAll("[^0-9]", ""); // Remove ₹, commas, decimals
            System.out.println("Found amount cell: " + rawText + " → normalized: " + normalized);
            if (normalized.equals(transferAmount)) {
                isRecorded = true;
                break;
            }
        }

        Assert.assertTrue(isRecorded, "Transaction amount '" + transferAmount + "' not found in history");
    }

    // 🔁 Retry logic for stale elements
    private List<WebElement> safeFindElements(By locator) {
        int attempts = 0;
        while (attempts < 2) {
            try {
                return driver.findElements(locator);
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("Retrying due to stale element...");
                attempts++;
            }
        }
        throw new RuntimeException("Failed to locate elements after retries");
    }
}
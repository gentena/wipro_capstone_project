package tests;




import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

import pages.LoanApprovalpage;
import utils.ExcelUtil;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoanApprovalTest extends BaseTest {

    String filePath = "C:\\Users\\srava\\Documents\\data.xlsx"; // ✅ Removed extra quotes
    String sheetName = "Sheet1";

    @Test
    public void loanTestsFromExcel() {
        List<String[]> testData = ExcelUtil.readExcelData(filePath, sheetName);

        if (testData == null || testData.isEmpty()) {
            Assert.fail("❌ No test data found in Excel. Check file path or sheet name.");
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        for (int i = 0; i < testData.size(); i++) {
            String[] row = testData.get(i);
            String amount = row[0];
            String downPayment = row[1];
            String accountId = row[2];
            String expectedResult = row[3].toLowerCase();

            System.out.println("🔍 Running test with: Amount = " + amount + ", DownPayment = " + downPayment + ", AccountID = " + accountId);

            // Login
            LoginPage login = new LoginPage(driver);
            login.login("john", "demo");

            // Navigate to Request Loan
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Request Loan"))).click();

            // Apply for Loan
            LoanApprovalpage loanPage = new LoanApprovalpage(driver);
            loanPage.applyForLoan(amount, downPayment, accountId);

            // Wait for result panel
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("rightPanel")));

            String resultMessage = loanPage.getLoanResultMessage();
            System.out.println("📄 Loan Result Message: " + resultMessage);

            if (expectedResult.contains("approved")) {
                Assert.assertTrue(loanPage.isLoanApproved(), "❌ Expected: Loan Approved");
            } else if (expectedResult.contains("rejected")) {
                Assert.assertTrue(loanPage.isLoanRejected(), "❌ Expected: Loan Rejected");
            }

            // Optional: Logout before next iteration
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Log Out"))).click();
        }
    }
}
package pages;





import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoanApprovalpage {

    private WebDriver driver;

    // Locators
    private By loanAmount = By.id("amount");
    private By downPayment = By.id("downPayment");
    private By fromAccount = By.id("fromAccountId");
    private By applyNowBtn = By.xpath("//input[@value='Apply Now']");
    private By rightPanel = By.id("rightPanel");

    // Constructor
    public LoanApprovalpage(WebDriver driver) {
        this.driver = driver;
    }

    // Action: Apply for loan
    public void applyForLoan(String amount, String downPay, String accountId) {
        driver.findElement(loanAmount).clear();
        driver.findElement(loanAmount).sendKeys(amount);

        driver.findElement(downPayment).clear();
        driver.findElement(downPayment).sendKeys(downPay);

        driver.findElement(fromAccount).sendKeys(accountId);
        driver.findElement(applyNowBtn).click();
    }

    // Check if loan is approved
    public boolean isLoanApproved() {
        return driver.getPageSource().toLowerCase().contains("congratulations");
    }

    // Check if loan is rejected
    public boolean isLoanRejected() {
        String panelText = driver.findElement(rightPanel).getText().toLowerCase();
        return panelText.contains("we cannot grant a loan") ||
               panelText.contains("not have sufficient funds") ||
               panelText.contains("loan application has been declined") ||
               panelText.contains("please enter a valid") ||
               panelText.contains("loan application failed") ||
               panelText.contains("apply for a loan"); // still on form
    }

    // Optional: Get full result message
    public String getLoanResultMessage() {
        return driver.findElement(rightPanel).getText().trim();
    }
}
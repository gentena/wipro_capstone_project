package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class LoanPage {
    WebDriver driver;

    @FindBy(linkText = "Request Loan") WebElement requestLoanLink;
    @FindBy(id = "amount") WebElement loanAmount;
    @FindBy(id = "downPayment") WebElement downPayment;
    @FindBy(id = "fromAccountId") WebElement accountDropdown;
    @FindBy(xpath = "//input[@value='Apply Now']") WebElement applyBtn;

    public LoanPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void applyForLoan(String amount, String down) {
        requestLoanLink.click();
        loanAmount.sendKeys(amount);
        downPayment.sendKeys(down);
        new Select(accountDropdown).selectByIndex(0);
        applyBtn.click();
    }

	public void applyForLoan(String amount, String downPayment2, String accountId) {
		// TODO Auto-generated method stub
		
	}

	public boolean isLoanApproved() {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean isLoanRejected() {
		// TODO Auto-generated method stub
		return false;
	}
}

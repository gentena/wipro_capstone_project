package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class FundTransferPage {
	
    WebDriver driver;

    @FindBy(linkText = "Transfer Funds") WebElement transferLink;
    @FindBy(id = "amount") WebElement amount;
    @FindBy(id = "fromAccountId") WebElement fromAccount;
    @FindBy(id = "toAccountId") WebElement toAccount;
    @FindBy(xpath = "//input[@value='Transfer']") WebElement transferBtn;

    public FundTransferPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void transferFunds(String amt) {
        transferLink.click();
        amount.sendKeys(amt);
        new Select(fromAccount).selectByIndex(0);
        new Select(toAccount).selectByIndex(1);
        transferBtn.click();
    }
    
    }

	
	
		
	


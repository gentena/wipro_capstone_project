package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

import java.util.List;

public class TransactionPage {
    WebDriver driver;

    public TransactionPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openTransactionHistory() {
        driver.findElement(By.linkText("Accounts Overview")).click();

        List<WebElement> accountLinks = driver.findElements(By.xpath("//table[@id='accountTable']//a"));
        if (accountLinks.isEmpty()) {
        	
            throw new RuntimeException("No account links found");
        }

        accountLinks.get(0).click(); // open first account
        driver.findElement(By.linkText("Transactions")).click();
        driver.findElement(By.linkText("Transactions")); // Exact match
     // or
     driver.findElement(By.partialLinkText("Trans")); // Partial match

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("transactionTable")));
    }

    public boolean isTransactionRecorded(String amount) {
        WebElement transactionTable = driver.findElement(By.id("transactionTable"));
        String tableText = transactionTable.getText();
        System.out.println("Transaction Table:\n" + tableText);

        return tableText.contains(amount) || tableText.contains(amount + ".00");
        
            
            }
        }
        
    

package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoanPage;
import pages.LoginPage;

public class LoanTest extends BaseTest {
	
    @Test
    
    public void loanApplicationTest() {
        test = extent.createTest("Loan Application Test");
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        LoanPage loan = new LoanPage(driver);
        loan.applyForLoan("5000", "500");

        Assert.assertTrue(driver.getPageSource().contains("Loan Request Processed"));
    }
}
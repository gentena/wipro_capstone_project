package utils;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;

public class ElementHelper {
    WebDriver driver;

    public ElementHelper(WebDriver driver) {
        this.driver = driver;
    }

    public void safeClick(By locator) {
        int attempts = 0;
        while (attempts < 2) {
            try {
                WebElement element = driver.findElement(locator);
                element.click();
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("Stale element encountered. Retrying...");
                attempts++;
            }
        }
    }
}





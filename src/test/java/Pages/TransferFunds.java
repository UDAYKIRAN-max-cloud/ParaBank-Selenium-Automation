package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class TransferFunds {

    WebDriver driver;
    WebDriverWait wait;

    public TransferFunds(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    By transferLink = By.linkText("Transfer Funds");
    By amount = By.id("amount");
    By fromAccount = By.id("fromAccountId");
    By toAccount = By.id("toAccountId");
    By transferBtn = By.xpath("//input[@value='Transfer']");
    By successMsg = By.xpath("//h1[text()='Transfer Complete!']");

    public void transferMoney(String value) {

        // Click Transfer Funds
        wait.until(ExpectedConditions.elementToBeClickable(transferLink)).click();

        // Enter amount
        wait.until(ExpectedConditions.visibilityOfElementLocated(amount))
                .sendKeys(value);
        wait.until(driver ->
                new Select(driver.findElement(toAccount)).getOptions().size() > 1
        );
        new Select(driver.findElement(fromAccount)).selectByIndex(0);
        new Select(driver.findElement(toAccount)).selectByIndex(1);

        // Click Transfer button
        driver.findElement(transferBtn).click();

        // Verify success
        wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg));
        Assert.assertTrue(
                driver.findElement(successMsg).isDisplayed(),
                "Transfer failed!"
        );
    }
}
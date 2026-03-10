package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class OpenSecondAccountPage {

    WebDriver driver;
    WebDriverWait wait;

    public OpenSecondAccountPage(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }

    By openAccountLink = By.linkText("Open New Account");
    By accountType = By.id("type");
    By fromAccount = By.id("fromAccountId");
    By openBtn = By.xpath("//input[@value='Open New Account']");
    By successMessage = By.xpath("//h1[contains(text(),'Account Opened!')]");

    public void openSavingsAccount(){

        // Click Open New Account
        wait.until(ExpectedConditions.elementToBeClickable(openAccountLink)).click();

        // Wait for dropdown
        wait.until(ExpectedConditions.visibilityOfElementLocated(accountType));

        // Select account type
        Select typeDropdown = new Select(driver.findElement(accountType));
        typeDropdown.selectByVisibleText("SAVINGS");

        // Select source account
        Select fromAccDropdown = new Select(driver.findElement(fromAccount));
        fromAccDropdown.selectByIndex(0);

        // Click Open Account
        wait.until(ExpectedConditions.elementToBeClickable(openBtn)).click();

        // Validate success
        wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
        Assert.assertTrue(driver.findElement(successMessage).isDisplayed(),
                "Second account was not created!");
    }
}
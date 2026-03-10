package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {

    public WebDriver driver;
    public WebDriverWait wait;

    public RegisterPage(WebDriver driver,WebDriverWait wait) {
        this.driver = driver;
        this.wait=wait;
    }

    By registerLink = By.linkText("Register");
    By firstName = By.id("customer.firstName");
    By lastName = By.id("customer.lastName");
    By street = By.id("customer.address.street");
    By city = By.id("customer.address.city");
    By state = By.id("customer.address.state");
    By zip = By.id("customer.address.zipCode");
    By phone = By.id("customer.phoneNumber");
    By ssn = By.id("customer.ssn");
    By usernameField = By.id("customer.username");
    By passwordField = By.id("customer.password");
    By repeatPassword = By.id("repeatedPassword");
    By registerBtn = By.xpath("//input[@value='Register']");
    public void clickRegister() {
        driver.findElement(registerLink).click();
    }

    public void registerUser(String username, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
        driver.findElement(firstName).sendKeys("UdayKiran");
        driver.findElement(lastName).sendKeys("Medida");
        driver.findElement(street).sendKeys("Bobbili");
        driver.findElement(city).sendKeys("Vizianagaram");
        driver.findElement(state).sendKeys("AndhraPradesh");
        driver.findElement(zip).sendKeys("535573");
        driver.findElement(phone).sendKeys("7981025190");
        driver.findElement(ssn).sendKeys("12345");

        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(repeatPassword).sendKeys(password);
        driver.findElement(registerBtn).click();
    }
}
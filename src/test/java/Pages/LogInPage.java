package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogInPage {
    WebDriver driver;
    WebDriverWait wait;


    public LogInPage(WebDriver driver,WebDriverWait wait){

        this.driver=driver;
        this.wait=wait;
    }

    By username=By.name("username");
    By password=By.name("password");
    By loginButton=By.xpath("//input[@value='Log In']");
    By LogoutLink=By.linkText("Log Out");

    public void setLoginButton(String user,String passWord){
        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(user);
        driver.findElement(password).sendKeys(passWord);
        driver.findElement(loginButton).click();

    }
    public void LogOutButton(){
        wait.until(ExpectedConditions.elementToBeClickable(LogoutLink)).click();
    }


}

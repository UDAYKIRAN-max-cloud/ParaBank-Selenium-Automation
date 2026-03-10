package Test;
import Base.BaseTest;
import Pages.LogInPage;
import Pages.OpenSecondAccountPage;
import Pages.RegisterPage;
import Pages.TransferFunds;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ParaBankTest extends BaseTest {

    String username;
    String passWord = "Test@123";

    LogInPage logInPage;
    RegisterPage registerPage;
    OpenSecondAccountPage openSecondAccountPage;
    TransferFunds transferFunds;

    @BeforeClass
    public void SetupTest() {
        SetUp();
        registerPage = new RegisterPage(driver, wait);
        logInPage = new LogInPage(driver, wait);
        openSecondAccountPage = new OpenSecondAccountPage(driver, wait);
        transferFunds = new TransferFunds(driver, wait);
    }

    @Test
    public void EndToEndTest() {
        username = "uday" + System.currentTimeMillis();

        // Step 1: Register (auto login happens here)
        registerPage.clickRegister();
        registerPage.registerUser(username, passWord);

        logInPage.LogOutButton();
        logInPage.setLoginButton(username,passWord);
        // Step 2: Open second account
        openSecondAccountPage.openSavingsAccount();

        // Step 3: Transfer funds
        transferFunds.transferMoney("100");
        // Step 4: Logout

    }

    @AfterClass
    public void closeBrowser() {
        driver.quit();
    }
}
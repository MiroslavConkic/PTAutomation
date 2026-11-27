package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoggedInPage;
import Pages.LoginPage;
import Pages.PracticePage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LogInTest extends BaseTest {

    String validUsername = "student";
    String validPassword = "Password123";

    @BeforeMethod
    public void PageSetUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://practicetestautomation.com/");

        homePage = new HomePage();
        practicePage = new PracticePage();
        loginPage = new LoginPage();
        loggedInPage = new LoggedInPage();

        homePage.clickOnPracticeLink();
        practicePage.clickOnLoginTestLink();
    }

    @Test(priority=1)
    public void userCanLogIn(){
        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnSubmitButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://practicetestautomation.com/logged-in-successfully/");
        Assert.assertEquals(loggedInPage.loggedInMessage.getText(), "Logged In Successfully");
        Assert.assertTrue(loggedInPage.logOutButton.isDisplayed());
    }

    @AfterMethod
    public void afterMethod(){

    }
}

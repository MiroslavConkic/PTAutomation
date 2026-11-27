package Base;

import Pages.HomePage;
import Pages.LoggedInPage;
import Pages.LoginPage;
import Pages.PracticePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    public static WebDriver driver;
    public HomePage homePage;
    public PracticePage practicePage;
    public LoginPage loginPage;
    public LoggedInPage loggedInPage;

    @BeforeClass
    public void setUp(){
        //WebDriverManager.chromedriver().setup();
    }

    @AfterClass
    public void afterClass(){

    }
}

package BaseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseClass {

   public WebDriver driver;

    @BeforeMethod

    public void setUp()
    {
        driver=new ChromeDriver();
        driver.get("https://www.leafground.com/dashboard.xhtml");
       // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown()
    {

        driver.quit();
    }
}

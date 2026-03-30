package pages;

import BaseTest.BaseClass;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.security.PrivateKey;
import java.time.Duration;
import java.util.Set;

public class BasicAuthPage  {

        WebDriver driver;
        //WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

        //Constructor
        public BasicAuthPage(WebDriver driver)
        {
            this.driver=driver;
            PageFactory.initElements(driver,this);
        }

        //WebElements

        @FindBy(xpath = "//li[@id='menuform:j_idt38']//a[@href='#']") private WebElement Home;
        @FindBy(xpath = "//ul[@role='menu']/li[2]") private WebElement Auth;
        @FindBy(xpath = "//span[contains(text(),'Basic Auth')]") private WebElement button;
        @FindBy(id="j_idt88:j_idt90") WebElement btn;

        //Actions

        public void clickHome()
        {

            Home.click();
        }

        public void clickAuth() {
            Auth.click();
            System.out.println("clickAuth is Passed");

           // driver.get("http://admin:testleaf@leafground.com:8090/login");
        }

        public void clickButton()  {
            btn.click();
            driver.get("http://admin:testleaf@leafground.com:8090/login");
            System.out.println("clickButton is Passed");
        }

}

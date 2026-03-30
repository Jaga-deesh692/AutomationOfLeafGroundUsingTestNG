package pages;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BrowserFramePage {

        WebDriver driver;

        //constructor
        public BrowserFramePage(WebDriver driver)
        {
            this.driver=driver;
            PageFactory.initElements(driver,this);
        }

        //Locators

         @FindBy(xpath="//span[contains(text(),'Browser')]/parent::a") private WebElement Browser;
         @FindBy(xpath="//li[@id='menuform:m_frame']//i[@class='pi pi-fw pi-stop layout-menuitem-icon']") private WebElement Frame;
         @FindBy(xpath="//button[@id='Click']") private WebElement ClickMeInsideFrame;
         @FindBy(xpath="//iframe[@src='default.xhtml']") private WebElement iframe;
         @FindBy(id="Click") private WebElement button;
         @FindBy(xpath="//button[@id='Click']") private WebElement button2;
         @FindBy(id="Click") private WebElement btn;


        //ActionMethods

        public void click_Browser()
        {
            Browser.click();
            System.out.println("click_Browser is passed");
        }

        public void clickOn_Frame()
        {
            Frame.click();
            System.out.println("clickOn_Frame is passed");
        }

        public void clickOn_ClickMeInsideFrame() {
            driver.switchTo().frame(iframe);
            button.click();
           String text1= button.getText();
            System.out.println(text1);
            System.out.println("clickOn_ClickMeInsideFrame is passed");
            driver.switchTo().defaultContent();
        }

        public void clickOn_ClickMeInsideNestedFrame()  {
            driver.switchTo().frame(2);
            driver.switchTo().frame("frame2");
            button2.click();
           String text= button.getText();
           System.out.println(text);
            System.out.println("clickOn_ClickMeInsideNestedFrame is passed");
            driver.switchTo().defaultContent();
        }


        public void clickOn_HowManyFrames_inThisPage()
        {

            int frameCount = driver.findElements(By.tagName("iframe")).size();
            System.out.println("Total number of frames: " + frameCount);

        }



















}

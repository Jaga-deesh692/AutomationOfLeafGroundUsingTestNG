package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitsPage {

    WebDriver driver;

    //Constructor

    public WaitsPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    //Locators
    @FindBy(xpath="//li[@id='menuform:j_idt40']//a[@href='#']") private WebElement Element;
    @FindBy(xpath = "//li[@id='menuform:m_wait']") private WebElement waits;
    @FindBy(id = "j_idt87:j_idt89") private WebElement WaitForVisibility1To10Sec;
    @FindBy(xpath = "//span[@id='j_idt87:hide']") private WebElement text;
    @FindBy(id="j_idt87:show1") private WebElement WaitForInvisibility1To10Seconds;
    @FindBy(xpath = "//button[@id='j_idt87:j_idt95']") private WebElement WaitForClickability;
    @FindBy(id = "j_idt87:j_idt96") private WebElement btn2;
    @FindBy(xpath = "//button[@id='j_idt87:j_idt98']") private WebElement WaitForTextChange1To10Seconds;
    @FindBy(xpath="//button[@id='j_idt87:j_idt99']") private WebElement btn2beforeChangeText;
    //ActionMethods

    public void Element()
    {
        Element.click();
        System.out.println("Element is Passed");
    }

    public void waits()
    {
        waits.click();
        System.out.println("Waits is Passed");
    }

    public void WaitForVisibility1To10Sec()
    {
        WaitForVisibility1To10Sec.click();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@id='j_idt87:hide']")));
        String value=text.getText();
        System.out.println("After click on button u get the text is="+value);
        System.out.println("WaitForVisibility1To10Sec is Passed");

    }

    public void WaitForInvisibility1To10Seconds()
    {
        WaitForInvisibility1To10Seconds.click();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("j_idt87:hide1")));
        System.out.println("WaitForInvisibility1To10Seconds is Passed");

    }

    public void WaitForClickability()
    {
        WaitForClickability.click();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("j_idt87:j_idt96")));
        System.out.println("WaitForClickability is Passed");
    }

    public void WaitForTextChange1To10Seconds()
    {
      String beforeClick=  btn2beforeChangeText.getText();
      System.out.println("Before Clicking btn2 Text="+beforeClick);
        WaitForTextChange1To10Seconds.click();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBe(By.xpath("//span[contains(text(),'Did you notice?')]"),"Did you notice?"));
   System.out.println("WaitForTextChange1To10Seconds is Passed");

    }


















}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class HyperLinkPage {

    WebDriver driver;

    //Constructor

    public HyperLinkPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    //Locators
    @FindBy(xpath="//li[@id='menuform:j_idt40']//a[@href='#']") private WebElement Element;
    @FindBy(id="menuform:m_link") private WebElement HyperLink;
    @FindBy(xpath="(//div[@class='grid formgrid'])[1]") private WebElement GoToDashBoard;
    @FindBy(xpath = "//a[normalize-space()='Find the URL without clicking me.']") private WebElement FindUrl;
    @FindBy(xpath = "//a[normalize-space()='Broken?']") private WebElement Broken;
    @FindBy(xpath="//h2[contains(text(),'HTTP ERROR 404 /lists.xhtml Not Found in ExternalC')]") private WebElement BrokenText;
    @FindBy(xpath="(//a[normalize-space()='Go to Dashboard'])[2]") private WebElement DuplicateLink;
    @FindBy(xpath="//a[normalize-space()='How many links in this page?']") private WebElement CountLinks;
    @FindBy(xpath = "//a[normalize-space()='How many links in this layout?']") private WebElement CountLayoutLinks;

    //Action Methods

    public void Element()
    {
        Element.click();
        System.out.println("Element is Passed");
    }

    public void HyperLink()
    {
        HyperLink.click();
        System.out.println("HyperLink is Passed");
    }

    public void GoToDashBoard() {
        GoToDashBoard.click();
        driver.navigate().back();
        System.out.println("GoToDashBoard is Passed");

    }

    public void FindUrl() throws InterruptedException {
        Element.click();
        HyperLink.click();
        FindUrl.click();
       String url= driver.getCurrentUrl();
       System.out.println("The URL="+url);
       driver.navigate().back();
       System.out.println("Finding URL is Passed");

    }

    public void Broken()
    {
        Broken.click();
       String brokenText= BrokenText.getText();
       System.out.println("The Broken Text ="+brokenText);
       System.out.println("Broken is Passed");
       driver.navigate().back();

    }

    public void DuplicateLink()
    {
        DuplicateLink.click();
        driver.navigate().back();
        System.out.println("DuplicateLink is Passed");
    }

    public void CountLinks()
    {
        CountLinks.click();
       List<WebElement> link= driver.findElements(By.tagName("a"));
       int count=link.size();
       driver.navigate().back();
       System.out.println("The Total no of Links="+count);
       System.out.println("CountLinks is Passed");
    }

    public void CountLayoutLinks()
    {
        CountLayoutLinks.click();
        List<WebElement> link=driver.findElements(By.tagName("a"));
        int count=link.size();
        System.out.println("The Total links in this Layout is="+count);
        System.out.println("CountLayoutLinks is Passed");
    }










}

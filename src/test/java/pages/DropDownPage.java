package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.devtools.v145.debugger.Debugger.pause;

public class DropDownPage {

    WebDriver driver;

    //Constructor

    public DropDownPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //Locators

    @FindBy(xpath="//li[@id='menuform:j_idt40']//a[@href='#']") private WebElement Element;
    @FindBy(id="menuform:m_dropdown") private WebElement DropDown;
    @FindBy(xpath="//div[@class='col-12']//select[@class='ui-selectonemenu']") private WebElement WhichIsYourFavoriteUIAutomationTool;
    @FindBy(xpath = "//label[@id='j_idt87:country_label']") private WebElement SelectCountry;
    @FindBy(xpath="//li[@id='j_idt87:country_3']") private WebElement India;
    @FindBy(id="j_idt87:city_label") private WebElement SelectCity;
    @FindBy(id="j_idt87:city_1") private WebElement City;
    @FindBy(xpath = "//span[@class='ui-button-text']/parent::button") private WebElement ChooseTheCourse;
    @FindBy(xpath="//li[text()='Selenium WebDriver']") private WebElement SeleniumWebDriver;
    @FindBy(id="j_idt87:lang_label") private WebElement SelectLanguage;
    @FindBy(xpath = "//li[text()='Telugu']") private WebElement Telugu;
    @FindBy(xpath = "(//span[@class='ui-icon ui-icon-triangle-1-s ui-c'])[4]") private WebElement SelectValues;
    @FindBy(id = "j_idt87:value_3") private WebElement SelectedSecond;
    //Action Method

    public void Element()
    {
        Element.click();
        System.out.println("Element is Passed");
    }

    public void DropDown()
    {
        DropDown.click();
        System.out.println("DropDown is Passed");
    }

    public void WhichIsYourFavoriteUIAutomationTool()
    {
        Select s=new Select(WhichIsYourFavoriteUIAutomationTool);
        s.selectByVisibleText("Selenium");
        System.out.println("WhichIsYourFavoriteUIAutomationTool is Passed");
    }

    public void SelectCountry() throws InterruptedException {
        SelectCountry.click();
        India.click();
        Thread.sleep(2000);
        System.out.println("Select Country is Passed");
    }

    public void SelectCity()
    {
        SelectCity.click();
        City.click();
        System.out.println("SelectCity is Passed");

    }

    public void ChooseTheCourse() throws InterruptedException {

        ChooseTheCourse.click();
        WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text()='Selenium WebDriver']")));
        SeleniumWebDriver.click();
        System.out.println("ChooseTheCourse is Passed");

    }

    public void SelectLanguage()
    {
        SelectLanguage.click();
        WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("j_idt87:lang_label")));
        Telugu.click();
        System.out.println("SelectLanguage is Passed");

    }
    public void SelectValues() throws InterruptedException {
       Thread.sleep(2000);
//        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class='ui-icon ui-icon-triangle-1-s ui-c'])[4]")));
        SelectValues.click();
        SelectedSecond.click();
        System.out.println("SelectValues is Passed");
    }
























}

package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class BrowserAlertsPage {

    WebDriver driver;

    //constructor
    public BrowserAlertsPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //locators

    @FindBy(xpath="//span[contains(text(),'Browser')]/parent::a") private WebElement Browser;
    @FindBy(xpath="//span[contains(text(),'Alert')]//parent::a") private WebElement Alert;
    @FindBy(xpath="//button[@id='j_idt88:j_idt91']//span[@class='ui-button-text ui-c'][normalize-space()='Show']") private WebElement AlertSimpleDialog;
    @FindBy(xpath="//button[@id='j_idt88:j_idt93']//span[@class='ui-button-icon-left ui-icon ui-c pi pi-external-link']") private WebElement AlertConfirmDialog;
    @FindBy(xpath = "//button[@id='j_idt88:j_idt104']//span[@class='ui-button-icon-left ui-icon ui-c pi pi-external-link']") private WebElement AlertPromptDialog;
//    @FindBy(xpath="//button[@id='j_idt88:j_idt106']//span[@class='ui-button-icon-left ui-icon ui-c pi pi-trash']") private WebElement SweetAlertConfirmation;
//    @FindBy(xpath="//button[@id='j_idt88:j_idt108']//span[@class='ui-button-icon-left ui-icon ui-c pi pi-check']") private WebElement clickYes;
    @FindBy(xpath="//button[@id='j_idt88:j_idt95']//span[@class='ui-button-icon-left ui-icon ui-c pi pi-external-link']") private WebElement SweetAlertSimpleDialog;
    @FindBy(name="j_idt88:j_idt98") private WebElement Dismiss;
    @FindBy(xpath="//button[@id='j_idt88:j_idt111']//span[@class='ui-button-icon-left ui-icon ui-c pi pi-external-link']") private WebElement MinimizeAndMaximize;
    @FindBy(xpath="//span[@class='ui-icon ui-icon-minus']") private WebElement Minimize;
    @FindBy(xpath = "//button[@id='j_idt88:j_idt100']//span[@class='ui-button-icon-left ui-icon ui-c pi pi-external-link']") private WebElement SweetModalDialog;
    @FindBy(xpath="//div[@id='j_idt88:j_idt101']//a[@aria-label='Close']") private WebElement clickWrong;
    //@FindBy(id="confirm_result") private WebElement confirmText;

    //Action Methods

    public void click_Browser()
    {

        Browser.click();
    }

    public void click_on_Alert()
    {
        Alert.click();
        boolean helpMenu= driver.findElement(By.xpath("//i[@class='pi pi-question-circle']")).isDisplayed();
        Assert.assertTrue(helpMenu);

    }

    public void click_AlertSimpleDialog()  {
        AlertSimpleDialog.click();
        Alert alert=driver.switchTo().alert();
        alert.accept();
        System.out.println("click_AlertSimpleDialog is Passed");
    }

    public void clickOn_AlertConfirmDialog()  {
        AlertConfirmDialog.click();
        Alert alert= driver.switchTo().alert();
        alert.accept();
        System.out.println("clickOn_AlertConfirmDialog is passed");
    }

    public void clickOn_AlertPromptDialog()  {
        AlertPromptDialog.click();
        Alert alert=driver.switchTo().alert();
        alert.sendKeys("Jagadeesh.B");
        alert.accept();
        System.out.println("clickOn_AlertPromptDialog is passed");
    }


    public void clickOn_SweetAlertSimpleDialog()
    {
        SweetAlertSimpleDialog.click();
        Dismiss.click();
        System.out.println("clickOn_SweetAlertSimpleDialoge is passed");
    }

    public void clickOn_MinimizeAndMaximize()  {
        MinimizeAndMaximize.click();
        Minimize.click();
        System.out.println("clickOn_MInimizeAndMaximize is passed");
    }

    public void clickOn_SweetModalDialog() {
        SweetModalDialog.click();
        clickWrong.click();
        System.out.println("clickOn_SweetModalDialog is Passed");
    }








}

package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.util.Strings;

import java.time.Duration;
import java.util.Set;

public class BrowserWindowPage {

    WebDriver driver;

    //constructor

    public BrowserWindowPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //locators

    @FindBy(xpath="//span[contains(text(),'Browser')]/parent::a") private WebElement Browser;
    @FindBy(xpath="//li[@id='menuform:m_window']//i[@class='pi pi-fw pi-window-maximize layout-menuitem-icon']") private WebElement Window;
    @FindBy(xpath="//button[@id='j_idt88:new']//span[@class='ui-button-text ui-c']") private WebElement ClickAndConfirmNewWindowOpens;
    @FindBy(xpath="//button[@id='j_idt88:j_idt93']//span[@class='ui-button-text ui-c']") private WebElement CloseAllWindowsExceptPrimary;
    @FindBy(xpath="//button[@id='j_idt88:j_idt91']//span[@class='ui-button-text ui-c']") private WebElement FindTheNumberOfOpenedTabs;
    @FindBy(xpath="//button[@id='j_idt88:j_idt95']//span[@class='ui-button-text ui-c']") private WebElement WaitFor2NewTabsToOpen;

    //Action Methods

    public void click_Browser()
    {
        Browser.click();
        System.out.println("click_Browser is passed");
    }

    public void clickOnWindow()
    {
        Window.click();
        System.out.println("clickOnWindow is passed");
    }

    public void clickOn_ClickAndConfirmNewWindowOpens()  {
        ClickAndConfirmNewWindowOpens.click();
        String parentWindow=driver.getWindowHandle();
        Set<String> handles= driver.getWindowHandles();
        for(String wind:handles)
        {
            driver.switchTo().window(wind);
        }
        String title= driver.getTitle();
        System.out.println(title);
        if(title.equals("Dashboard"))
        {
            System.out.println("The New Window Is Opened Successfully");
        }
        driver.close();
        driver.switchTo().window(parentWindow);
        System.out.println("clickOn_ClickAndConfirmNewWindowOpens is passed");
    }



    public void clickOn_CloseAllWindowsExceptPrimary() {
        CloseAllWindowsExceptPrimary.click();
        String parentWindow=driver.getWindowHandle();
        Set<String> handle=driver.getWindowHandles();
        for(String windHandles:handle)
        {
            driver.switchTo().window(windHandles);
        }
        driver.close();
        driver.switchTo().window(parentWindow);
        System.out.println("new Open window close Successfully");
        System.out.println("clickOn_CloseAllWindowsExceptPrimary is passed");
    }

    public void clickOn_FindTheNumberOfOpenedTabs()
    {
        FindTheNumberOfOpenedTabs.click();
        Set<String> windows = driver.getWindowHandles();

        System.out.println("Total opened tabs: " + windows.size());

    }

    public void clickOn_WaitFor2NewTabsToOpen()
    {
        WaitFor2NewTabsToOpen.click();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.numberOfWindowsToBe( 7));
        int count=driver.getWindowHandles().size();
        System.out.println("The total count of Tabs="+count);
        System.out.println("clickOn_WaitFor2NewTabsToOpen is passed");
    }



















}

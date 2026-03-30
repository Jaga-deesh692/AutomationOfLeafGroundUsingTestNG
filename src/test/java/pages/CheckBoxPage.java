package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckBoxPage {

    WebDriver driver;

    //Constructor

    public CheckBoxPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    //Locators
    @FindBy(xpath = "//li[@id='menuform:j_idt40']/a[@href='#']") private WebElement Element;
    @FindBy(id = "menuform:m_checkbox") private WebElement checkbox;
    @FindBy(xpath = "(//div[@class='ui-chkbox-box ui-widget ui-corner-all ui-state-default'])[1]") private WebElement Basic;
    @FindBy(xpath = "//div[@id='j_idt87:j_idt91']") private WebElement Notification;
    @FindBy(id="j_idt87:msg_container") private WebElement NotificationMsg;
    @FindBy(xpath="(//div[@class='ui-chkbox-box ui-widget ui-corner-all ui-state-default'])[2]") private WebElement FavoriteLanguage;
    @FindBy(id="j_idt87:ajaxTriState") private WebElement TriStateCheckbox;
    @FindBy(id="j_idt87:id_container") private WebElement TriStateCheckboxNotification;
    @FindBy(id="j_idt87:j_idt100") private WebElement ToggleSwitch;
    @FindBy(id="j_idt87:msg_container") private WebElement ToggleSwitchNotification;
    @FindBy(xpath = "//span[@class='ui-chkbox-label ui-state-disabled']") private WebElement checkBoxIsDisabled;
    @FindBy(xpath = "//div[@class='ui-selectcheckboxmenu-trigger ui-state-default ui-corner-right']") private WebElement SelectMultiple;
    @FindBy(xpath = "(//li[@class='ui-selectcheckboxmenu-item ui-selectcheckboxmenu-list-item ui-corner-all ui-selectcheckboxmenu-unchecked'])[1]") private WebElement Miami;
    @FindBy(xpath = "(//li[@class='ui-selectcheckboxmenu-item ui-selectcheckboxmenu-list-item ui-corner-all ui-selectcheckboxmenu-unchecked'])[2]") private WebElement London;
    //ActionMethods

    public void Element()
    {
        Element.click();
        System.out.println("Element is Passed");
    }

    public void checkbox()
    {
        checkbox.click();
        System.out.println("checkbox is Passed");
    }

    public void Basic()
    {
        Basic.click();
        System.out.println("Basic checkBox is Passed");
    }

    public void Notification()  {
        Notification.click();
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("j_idt87:msg_container")));
       String msg= NotificationMsg.getText();
       System.out.println("The Notification Msg Should Be="+msg);
       System.out.println("Notification is Passed");

    }

    public void FavoriteLanguage()  {
        FavoriteLanguage.click();
        System.out.println("FavoriteLanguage is Passed");
    }

    public void TriStateCheckbox()
    {
        TriStateCheckbox.click();
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("j_idt87:id_container")));
       String msg= TriStateCheckboxNotification.getText();
        System.out.println("The Message Should Be="+msg);
        System.out.println("TriStateCheckbox is Passed");

    }


    public void ToggleSwitch()
    {
        ToggleSwitch.click();
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("j_idt87:msg_container")));
        String msg=ToggleSwitchNotification.getText();
        System.out.println("The Message Should be="+msg);
        System.out.println("ToggleSwitch is Passed");


    }

    public void checkBoxIsDisabled()
    {
//       boolean status= checkBoxIsDisabled.isEnabled();
//       System.out.println("Status="+status);
//       System.out.println("checkBoxIsDisabled is Passed");
        if(checkBoxIsDisabled.isEnabled())
        {
            System.out.println("The button is Enable");
        }
        else
        {
            System.out.println("The button is Disable");
        }
        System.out.println("checkBoxIsDisabled is Passed");
    }

    public void SelectMultiple()  {

        SelectMultiple.click();
        Miami.click();
        London.click();
        System.out.println("SelectMultiple is Passed");
    }






















}

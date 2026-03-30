package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class RadioButtonPage {

    WebDriver driver;

    //Constructor

    public RadioButtonPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //Locators
    @FindBy(xpath="//li[@id='menuform:j_idt40']//a[@href='#']") private WebElement Element;
    @FindBy(id = "menuform:m_radio") private WebElement RadioButton;
    @FindBy(xpath = "(//label[contains(text(),'Chrome')])[1]") private WebElement chrome;
    @FindBy(xpath = "(//label[contains(text(),'Bengaluru')])[1]") private WebElement UnSelectable;
    @FindBy(id = "j_idt87:console2:2") private WebElement defaultSelectRadioBtn;
    @FindBy(xpath="//label[@for=\'j_idt87:age:0\']") private WebElement Selected1to20Years;
    //Action Methods

    public void Element()
    {
        Element.click();
        System.out.println("Element is Passed");
    }

    public void RadioButton()
    {
        RadioButton.click();
        System.out.println("RadioButton is Passed");
    }

    public void chrome()
    {
        chrome.click();
        System.out.println("Chrome is Passed");
    }

    public void UnSelectable()  {

        UnSelectable.click();
        UnSelectable.click();
        System.out.println("Un Selectable is Passed");
    }


    public void defaultSelectRadioBtn()
    {
        if(defaultSelectRadioBtn.isSelected())
        {
            System.out.println("This Safari radio btn is default Selected");
        }
        else
        {
            System.out.println("This Safari radio btn is not default selected");
        }
        System.out.println("Default Selected RadioBtn is Passed");
    }

    public void Selected1to20Years()  {

        Selected1to20Years.click();

       System.out.println("Selected1to20Years is Passed");
    }






}

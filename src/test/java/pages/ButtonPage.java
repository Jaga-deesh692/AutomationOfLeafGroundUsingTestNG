package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.util.List;

import java.awt.*;
import java.time.Duration;

public class ButtonPage {

    WebDriver driver;

    //constructor

    public ButtonPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //Locators
    @FindBy(xpath="//li[@id='menuform:j_idt40']//a[@href='#']") private WebElement Element;
    @FindBy(id="menuform:m_button") private WebElement Button;
    @FindBy(id = "j_idt88:j_idt90") private WebElement ClickAndConfirmTitle;
    @FindBy(xpath="//button[@disabled='disabled']") private WebElement ConfirmIfTheButtonIsDisabled;
    @FindBy(id = "j_idt88:j_idt98") private WebElement FindTheHeightAndWidthOfThisButton;
    @FindBy(xpath="//button[@id='j_idt88:j_idt100']") private WebElement MouseoverAndConfirmTheColorChanged;
    @FindBy(xpath = "//button[@id='j_idt88:j_idt94']") private WebElement FindThePositionOfTheSubmitButton;
    @FindBy(id = "j_idt88:j_idt102:imageBtn") private WebElement ClickImageButtonAndClickOnAnyHiddenButton;
    @FindBy(xpath="//div[@class='route-bar']") private WebElement someWhere;
    @FindBy(id="j_idt88:j_idt96") private WebElement FindTheSaveButtonColor;
    @FindBy(xpath = "//button[contains(@class,'rounded-button ')]") private List<WebElement> HowManyRoundedButtonsAreThere;

    //Action Methods

    public void clickOn_Element()
    {
        Element.click();
        System.out.println("clickOn_Element is Passed");
    }

    public void Button()
    {
        Button.click();
        System.out.println("Button is Passed");
    }

    public void ClickAndConfirmTitle()
    {
        String parentTab = driver.getWindowHandle();
        System.out.println(parentTab);
        ClickAndConfirmTitle.click();
        String Title=driver.getTitle();
        System.out.println("Title="+Title);
        if(Title.equals("Dashboard"))
        {
            System.out.println("The Title is correct");
        }
        else {
            System.out.println("The Title is Incorrect");
        }

        System.out.println("ClickAndConfirmTitle is Passed");

    }

    public void ConfirmIfTheButtonIsDisabled()
    {
        Element.click();
        Button.click();
       String value= ConfirmIfTheButtonIsDisabled.getAttribute("disabled");
       System.out.println("value="+value);
       if(value!= null)
       {
           System.out.println("Button is disable");
       }
       else {
           System.out.println("button is enable");
       }

       System.out.println("ConfirmIfTheButtonIsDisabled is Passed");
    }

    public void FindTheHeightAndWidthOfThisButton()
    {
        Dimension value=FindTheHeightAndWidthOfThisButton.getSize();
        int height= value.getHeight();
        int width= value.getWidth();
        System.out.println("Height="+height);
        System.out.println("Width="+width);
    }

    public void MouseoverAndConfirmTheColorChanged()
    {
      String beforeColour=  MouseoverAndConfirmTheColorChanged.getCssValue("background-color");
      System.out.println("BeforeColour="+beforeColour);
        Actions action=new Actions(driver);
        action.moveToElement(MouseoverAndConfirmTheColorChanged).build().perform();
       String afterColour= MouseoverAndConfirmTheColorChanged.getCssValue("background-color");
       System.out.println("After color="+afterColour);
       if(!beforeColour.equals(afterColour))
       {
           System.out.println("The Colour is Changed");
       }
       else
       {
           System.out.println("The Colour is Not Changed");
       }
       System.out.println("MouseoverAndConfirmTheColorChanged is Passed");
    }

    public void FindThePositionOfTheSubmitButton()
    {
       Point location= FindThePositionOfTheSubmitButton.getLocation();
       int xValue=location.getX();
       int yValue=location.getY();

       System.out.println("The Position of Submit Button ="+xValue+" "+yValue);
       System.out.println("FindThePositionOfTheSubmitButton is Passed");
    }

    public void ClickImageButtonAndClickOnAnyHiddenButton()
    {
        ClickImageButtonAndClickOnAnyHiddenButton.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        someWhere.click();
        System.out.println("ClickImageButtonAndClickOnAnyHiddenButton is Passed");
    }

    public void FindTheSaveButtonColor()
    {
       String bgColor= FindTheSaveButtonColor.getCssValue("background-color");
       String txColor= FindTheSaveButtonColor.getCssValue("color");
       System.out.println("Background Color="+bgColor);
       System.out.println("TextColor is="+txColor);
       System.out.println("FindTheSaveButtonColor is Passed");

    }

    public void HowManyRoundedButtonsAreThere()
    {
       int num= HowManyRoundedButtonsAreThere.size();
       System.out.println("The Total number of Rounded Buttons="+num);
       System.out.println("HowManyRoundedButtonsAreThere is Passed");
    }




}

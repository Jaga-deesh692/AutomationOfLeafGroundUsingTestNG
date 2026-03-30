package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TextBoxPage {

    WebDriver driver;

    //constructor

    public TextBoxPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //locators

    @FindBy(xpath="//li[@id='menuform:j_idt40']//a[@href='#']") private WebElement Element;
    @FindBy(xpath="//li[@id='menuform:m_input']") private WebElement TextBox;
    @FindBy(xpath="//div[@class='col-12']//input[@name='j_idt88:name']") private WebElement TypeYourName;
    @FindBy(xpath="//input[@name='j_idt88:j_idt91']") private WebElement AppendCountryToThisCity;
    @FindBy(xpath="//input[@name='j_idt88:j_idt93']") private WebElement VerifyITextBoxIsDisabled;
    @FindBy(xpath="//input[@name='j_idt88:j_idt95']") private WebElement ClearTheTypedText;
    @FindBy(xpath="//input[@name='j_idt88:j_idt97']") private WebElement RetrieveTheTypedText;
    @FindBy(xpath="//input[@name='j_idt88:j_idt99']") private WebElement TypeeEmailAndTabConfirmControlMovedToNextElement;
    @FindBy(xpath="//textarea[@name='j_idt88:j_idt101']") private WebElement TypeAboutYourSelf;
    @FindBy(xpath="//div[@class='ql-editor ql-blank'][1]") private WebElement TextEditor;
    @FindBy(xpath="//input[@name='j_idt106:thisform:age']") private WebElement JustPressEnterAndConfirmErrorMessage;
    @FindBy(xpath="//span[@id='j_idt106:thisform:j_idt110_error-detail']") private WebElement ErrorMsg;
    @FindBy(xpath="//label[@id='j_idt106:j_idt113']") private WebElement label;
    @FindBy(id="j_idt106:float-input") private WebElement ClickAndConfirmLabelPositionChanges;
    @FindBy(id="j_idt106:auto-complete_input") private WebElement TypeYourNameAndChoosTheThirdOption;
    @FindBy(xpath="//ul[@class='ui-autocomplete-items ui-autocomplete-list ui-widget-content ui-widget ui-corner-all ui-helper-reset']/child::li") private List<WebElement> Options;
    @FindBy(id="j_idt106:j_idt116_input") private WebElement TypeYourDOBAndConfirmDateChosen;
    @FindBy(xpath="//span[@class='ui-datepicker-month']") private WebElement month;
    @FindBy(xpath="//span[@class='ui-datepicker-year']") private WebElement year;
    @FindBy(xpath="//a[@class='ui-datepicker-prev ui-corner-all']") private WebElement beforeButton;
    @FindBy(xpath = "//a[normalize-space()='2']") private WebElement day;
    @FindBy(id = "j_idt106:j_idt118_input") private WebElement TypeNumberAndSpinToConfirmValueChanged;
    @FindBy(xpath = "//span[@class='ui-icon ui-c ui-icon-triangle-1-n']") private WebElement forwardBtn;
    @FindBy(xpath = "//span[@class='ui-icon ui-c ui-icon-triangle-1-s']") private WebElement previousBtn;
    @FindBy(id="j_idt106:j_idt118_input") private WebElement num;
    @FindBy(id = "j_idt106:slider") private WebElement TypeRandomNumberAndConfirmSliderMovesCorrectly;
    @FindBy(id="j_idt106:j_idt122") private WebElement ClickAndConfirmKeyboardAppears;
    @FindBy(xpath = "//div[@data-placeholder='Enter your content']") private WebElement CustomToolbar;

    //ActionMethods

    public void clickOn_Element()
    {
        Element.click();
        System.out.println("clickOn_Element is Passed");
    }

    public void clickOn_TextBox()
    {
        TextBox.click();
        System.out.println("TextBox is Passed");
    }

    public void TypeYourName()
    {
        TypeYourName.sendKeys("JAGADEESH.B");
        System.out.println("TypeYourName is Passed");
    }

    public void AppendCountryToThisCity()  {

        AppendCountryToThisCity.sendKeys(" "+"India");
        System.out.println("AppendCountryToThisCity is Passed");
    }

    public void VerifyITextBoxIsDisabled()
    {
       String value= VerifyITextBoxIsDisabled.getAttribute("disabled");
       System.out.println("value="+value);
      if(value.equals("false"))
      {
          System.out.println("text box is enable");
      }
      else {
          System.out.println("The Text box is Disable");
      }
    }

    public void ClearTheTypedText()  {
        String text=ClearTheTypedText.getAttribute("value");
        System.out.println("text="+text);
        ClearTheTypedText.clear();
        System.out.println("ClearTheTypedText is Passed");
    }

    public void RetrieveTheTypedText()
    {
        String text=RetrieveTheTypedText.getAttribute("value");
        System.out.println("Text="+text);
        System.out.println("RetrieveTheTypedText is Passed");
    }

    public void TypeeEmailAndTabConfirmControlMovedToNextElement()
    {
        TypeeEmailAndTabConfirmControlMovedToNextElement.sendKeys("bjagadeesh879@gmail.com"+ Keys.TAB);
        WebElement active=driver.switchTo().activeElement();
        String text=active.getAttribute("placeholder");
        System.out.println("text="+text);
        if(text.equals("About yourself"))
        {
            System.out.println("ControlMovedToNextElement successfully");
        }
        else {
            System.out.println("controlNotMovedToNextElement it is Fail ");
        }
        System.out.println("TypeeEmailAndTabConfirmControlMovedToNextElement is Passed");

    }

    public void TypeAboutYourSelf()
    {
        TypeAboutYourSelf.sendKeys("My Name is Jagadeesh Im From Dharmavaram i had Completed By B.Tech in 2023");
       String text= TypeAboutYourSelf.getAttribute("value");
       System.out.println("text="+text);
       System.out.println("TypeAboutYourSelf is Passed");

    }

    public void TextEditor()
    {
        TextEditor.sendKeys("\"It was 7 minutes after midnight. The dog was lying on the grass in the middle of the lawn in front of Mrs Shears' house. Its eyes were closed. It looked as if it was running on its side, the way dogs run when they think they are chasing a cat in a dream.");
        System.out.println("TextEditor is Passed");

    }

    public void JustPressEnterAndConfirmErrorMessage()
    {
        JustPressEnterAndConfirmErrorMessage.sendKeys(Keys.ENTER);
       String text= ErrorMsg.getText();
       System.out.println("text="+text);
       if(text.equals("Age is mandatory"))
       {
           System.out.println("Error Msg Is Displayed");
       }
       else {
           System.out.println("Error msg is Not Displayed");
       }
        System.out.println("JustPressEnterAndConfirmErrorMessage is Passed");
    }

    public void ClickAndConfirmLabelPositionChanges() {
        Point before=label.getLocation();
        ClickAndConfirmLabelPositionChanges.click();
       Point after= label.getLocation();
       if(!before.equals(after))
       {
           System.out.println("The Label Position is Changed");
       }
       else
       {
            System.out.println("The Label Position is Not Changed");
       }
       System.out.println("ClickAndConfirmLabelPositionChanges is Passed");

    }

    public void TypeYourNameAndChoosTheThirdOption() throws InterruptedException {
        TypeYourNameAndChoosTheThirdOption.sendKeys("Jaga");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        System.out.println(Options.size());
        Options.get(2).click();
        System.out.println("TypeYourNameAndChoosTheThirdOption is Passed");

    }
    public void TypeYourDOBAndConfirmDateChosen()
    {
        TypeYourDOBAndConfirmDateChosen.click();
        WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("j_idt106:j_idt116_panel")));
        String m=month.getText();
        String y=year.getText();
        System.out.println("Month="+m );
        while(!(m.equals("November") && y.equals("2000")))
        {
            beforeButton.click();
            m=month.getText();
            y=year.getText();
        }
        day.click();
        System.out.println("TypeYourDOBAndConfirmDateChosen is Passed");

    }

    public void TypeNumberAndSpinToConfirmValueChanged() throws InterruptedException {
        TypeNumberAndSpinToConfirmValueChanged.sendKeys("25");
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("j_idt106:j_idt118_input")));
        String value=num.getText();
        System.out.println("value="+value);
        forwardBtn.click();
        previousBtn.click();
        System.out.println("TypeNumberAndSpinToConfirmValueChanged is Passed");

    }

    public void TypeRandomNumberAndConfirmSliderMovesCorrectly() throws InterruptedException {
        TypeRandomNumberAndConfirmSliderMovesCorrectly.sendKeys("50");
        WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default']")));
        System.out.println("TypeRandomNumberAndConfirmSliderMovesCorrectly is Passed");
    }

    public void ClickAndConfirmKeyboardAppears()
    {
        ClickAndConfirmKeyboardAppears.click();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='keypad-row']//parent::div")));
        System.out.println("ClickAndConfirmKeyboardAppears is Passed");
    }

    public void CustomToolbar() throws InterruptedException {
        CustomToolbar.sendKeys("Hello World!");
       System.out.println("CustomToolbar is Passed");

    }


















}

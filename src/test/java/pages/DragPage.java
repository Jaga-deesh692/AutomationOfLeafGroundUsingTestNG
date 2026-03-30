package pages;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DragPage {

        WebDriver driver;
        Actions act;

        //constructor

        public DragPage(WebDriver driver)
        {
            this.driver=driver;
            PageFactory.initElements(driver,this);
        }

        //locators

        @FindBy(xpath="//span[contains(text(),'Browser')]/parent::a") private WebElement Browser;
        @FindBy(xpath="//li[@id='menuform:m_drag']//span[contains(text(),'Drag')]") private WebElement Drag;
        @FindBy(xpath="//div[@id='form:conpnl']") private WebElement Draggable;
        @FindBy(xpath="//div[@id='form:drag']//div[@id='form:drag_content']") private WebElement Source;
        @FindBy(id="form:drop") private WebElement Target;
        @FindBy(id="form:j_idt94:j_idt97") private WebElement Source_DraggableColumns;
        @FindBy(id="form:j_idt94:j_idt95") private WebElement  Target_DraggableColumns;
        @FindBy(xpath="//td[@class='ui-sortable-handle'][normalize-space()='Bamboo Watch']") private WebElement source_Element;
        @FindBy(xpath="//td[@class='ui-sortable-handle'][normalize-space()='Blue Band']") private WebElement target_Element;
       // @FindBy(className = "ui-wrapper") private WebElement ResizeImage;
        @FindBy(id="form:j_idt119") private WebElement StartButton;
        @FindBy(xpath="//div[@role='progressbar']") private WebElement ProgressBar;
        @FindBy(xpath="//span[normalize-space()='Cancel']") private WebElement cancelButton;
        @FindBy(xpath="//div[@class='ui-resizable-handle ui-resizable-e']") private WebElement ResizeImage;
        @FindBy(xpath="//span[@class='ui-slider-handle ui-corner-all ui-state-default'][1]") private WebElement RangeSlider;
        @FindBy(xpath="//span[@id='form:displayRange']") private WebElement text;
        //Action Methods

        public void click_Browser()
        {
            Browser.click();
            System.out.println("click_Browser is passed");
        }

        public void clickOn_Drag()
        {
            Drag.click();
            System.out.println("clickOn_Drag is passed ");
        }

        public void Draggable()  {
            act=new Actions(driver);
            act.dragAndDropBy(Draggable,200,100).build().perform();
            System.out.println("Draggable is passed");
        }

        public void Droppable()
        {
            act=new Actions(driver);
            act.dragAndDrop(Source,Target).build().perform();
            String text=Target.getText();
            System.out.println("Text after drop"+text);
            System.out.println("Droppable is Passed");
        }

        public void DraggableColumns()  {
            act=new Actions(driver);
            act.dragAndDrop(Source_DraggableColumns,Target_DraggableColumns).build().perform();
            System.out.println("DraggableColumns is Passed");
        }

        public void DraggableRows()  {
            act=new Actions(driver);
            act.dragAndDrop(source_Element,target_Element);
            System.out.println("DraggableRows is Passed");
        }

        public void ResizeImage() {
            act=new Actions(driver);
            act.clickAndHold(ResizeImage).moveByOffset(50 ,40).release().build().perform();
            //act.dragAndDropBy(ResizeImage,19,14);

            System.out.println("ResizeImage is Passed");
        }

        public void ClickOn_StartButton_andCheckProgress() {
            StartButton.click();
            cancelButton.click();
           String value= ProgressBar.getText();
           System.out.println(value);
           System.out.println("ClickOn_StartButton and Checking Progress is Passed ");
        }

        public void clickOn_RangeSlider() {
            String value=text.getText();
            System.out.println("value="+value);
            act=new Actions(driver);
            act.clickAndHold(RangeSlider).moveByOffset(30,0).build().perform();
            System.out.println("clickOn_RangeSlider is Passed");
        }






















}

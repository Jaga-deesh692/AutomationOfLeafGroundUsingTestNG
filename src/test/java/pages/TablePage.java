package pages;

import org.apache.poi.hssf.record.CountryRecord;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TablePage {

    WebDriver driver;

    //Constructor

    public TablePage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //Locators
    @FindBy(id = "menuform:j_idt41") private WebElement Table;
    @FindBy(id="menuform:m_table") private WebElement InsideTable;

    @FindBy(xpath="//table/tbody[@id='form:j_idt89_data']/tr") private List<WebElement> Rows;

    //ActionMethods

    public void Table()  {
        Table.click();
        System.out.println("Table is Passed");
    }

    public void InsideTable()
    {

        InsideTable.click();
        System.out.println("InsideTable is Passed");
    }

    public void gettingNameAccordingToCountry() {
        System.out.println("The Total Rows In A Page="+Rows.size());

        for(int i=1;i<= Rows.size();i++)
        {
            String Country=driver.findElement(By.xpath("//table/tbody[@id='form:j_idt89_data']/tr["+i+"]/td[2]")).getText();
            System.out.println("Country names="+Country);


            if(Country.equals("India"))
            {
                String Name=driver.findElement(By.xpath("//table/tbody[@id='form:j_idt89_data']/tr["+i+"]/td[1]")).getText();
                System.out.println("Name="+Name);
                break;
            }
        }


    }





}

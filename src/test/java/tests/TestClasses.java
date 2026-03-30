package tests;

import BaseTest.BaseClass;
import org.testng.annotations.Test;
import pages.*;

public class TestClasses extends BaseClass {

   // @Test(priority = -1)
    public void clickOn_Sign_in()  {
        BasicAuthPage bap=new BasicAuthPage(driver);
        bap.clickHome();
        bap.clickAuth();
        bap.clickButton();
    }

  // @Test(priority = 0)
    public void clickOn_Alerts() {
        BrowserAlertsPage bp=new BrowserAlertsPage(driver);
        bp.click_Browser();
        bp.click_on_Alert();
        bp.click_AlertSimpleDialog();
        bp.clickOn_AlertConfirmDialog();
        bp.clickOn_AlertPromptDialog();
        bp.clickOn_SweetAlertSimpleDialog();
        bp.clickOn_MinimizeAndMaximize();
        bp.clickOn_SweetModalDialog();

    }

    @Test(priority = 1)
    public void clickOn_Frames()  {
        BrowserFramePage bfp=new BrowserFramePage(driver);
        bfp.click_Browser();
        bfp.clickOn_Frame();
        bfp.clickOn_ClickMeInsideFrame();
        bfp.clickOn_ClickMeInsideNestedFrame();
        bfp.clickOn_HowManyFrames_inThisPage();
    }

   // @Test(priority=2)
    public void clickOn_Windows() {
        BrowserWindowPage bwp=new BrowserWindowPage(driver);
        bwp.click_Browser();
        bwp.clickOnWindow();
        bwp.clickOn_ClickAndConfirmNewWindowOpens();
        bwp.clickOn_CloseAllWindowsExceptPrimary();
        bwp.clickOn_FindTheNumberOfOpenedTabs();
        bwp.clickOn_WaitFor2NewTabsToOpen();
    }

    @Test(priority=3)
    public void clickOn_Drop() throws InterruptedException {
        DragPage dp=new DragPage(driver);
        dp.click_Browser();
        dp.clickOn_Drag();
        dp.Draggable();
        dp.Droppable();
        dp.DraggableColumns();
        dp.DraggableRows();
        dp.ResizeImage();
        dp.ClickOn_StartButton_andCheckProgress();
        dp.clickOn_RangeSlider();

    }

    @Test(priority = 4)
    public void TextBox() throws InterruptedException {
        TextBoxPage tbp=new TextBoxPage(driver);
        tbp.clickOn_Element();
        tbp.clickOn_TextBox();
        tbp.TypeYourName();
        tbp.AppendCountryToThisCity();
        tbp.VerifyITextBoxIsDisabled();
        tbp.ClearTheTypedText();
        tbp.RetrieveTheTypedText();
        tbp.TypeeEmailAndTabConfirmControlMovedToNextElement();
        tbp.TypeAboutYourSelf();
        tbp.TextEditor();
        tbp.JustPressEnterAndConfirmErrorMessage();
        tbp.ClickAndConfirmLabelPositionChanges();
        tbp.TypeYourNameAndChoosTheThirdOption();
        tbp.TypeYourDOBAndConfirmDateChosen();
        tbp.TypeNumberAndSpinToConfirmValueChanged();
        tbp.TypeRandomNumberAndConfirmSliderMovesCorrectly();
        tbp.ClickAndConfirmKeyboardAppears();
        tbp.CustomToolbar();

    }

    @Test(priority = 5)
    public void Button()
    {
        ButtonPage bp=new ButtonPage(driver);
        bp.clickOn_Element();
        bp.Button();
        bp.ClickAndConfirmTitle();
        bp.ConfirmIfTheButtonIsDisabled();
        bp.FindTheHeightAndWidthOfThisButton();
        bp.MouseoverAndConfirmTheColorChanged();
        bp.FindThePositionOfTheSubmitButton();
        bp.ClickImageButtonAndClickOnAnyHiddenButton();
        bp.FindTheSaveButtonColor();
        bp.HowManyRoundedButtonsAreThere();

    }

    @Test(priority=6)
    public void DropDown() throws InterruptedException {
        DropDownPage dp=new DropDownPage(driver);
        dp.Element();
        dp.DropDown();
        dp.WhichIsYourFavoriteUIAutomationTool();
        dp.SelectCountry();
        dp.SelectCity();
        dp.ChooseTheCourse();
        dp.SelectLanguage();
        dp.SelectValues();
    }

    @Test(priority = 7)
    public void RadioButton()  {
        RadioButtonPage rbp=new RadioButtonPage(driver);
        rbp.Element();
        rbp.RadioButton();
        rbp.chrome();
        rbp.UnSelectable();
        rbp.defaultSelectRadioBtn();
        rbp.Selected1to20Years();
    }

   @Test(priority=8)
    public void CheckBox() {
        CheckBoxPage cbp=new CheckBoxPage(driver);
        cbp.Element();
        cbp.checkbox();
        cbp.Basic();
        cbp.Notification();
        cbp.FavoriteLanguage();
        cbp.TriStateCheckbox();
        cbp.ToggleSwitch();
        cbp.checkBoxIsDisabled();
        cbp.SelectMultiple();
    }

    @Test(priority=9)
    public void  HyperLink() throws InterruptedException {
        HyperLinkPage hlp=new HyperLinkPage(driver);
        hlp.Element();
        hlp.HyperLink();
        hlp.GoToDashBoard();
        hlp.FindUrl();
        hlp.Broken();
        hlp.DuplicateLink();
        hlp.CountLinks();
        hlp.CountLayoutLinks();
    }

    @Test(priority=10)
    public void Waits()
    {
        WaitsPage wp=new WaitsPage(driver);
        wp.Element();
        wp.waits();
        wp.WaitForVisibility1To10Sec();
        wp.WaitForInvisibility1To10Seconds();
        wp.WaitForClickability();
        wp.WaitForTextChange1To10Seconds();
    }

    @Test
    public void Table()  {
        TablePage tp=new TablePage(driver);
        tp.Table();
        tp.InsideTable();
       tp.gettingNameAccordingToCountry();
    }




}

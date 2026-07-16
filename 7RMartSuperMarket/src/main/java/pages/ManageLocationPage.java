package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class ManageLocationPage {
	
	public WebDriver driver;
	
	//@FindBy (xpath="//a[normalize-space()='More info' and contains(@href,'list-location')]") WebElement manageLocationPageMoreInfo;
	@FindBy(xpath="//a[contains(@class,'btn-danger') and normalize-space()='New']")WebElement newbutton;
	@FindBy(xpath="//select[@name='country_id']")WebElement country;
	@FindBy(xpath="//select[@name='state_id']")WebElement state;
	@FindBy(xpath="//input[@name='location']")WebElement location;
	@FindBy(xpath="//input[@name='delivery']")WebElement del_charge;
	@FindBy(xpath="//button[@name='create']")WebElement save;
	@FindBy(xpath="//button[@class='close']")WebElement alert;
	
	public ManageLocationPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	PageUtility pageutility = new PageUtility();
	/*public void clickManageLocation()
	{
	    pageutility.clickUsingJavaScript(driver, manageLocationPageMoreInfo);
	}*/
	public ManageLocationPage clickNew()
	{
	    pageutility.clickUsingJavaScript(driver, newbutton);
		return this;
	}
	public ManageLocationPage inputCountry(String selectcountry)
	{
		pageutility.dropDownVisibleText(country, selectcountry);
		return this;
	}
	public ManageLocationPage inputState(String selectstate)
	{
		pageutility.dropDownVisibleText(state, selectstate);
		return this;
	}
	public ManageLocationPage inputlocation(String place)
	{
		location.sendKeys(place);
		return this;
	}
	public ManageLocationPage inputDeliveryCharge(int charge)
	{
		del_charge.sendKeys(String.valueOf(charge));
		return this;
	}
	public ManageLocationPage clickSaveButton()
	{
		pageutility.clickUsingJavaScript(driver, save);
		return this;
	}
	public boolean isAlertDisplayed()
	{
		return alert.isDisplayed();
		
	}
	

}

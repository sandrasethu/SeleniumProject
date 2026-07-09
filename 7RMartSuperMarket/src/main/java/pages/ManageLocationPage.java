package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class ManageLocationPage {
	
	public WebDriver driver;
	
	@FindBy (xpath="//a[normalize-space()='More info' and contains(@href,'list-location')]") WebElement managelocation;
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
	public void clickManageLocation()
	{
	    pageutility.clickUsingJavaScript(driver, managelocation);
	}
	public void clickNew()
	{
	    pageutility.clickUsingJavaScript(driver, newbutton);
	}
	public void inputCountry(String selectcountry)
	{
		pageutility.dropDownVisibleText(country, selectcountry);
	}
	public void inputState(String selectstate)
	{
		pageutility.dropDownVisibleText(state, selectstate);
	}
	public void inputlocation(String place)
	{
		location.sendKeys(place);
	}
	public void inputDeliveryCharge(String charge)
	{
		del_charge.sendKeys(charge);
	}
	public void clickSaveButton()
	{
		pageutility.clickUsingJavaScript(driver, save);
	}
	public boolean isAlertDisplayed()
	{
		return alert.isDisplayed();
		
	}
	

}

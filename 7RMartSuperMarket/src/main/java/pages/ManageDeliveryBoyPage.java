package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class ManageDeliveryBoyPage {
	
	public WebDriver driver;
	
	//@FindBy(xpath = "//div[@class='small-box bg-info']//a[contains(@href,'list-deliveryboy')]") WebElement manageDeliveryBoyMoreInfo;
	@FindBy(xpath = "//a[@onclick='click_button(1)']") WebElement delivery_new;
	@FindBy(xpath = "//input[@id='name']") WebElement inputname;
	@FindBy(xpath = "//input[@id='email']")WebElement inputemail;
	@FindBy(xpath = "//input[@id='phone']")WebElement inputcontact;
	@FindBy(xpath="//textarea[@name='address']")WebElement inputaddress;
	@FindBy(xpath="//input[@name='username']")WebElement username;
	@FindBy(xpath ="//input[@name='password']")WebElement password;
	@FindBy(xpath = "//button[@type='submit']")WebElement save;
	@FindBy(xpath="//button[@data-dismiss='alert']")WebElement alert;
	
	PageUtility pageutility = new PageUtility();
	
	public ManageDeliveryBoyPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	/*public void clickManageDelivery()
	{
		pageutility.clickUsingJavaScript(driver, manageDeliveryBoyMoreInfo);
	}*/
	public ManageDeliveryBoyPage clickNew()
	{
		pageutility.clickUsingJavaScript(driver, delivery_new);
		return this;
	}
	public ManageDeliveryBoyPage  entername(String name)
	{
		inputname.sendKeys(name);
		return this;
	}
	public ManageDeliveryBoyPage  enterEmail(String email)
	{
		inputemail.sendKeys(email);
		return this;
	}
	public ManageDeliveryBoyPage  enterContact(double contact)
	{
		inputcontact.sendKeys(String.valueOf(contact));
		return this;
	}
	public ManageDeliveryBoyPage  enterAddress(String add)
	{
		inputaddress.sendKeys(add);
		return this;
	}
	public ManageDeliveryBoyPage  enterUsername(String user)
	{
		username.sendKeys(user);
		return this;
	}
	public ManageDeliveryBoyPage  enterPassword(String pass)
	{
		password.sendKeys(pass);
		return this;
	}
	public ManageDeliveryBoyPage  clickSave()
	{
		pageutility.clickUsingJavaScript(driver, save);
		return this;
	}
	public boolean isAlertdisplayed()
	{
		return alert.isDisplayed();
	}
}

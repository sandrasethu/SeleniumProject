package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class ManageDeliveryBoyPage {
	
	public WebDriver driver;
	
	@FindBy(xpath = "//div[@class='small-box bg-info']//a[contains(@href,'list-deliveryboy')]") WebElement deliveryboy;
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
	
	public void clickManageDelivery()
	{
		pageutility.clickUsingJavaScript(driver, deliveryboy);
	}
	public void clickNew()
	{
		pageutility.clickUsingJavaScript(driver, delivery_new);
	}
	public void entername(String name)
	{
		inputname.sendKeys(name);
	}
	public void enterEmail(String email)
	{
		inputemail.sendKeys(email);
	}
	public void enterContact(String contact)
	{
		inputcontact.sendKeys(contact);
	}
	public void enterAddress(String add)
	{
		inputaddress.sendKeys(add);
	}
	public void enterUsername(String user)
	{
		username.sendKeys(user);
	}
	public void enterPassword(String pass)
	{
		password.sendKeys(pass);
	}
	public void clickSave()
	{
		pageutility.clickUsingJavaScript(driver, save);
	}
	public boolean isAlertdisplayed()
	{
		return alert.isDisplayed();
	}
}

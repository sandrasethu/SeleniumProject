package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class AdminPage {
	
	public WebDriver driver;
	
	@FindBy(xpath="//a[contains(.,'More info') and contains(@href,'list-admin')]") WebElement admin;
	@FindBy(xpath=("//a[contains(@class,'btn-danger')]")) WebElement input;
	@FindBy(xpath=("//input[@name='username']")) WebElement username;
	@FindBy(xpath=("//input[@name='password']")) WebElement password;
	@FindBy(xpath=("//select[@name='user_type']")) WebElement usertype;
	@FindBy(xpath="//button[@name='Create']")WebElement save;
	@FindBy(xpath="//button[@class='close']")WebElement alert;
	
    public AdminPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
    
    public void clickAdminUsers()
    {
    	admin.click();
    }
    public void clickNew()
    {
    	input.click();
    }
    public void dropdownClick()
    {
    	usertype.click();
    }
    public void inputUsername(String usernamevalue)
    {
    	username.sendKeys(usernamevalue);
    }
    
    public void inputPassword(String passwordvalue)
    {
    	password.sendKeys(passwordvalue);
    }
    PageUtility utility = new PageUtility();
    public void selectUser(String uservalue)
    {
    	utility.dropDownVisibleText(usertype, uservalue);
    }
    public void clickSave()
    {
    	save.click();
    }
    public boolean isAlertDisplayed()
    {
    	return alert.isDisplayed();
    }
 

}

package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.FileUploadUtility;
import utilities.PageUtility;

public class ManageCatogoryPage {
	public WebDriver driver;
	
	@FindBy(xpath="//p[text()='Category']/parent::a")WebElement catogory;
	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement cat_new;
	@FindBy(xpath="//input[@name='category']")WebElement inputcategory;
	@FindBy(xpath="//li[@id='1-selectable']")WebElement selectbox;
	@FindBy(xpath="//input[@name='main_img']")WebElement upload;
	@FindBy(xpath="//button[@name='create']")WebElement cat_save;
	
	public ManageCatogoryPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	PageUtility pageutility = new PageUtility();
	public void clickManageCatogory()
	{
	    pageutility.clickUsingJavaScript(driver, catogory);
	}
	public void clickNew()
	{
		pageutility.clickUsingJavaScript(driver, cat_new);
	}
	public void enterCatogory(String typecat)
	{
		inputcategory.sendKeys(typecat);
		
	}
	public void clickSelectBox()
	{
		pageutility.clickUsingJavaScript(driver, selectbox);
	}
	FileUploadUtility fileupload = new FileUploadUtility();

	public void uploadFile()
	{
		fileupload.fileUploadUsingSendKeys(upload,constant.Constant.IMAGEPATH);
	}
	public void clickSave()
	{
		pageutility.clickUsingJavaScript(driver, cat_save);
	}
	

}

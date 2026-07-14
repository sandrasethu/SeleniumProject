package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.FileUplaodUtility;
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
	PageUtility page = new PageUtility();
	public void clickManageCatogory()
	{
		page.clickUsingJavaScript(driver, catogory);
	}
	public void clickNew()
	{
		page.clickUsingJavaScript(driver, cat_new);
	}
	public void enterCatogory(String typecat)
	{
		inputcategory.sendKeys(typecat);
		
	}
	public void clickSelectBox()
	{
		page.clickUsingJavaScript(driver, selectbox);
	}
	FileUplaodUtility fileupload = new FileUplaodUtility();

	public void uploadFile()
	{
		fileupload.fileUploadUsingSendKeys(upload,constant.Constant.IMAGEPATH);
	}
	public void clickSave()
	{
		page.clickUsingJavaScript(driver, cat_save);
	}
	

}

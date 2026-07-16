package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class ManageNewsPage {
	
	public WebDriver driver;
	
	//@FindBy(xpath="//a[contains(@class,'small-box-footer') and contains(@href,'list-news')]")WebElement manageNewsMoreInfo;
	@FindBy(xpath="//a[contains(@class,'btn-danger') and contains(@href,'news/add')]")WebElement addnews;
	@FindBy(xpath="//textarea[@id='news']")WebElement inputnews;
	@FindBy(xpath="//button[@type='submit']")WebElement save;
	@FindBy(xpath="//i[@class='icon fas fa-check']")WebElement alertnews;
	
	public ManageNewsPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	PageUtility pageutility = new PageUtility();
	/*public void clickNews()
	{
	    pageutility.clickUsingJavaScript(driver, news);
	}*/
	public ManageNewsPage clickAddNews()
	{
		addnews.click();
		return this;
	}
	public ManageNewsPage enterNews(String news)
	{
		inputnews.sendKeys(news);
		return this;
	}
	public ManageNewsPage clickSave()
	{
		save.click();
		return this;
	}
	public boolean isAlertDisplayed()
    {
    	return alertnews.isDisplayed();
    }

}
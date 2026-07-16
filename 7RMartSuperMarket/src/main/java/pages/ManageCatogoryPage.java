package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.FileUplaodUtility;
import utilities.PageUtility;
import utilities.WaitUtility;

public class ManageCatogoryPage {
	public WebDriver driver;

	// @FindBy(xpath="//p[text()='Category']/parent::a")WebElement
	// manageCatogoryPageMoreInfo;
	@FindBy(xpath = "//a[@onclick='click_button(1)']")
	WebElement cat_new;
	@FindBy(xpath = "//input[@name='category']")
	WebElement inputcategory;
	@FindBy(xpath = "//li[@id='1-selectable']")
	WebElement selectbox;
	@FindBy(xpath = "//input[@name='main_img']")
	WebElement upload;
	@FindBy(xpath = "//button[@name='create']")
	WebElement cat_save;
	@FindBy(xpath = "//button[@data-dismiss='alert']")
	WebElement alert;

	public ManageCatogoryPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	PageUtility page = new PageUtility();

	/*
	 * public void clickManageCatogory() { page.clickUsingJavaScript(driver,
	 * manageCatogoryPageMoreInfo); }
	 */
	public ManageCatogoryPage clickNew() {
		page.clickUsingJavaScript(driver, cat_new);
		return this;
	}

	public ManageCatogoryPage enterCatogory(String typecat) {
		inputcategory.sendKeys(typecat);
		return this;

	}

	public ManageCatogoryPage clickSelectBox() {
		page.clickUsingJavaScript(driver, selectbox);
		return this;
	}

	FileUplaodUtility fileupload = new FileUplaodUtility();

	public ManageCatogoryPage uploadFile() {
		fileupload.fileUploadUsingSendKeys(upload, constant.Constant.IMAGEPATH);
		return this;
	}

	public ManageCatogoryPage clickSave() {
		page.clickUsingJavaScript(driver, cat_save);
		return this;
	}

	public boolean isAlertDisplayed() {

		return alert.isDisplayed();
	}

}

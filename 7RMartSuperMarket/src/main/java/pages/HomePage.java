package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;
import utilities.WaitUtility;

public class HomePage {

	public WebDriver driver;
	@FindBy(xpath = "//a[contains(@class,'small-box-footer') and contains(@href,'list-news')]")
	WebElement manageNewsMoreInfo;
	@FindBy(xpath = "//a[normalize-space()='More info' and contains(@href,'list-location')]")
	WebElement manageLocationPageMoreInfo;
	@FindBy(xpath = "//p[text()='Category']/ancestor::div[contains(@class,'small-box')]//a")
	WebElement manageCatogoryPageMoreInfo;
	@FindBy(xpath = "//div[@class='small-box bg-info']//a[contains(@href,'list-deliveryboy')]")
	WebElement manageDeliveryBoyMoreInfo;

	@FindBy(xpath = "//a[@data-toggle='dropdown']")
	WebElement admin;
	@FindBy(xpath = "//a[contains(@href,'logout') and contains(@class,'dropdown-item')]")
	WebElement logout;
	@FindBy(xpath = "//button[@type='submit']")
	WebElement signin;

	public HomePage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	PageUtility pageutility = new PageUtility();
	WaitUtility wait = new WaitUtility();

	public ManageNewsPage clickonMangeNewsMoreInfo() {
		pageutility.clickUsingJavaScript(driver, manageNewsMoreInfo);
		return new ManageNewsPage(driver);
	}

	public ManageLocationPage clickManageLocation() {
		wait.waitForElementToBeClickable(driver, manageLocationPageMoreInfo);
		pageutility.clickUsingJavaScript(driver, manageLocationPageMoreInfo);
		return new ManageLocationPage(driver);
	}

	public ManageCatogoryPage clickManageCatogory() {
		wait.waitForElementToBeClickable(driver, manageCatogoryPageMoreInfo);
		pageutility.clickUsingJavaScript(driver, manageCatogoryPageMoreInfo);
		return new ManageCatogoryPage(driver);
	}

	public ManageDeliveryBoyPage clickManageDelivery() {
		pageutility.clickUsingJavaScript(driver, manageDeliveryBoyMoreInfo);
		return new ManageDeliveryBoyPage(driver);
	}

	public void clickOnAdminButton() {
		admin.click();

	}

	public void clickOnLogoutButton() {
		wait.waitForElementToBeClickable(driver, logout);
		logout.click();

	}

	public boolean isLoginPageDisplayed() {
		return signin.isDisplayed();
	}

}

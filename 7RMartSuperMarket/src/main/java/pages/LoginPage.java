package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;

	@FindBy(xpath = "//input[@name='username']")
	WebElement username;
	@FindBy(xpath = "//input[@type='password']")
	WebElement password;
	@FindBy(xpath = "//button[@type='submit']")
	WebElement button;
	@FindBy(xpath = "//p[text()='Dashboard']")
	WebElement dashboard;
	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")
	WebElement alert;
	@FindBy(xpath = "//li[@class='breadcrumb-item']")
	WebElement loginsuccess;
	@FindBy(xpath = "//label[@for='remember']")
	WebElement logoutsuccess;

	public LoginPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public LoginPage enterUsername(String usernamevalue) {
		username.sendKeys(usernamevalue);
		return this;
	}

	public LoginPage enterPassword(String passwordvalue) {

		password.sendKeys(passwordvalue);
		return this;

	}

	public HomePage signIn() {
		button.click();
		return new HomePage(driver);

	}

	public boolean isAlertDisplayed() {
		return loginsuccess.isDisplayed();
	}

	public boolean isAlertDisplayed2() {
		return logoutsuccess.isDisplayed();
	}

}

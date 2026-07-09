package testScript;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageLocationPage;
import utilities.ExcelUtility;

public class ManageLocationTest {
	public WebDriver driver;
	
	@Test
	
	public void userIsAbletoAddLocationDetails() throws IOException
	{
		String usernamevalue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(passwordvalue);
		loginpage.enterUsername(usernamevalue);
		loginpage.signIn();
		ManageLocationPage location = new ManageLocationPage(driver);
		location.clickManageLocation();
		location.clickNew();
		String country = ExcelUtility.getStringData(1, 0, "location");
		String state = ExcelUtility.getStringData(1, 1, "location");
		String place = ExcelUtility.getStringData(1, 2, "location");
		int dcharge =ExcelUtility.getIntegerData(1, 3,"location");
		location.inputCountry(country);
		location.inputState(state);
		location.inputlocation(place);
		location.inputDeliveryCharge(String.valueOf((int)dcharge));
		location.clickSaveButton();
		location.isAlertDisplayed();
		
		
	}

}

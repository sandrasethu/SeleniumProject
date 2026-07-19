package testScript;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageLocationPage;
import utilities.ExcelUtility;
import utilities.FakerUtility;

public class ManageLocationTest extends Base{
	HomePage homepage;
	ManageLocationPage location;
	
	@Test(retryAnalyzer = retry.Retry.class,description = "Manage Location")
	
	public void userIsAbletoAddLocationDetails() throws IOException
	{
		String usernamevalue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue);
		//loginpage.enterUsername(usernamevalue);
		homepage=loginpage.signIn();
		//ManageLocationPage location = new ManageLocationPage(driver);
		location=homepage.clickManageLocation();
		String country = ExcelUtility.getStringData(1, 0, "location");
		String state = ExcelUtility.getStringData(1, 1, "location");
		String place = ExcelUtility.getStringData(1, 2, "location");
		int dcharge =ExcelUtility.getIntegerData(1, 3,"location");
		location.clickNew().inputCountry(country).inputState(state).inputlocation(place).inputDeliveryCharge(dcharge).clickSaveButton();
		/*location.inputCountry(country);
		location.inputState(state);
		location.inputlocation(place);
		location.inputDeliveryCharge(String.valueOf((int)dcharge));
		location.clickSaveButton();*/
		boolean alert = location.isAlertDisplayed();
		Assert.assertTrue(alert,Constant.MANAGELOCATION);
		
		
	}

}

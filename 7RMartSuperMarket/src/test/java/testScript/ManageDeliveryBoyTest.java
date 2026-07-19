package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageDeliveryBoyPage;
import utilities.ExcelUtility;

public class ManageDeliveryBoyTest extends Base {
	HomePage homepage;
	ManageDeliveryBoyPage delivery;
	@Test (retryAnalyzer = retry.Retry.class,description = "Manage Delivery Boy Page")
	
	public void verifyUserIsAbletoClickAndSaveDeliveryBoyDetails() throws IOException
	{
		String usernamevalue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(passwordvalue).enterUsername(usernamevalue);
		//loginpage.enterUsername(usernamevalue);
		homepage=loginpage.signIn();	
		//ManageDeliveryBoyPage deliveryboy=new ManageDeliveryBoyPage(driver);
		String name = ExcelUtility.getStringData(1,0,"deliveryboy");
	    String email = ExcelUtility.getStringData(1,1,"deliveryboy");
	    double contact = ExcelUtility.getDoubleData(1, 2, "deliveryboy");
	    String address = ExcelUtility.getStringData(1,3,"deliveryboy");
	    String username = ExcelUtility.getStringData(1,4,"deliveryboy");
	    String password = ExcelUtility.getStringData(1,5,"deliveryboy");
	    delivery=homepage.clickManageDelivery();
		delivery.clickNew().entername(name).enterEmail(email).enterContact(contact).enterAddress(address).enterUsername(username).enterPassword(password).clickSave();
	    /*deliveryboy.entername(name);
	    deliveryboy.enterEmail(email);
	    deliveryboy.enterContact(String.valueOf((long)contact));
	    deliveryboy.enterAddress(address);
	    deliveryboy.enterUsername(username);
	    deliveryboy.enterPassword(password);
	    deliveryboy.clickSave();*/
	    boolean alert = delivery.isAlertdisplayed();
		Assert.assertTrue(alert,Constant.MANAGEDELIVERYBOY);
	}

}

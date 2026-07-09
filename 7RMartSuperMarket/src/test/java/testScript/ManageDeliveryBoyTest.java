package testScript;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageDeliveryBoyPage;
import utilities.ExcelUtility;

public class ManageDeliveryBoyTest extends Base {
	@Test
	
	public void verifyUserIsAbletoClickAndSaveDeliveryBoyDetails() throws IOException
	{
		String usernamevalue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(passwordvalue);
		loginpage.enterUsername(usernamevalue);
		loginpage.signIn();	
		ManageDeliveryBoyPage deliveryboy=new ManageDeliveryBoyPage(driver);
		deliveryboy.clickManageDelivery();
		deliveryboy.clickNew();
		String name = ExcelUtility.getStringData(1,0,"deliveryboy");
	    String email = ExcelUtility.getStringData(1,1,"deliveryboy");
	    double contact = ExcelUtility.getDoubleData(1, 2, "deliveryboy");
	    String address = ExcelUtility.getStringData(1,3,"deliveryboy");
	    String username = ExcelUtility.getStringData(1,4,"deliveryboy");
	    String password = ExcelUtility.getStringData(1,5,"deliveryboy");
	    deliveryboy.entername(name);
	    deliveryboy.enterEmail(email);
	    deliveryboy.enterContact(String.valueOf((long)contact));
	    deliveryboy.enterAddress(address);
	    deliveryboy.enterUsername(username);
	    deliveryboy.enterPassword(password);
	    deliveryboy.clickSave();
	    deliveryboy.isAlertdisplayed();
	}

}

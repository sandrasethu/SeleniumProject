package testScript;



import java.io.IOException;

import org.testng.annotations.Test;

import constant.IMAGE_PATH;
import pages.LoginPage;
import pages.ManageCatogoryPage;
import utilities.ExcelUtility;
import utilities.FakerUtility;

public class ManageCatogoryTest extends Base{
	@Test
	
	public void verifyUserIsAbeleToClickAndUpload() throws IOException 
	{
		String usernamevalue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "loginpage");
		//String category = ExcelUtility.getStringData(1, 0, "category");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(passwordvalue);
		loginpage.enterUsername(usernamevalue);
		loginpage.signIn();		
		ManageCatogoryPage manage = new ManageCatogoryPage(driver);
		FakerUtility faker = new FakerUtility();
		String category=faker.generateCategory();
		manage.clickManageCatogory();
		manage.clickNew();
		manage.enterCatogory(category);
		manage.clickSelectBox();
		manage.uploadFile();
		manage.clickSave();
	}
	

}

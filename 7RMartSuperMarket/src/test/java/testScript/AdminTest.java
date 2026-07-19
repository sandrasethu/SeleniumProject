package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.AdminPage;
import pages.LoginPage;
import utilities.ExcelUtility;


public class AdminTest extends Base {
	@Test
	
	public void verifyUserIsAbleToClickAdminUsers() throws IOException
	{
		String usernamevalue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(passwordvalue);
		loginpage.enterUsername(usernamevalue);
		loginpage.signIn();		
		AdminPage adminuser = new AdminPage(driver);
		adminuser.clickAdminUsers();
		adminuser.clickNew();
		String inputusername = ExcelUtility.getStringData(1, 0, "admin");
		String inputpassword = ExcelUtility.getStringData(1, 1, "admin");
		String selectuser = ExcelUtility.getStringData(1, 2, "admin");
		adminuser.inputUsername(inputusername);
		adminuser.inputPassword(inputpassword);
		adminuser.dropdownClick();		
		adminuser.selectUser(selectuser);
		adminuser.clickSave();
		boolean alertpage=adminuser.isAlertDisplayed();
		Assert.assertTrue(alertpage,Constant.ADMINUSERS);
		
	}

}

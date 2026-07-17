package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;


public class LoginTest extends Base{
	HomePage homepage;
	@Test(groups= {"regression"},description ="Login Page")
	
	public void verifyUserIsAbleToLoginWithvalidcredentials() throws IOException
	{
		String usernamevalue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(usernamevalue).enterPassword(passwordvalue);
		//loginpage.enterUsername(passwordvalue);
		homepage=loginpage.signIn();		
	}
	
	
	@Test
	
	public void verifyUserIsAbleToLoginWithWrongUsername() throws IOException
	{
		
		String usernamevalue = ExcelUtility.getStringData(2, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(2, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(usernamevalue).enterPassword(passwordvalue);
		//loginpage.enterUsername(passwordvalue);
		homepage=loginpage.signIn();
		
	}
	@Test
	
	public void verifyUserIsAbleToLoginWithWrongPassword() throws IOException
	{
		
		String usernamevalue = ExcelUtility.getStringData(3, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(3, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(usernamevalue).enterPassword(passwordvalue);
		//loginpage.enterUsername(passwordvalue);
		homepage=loginpage.signIn();
		
		
	}
	@Test
	
	public void verifyUserIsAbleToLoginWithWrongCredentials() throws IOException
	{
		String usernamevalue = ExcelUtility.getStringData(4, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(4, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(usernamevalue).enterPassword(passwordvalue);
		//loginpage.enterUsername(passwordvalue);
		homepage=loginpage.signIn();
		
	}

}

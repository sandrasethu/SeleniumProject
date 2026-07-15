package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends Base{
	@Test(description = "managing news")
	
	public void verifyUserIsAbleToClickNews() throws IOException
	{
		String usernamevalue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "loginpage");
		String newsinput = ExcelUtility.getStringData(1, 0, "news");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(passwordvalue);
		loginpage.enterUsername(usernamevalue);
		loginpage.signIn();		
		ManageNewsPage manage = new ManageNewsPage(driver);
		manage.clickNews();
		manage.clickAddNews();
		manage.enterNews(newsinput);
		manage.clickSave();
		boolean alert = manage.isAlertDisplayed();
		Assert.assertTrue(alert);
		
	}

}

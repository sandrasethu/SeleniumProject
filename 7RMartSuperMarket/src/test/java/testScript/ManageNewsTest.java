package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends Base{
	HomePage homepage;
	ManageNewsPage news;
	@Test(description = "managing news")
	
	public void verifyUserIsAbleToClickNews() throws IOException
	{
		String usernamevalue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "loginpage");
		String newsinput = ExcelUtility.getStringData(1, 0, "news");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue);
		//loginpage.enterUsername(usernamevalue);
		homepage=loginpage.signIn();		
		//ManageNewsPage manage = new ManageNewsPage(driver);
		news=homepage.clickonMangeNewsMoreInfo();
		news.clickAddNews().enterNews(newsinput).clickSave();
		//news.enterNews(newsinput);
		//manage.clickSave();
		boolean alert = news.isAlertDisplayed();
		Assert.assertTrue(alert,Constant.MANAGENEWS);
		
	}

}

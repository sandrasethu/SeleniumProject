package testScript;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.HomePage;
import pages.LoginPage;


public class LogOutTest extends Base {
	HomePage homepage;
	
	@Test (retryAnalyzer = retry.Retry.class,description = "Logout Page")
	
	public void VerifyUserCanLogoutSuccessfulluFromDashBoard()
	{
		String usernamevalue="admin";
		String passwordvalue ="admin";
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue);
		//loginpage.enterUsername(passwordvalue);
		//loginpage.signIn();
		homepage = loginpage.signIn();
		HomePage logout = new HomePage(driver);
		logout.clickOnAdminButton();
		logout.clickOnLogoutButton();
		//logout.clickOnLogoutButton();
		boolean alert = logout.isLoginPageDisplayed();
		Assert.assertTrue(alert,Constant.LOGOUT);
	}


}

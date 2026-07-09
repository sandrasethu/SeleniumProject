package testScript;

import org.testng.annotations.Test;

import pages.LogOutPage;
import pages.LoginPage;


public class LogOutTest extends Base {
	
	@Test
	
	public void VerifyUserCanLogoutSuccessfulluFromDashBoard()
	{
		String usernamevalue="admin";
		String passwordvalue ="admin";
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(usernamevalue);
		loginpage.enterUsername(passwordvalue);
		loginpage.signIn();
		LogOutPage logout = new LogOutPage(driver);
		logout.clickOnAdminButton();
		logout.clickOnLogoutButton();
		logout.clickOnLogoutButton();
		logout.isLoginPageDisplayed();
		
	}


}

package testScript;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageCatogoryPage;
import utilities.ExcelUtility;
import utilities.FakerUtility;

public class ManageCatogoryTest extends Base {
	HomePage homepage;
	ManageCatogoryPage catogory;

	@Test(description = "Manage Catogory")

	public void verifyUserIsAbeleToClickAndUpload() throws IOException {
		String usernamevalue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "loginpage");
		// String category = ExcelUtility.getStringData(1, 0, "category");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterPassword(passwordvalue).enterUsername(usernamevalue);
		// loginpage.enterUsername(usernamevalue);
		homepage = loginpage.signIn();
		// ManageCatogoryPage manage = new ManageCatogoryPage(driver);
		FakerUtility faker = new FakerUtility();
		String category = faker.generateCategory();
		catogory = homepage.clickManageCatogory();
		catogory.clickNew().enterCatogory(category).clickSelectBox().uploadFile().clickSave();
		// manage.clickSelectBox();
		// manage.uploadFile();
		// manage.clickSave();
		boolean alert = catogory.isAlertDisplayed();
		Assert.assertTrue(alert,Constant.MANAGECATOGORY);
	}

}

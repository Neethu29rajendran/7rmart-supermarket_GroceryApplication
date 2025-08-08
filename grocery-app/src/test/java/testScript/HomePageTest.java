package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.TestNgBaseClass;
import constant.Messages;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class HomePageTest extends TestNgBaseClass {
	LoginPage loginPage = new LoginPage(driver);
	HomePage homePage;

	@Test
	public void verifyUserIsAbleToSuccessfullyLogOut() throws IOException {
		String userName = ExcelUtility.getStringData(1, 0, "LoginPage");
		String password = ExcelUtility.getStringData(1, 1, "LoginPage");
		loginPage.enterUserName(userName).enterPassWord(password);
		homePage = loginPage.clickSignInButton();
		homePage.clickAdminIconForLogOut();
		loginPage = homePage.clickLogoutLink();
		String expected = "7rmart supermarket";
		String actual = loginPage.titleText();
		Assert.assertEquals(actual, expected, Messages.LOGOUTERROR);
	}

}

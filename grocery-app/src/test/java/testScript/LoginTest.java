package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import baseClass.TestNgBaseClass;
import constant.Messages;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends TestNgBaseClass {
	LoginPage loginPage = new LoginPage(driver);
	HomePage homepage;

	@Test(priority = 1, description = "Verifying user login with valid credentials", retryAnalyzer = retry.Retry.class, groups = {
			"smoke" })
	public void verifyUserIsAbleToLoginWithValidUserNameAndPassword() throws IOException {
		String userName = ExcelUtility.getStringData(1, 0, "LoginPage");
		String password = ExcelUtility.getStringData(1, 1, "LoginPage");
		loginPage.enterUserName(userName).enterPassWord(password);
		homepage = loginPage.clickSignInButton();
		boolean dashboardDisplay = loginPage.isDashboardDisplayed();
		Assert.assertTrue(dashboardDisplay, Messages.VALIDCREDENTIALERROR);
	}

	@Test(priority = 2, description = "Verifying user login with valid username and invalid password")
	public void VerifyUserIsAbleTOLoginWithValidUserNameAndInvalidPassword() throws IOException {
		String userName = ExcelUtility.getStringData(2, 0, "LoginPage");
		String password = ExcelUtility.getStringData(2, 1, "LoginPage");
		loginPage.enterUserName(userName).enterPassWord(password).clickSignInButton();
		String expected = "7rmart supermarket";
		String actual = loginPage.titleText();// tab title or page heading or text from page?
		Assert.assertEquals(actual, expected, Messages.INVALIDCREDENTIALPASSWORDERROR);
	}

	@Test(priority = 3, description = "Verifying user login with Invalid username and invalid password")
	public void verifyWhetherUserIsAbleToLoginWithInvalidUsernameAndValidPassword() throws IOException {
		String userName = ExcelUtility.getStringData(3, 0, "LoginPage");
		String password = ExcelUtility.getStringData(3, 1, "LoginPage");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUserName(userName).enterPassWord(password).clickSignInButton();
		String expected = "7rmart supermarket";
		String actual = loginPage.titleText();
		Assert.assertEquals(actual, expected, Messages.INVALIDCREDENTIALUSERNAMEERROR);

	}

	@Test(priority = 4, description = "Verifying user login with Invalid credentials", groups = {
			"smoke" }, dataProvider = "loginProvider")
	public void verifyWhetherUserIsAbleToLoginWithInvalidCredential(String userName, String password)
			throws IOException {
		// String userName = ExcelUtility.getStringData(4, 0, "LoginPage");
		// String password = ExcelUtility.getStringData(4, 1, "LoginPage");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUserName(userName).enterPassWord(password).clickSignInButton();
		String expected = "7rmart supermarket";
		String actual = loginPage.titleText();
		Assert.assertEquals(actual, expected, Messages.INVALIDCREDENTIALUSERNAMEPASSWORDERROR);

	}

	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException {
		return new Object[][] { new Object[] { "admin@123", "admin123" }, new Object[] { "123", "123" },
				// new Object[] {ExcelUtility.getStringData(3,
				// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
		};
	}
}

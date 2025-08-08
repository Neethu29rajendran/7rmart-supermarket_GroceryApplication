package testScript;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.TestNgBaseClass;
import constant.Messages;
import pages.AdminUsersPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends TestNgBaseClass {
	LoginPage loginPage = new LoginPage(driver);
	ManageNewsPage managenewspage;
	HomePage homePage;

	@Test(priority = 1)
	public void verifyUserIsAbleToAddNews() throws IOException {

		String userName = ExcelUtility.getStringData(1, 0, "LoginPage");
		String password = ExcelUtility.getStringData(1, 1, "LoginPage");
		loginPage.enterUserName(userName).enterPassWord(password);
		homePage = loginPage.clickSignInButton();
		managenewspage = homePage.clickOnManageNewsTile();
		managenewspage.clickOnAddNewsButon();
		String news = ExcelUtility.getStringData(0, 0, "AddNews");
		managenewspage.addNewNews(news).clickOnSaveNewsButton();
		Assert.assertTrue(managenewspage.alertPresent(), Messages.NEWNEWSERROR);

	}

	@Test(priority = 2)
	public void verifyUserIsAbleToSearchNews() throws IOException {

		String userName = ExcelUtility.getStringData(1, 0, "LoginPage");
		String password = ExcelUtility.getStringData(1, 1, "LoginPage");
		loginPage.enterUserName(userName).enterPassWord(password);
		homePage = loginPage.clickSignInButton();

		managenewspage = homePage.clickOnManageNewsTile();
		managenewspage.clickOnManageNewsSearchButon();
		String news = ExcelUtility.getStringData(0, 0, "SearchManageNews");
		managenewspage.enterNewsToSearch(news).clickOnSearchButton();
		Assert.assertTrue(managenewspage.isnewTablePresent(), Messages.SEARCHNEWSERROR);

	}

}

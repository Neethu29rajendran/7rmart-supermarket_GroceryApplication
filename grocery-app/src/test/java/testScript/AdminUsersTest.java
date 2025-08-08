package testScript;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.PublicKey;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.TestNgBaseClass;
import constant.Constants;
import constant.Messages;
import pages.AdminUsersPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;
import utilities.FakerUtility;
import utilities.PageUtility;

public class AdminUsersTest extends TestNgBaseClass {
	LoginPage loginPage = new LoginPage(driver);
	HomePage homePage;
	AdminUsersPage adminUsersPage;
	

	@Test(priority = 1)
	public void verifyUserIsAbleToAddNewUser() throws IOException {
		
		String userName = ExcelUtility.getStringData(1, 0, "LoginPage");
		String password = ExcelUtility.getStringData(1, 1, "LoginPage");
		loginPage.enterUserName(userName).enterPassWord(password);
		homePage = loginPage.clickSignInButton();

		adminUsersPage=homePage.clickOnAdminUserTile();
		adminUsersPage.clickNewButton();
		FakerUtility fakerUtility = new FakerUtility();
		// String newuserName = ExcelUtility.getStringData(1, 0, "AddNewUser");
		// String newpassword = ExcelUtility.getStringData(1, 1, "AddNewUser");
		String newuserName = fakerUtility.createRandomUserName();
		String newpassword = fakerUtility.createRandomPassword();
		adminUsersPage.enterUserName(newuserName).enterPassword(newpassword).selectUserType().clickSaveButton();
		 Assert.assertTrue(adminUsersPage.isCrossbuttonDisplayed(), Messages.ADDNEWUSERERROR);
	}

	@Test(priority = 1)
	public void verifyUserIsAbleToSearchAUser() throws IOException {
		
		String userName = ExcelUtility.getStringData(1, 0, "LoginPage");
		String password = ExcelUtility.getStringData(1, 1, "LoginPage");
		loginPage.enterUserName(userName).enterPassWord(password);
		homePage=loginPage.clickSignInButton();
		adminUsersPage=homePage.clickOnAdminUserTile();
		adminUsersPage.clickSeach();
		String searchUser = ExcelUtility.getStringData(1, 0, "SearchUser");
		adminUsersPage.enterUserNameToTextBox(searchUser).clickSearchButton();
		String actual=adminUsersPage.searchNewuserAssert();
		String expected=searchUser;
		Assert.assertEquals(actual, expected,Messages.SEARCHAUSERERROR); 
	}
	
	@Test(priority = 1)
	public void verifyUserIsAbleToClickOnResetButton() throws IOException {
		
		String userName = ExcelUtility.getStringData(1, 0, "LoginPage");
		String password = ExcelUtility.getStringData(1, 1, "LoginPage");
		loginPage.enterUserName(userName).enterPassWord(password);
		loginPage.clickSignInButton();
		String resetCheck=ExcelUtility.getStringData(1, 0, "ResetPage");
		homePage=loginPage.clickSignInButton();
		adminUsersPage=homePage.clickOnAdminUserTile();
		adminUsersPage.clickResetButton();
		String actual=adminUsersPage.isAdminUserDisplayed();
		String expected=resetCheck;
		Assert.assertEquals(actual, expected,Messages.RESETERROR);
		
		
	}
	
	}

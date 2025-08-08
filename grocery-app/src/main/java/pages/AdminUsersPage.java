package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import constant.Constants;
import utilities.PageUtility;
import utilities.WaitUtility;

public class AdminUsersPage {

	public WebDriver driver;

	public AdminUsersPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@onClick='click_button(1)']")
	WebElement newUser;
	@FindBy(id = "username")
	WebElement userName;
	@FindBy(id = "password")
	WebElement password;
	@FindBy(id = "user_type")
	WebElement userTypedropDown;
	@FindBy(name = "Create")
	WebElement saveButton;
	@FindBy(xpath = "//a[@onclick='click_button(2)']")
	WebElement seachBox;
	@FindBy(id = "un")
	WebElement searchUserName;
	@FindBy(name = "Search")
	WebElement searchButtonElement;
	@FindBy(xpath = "//a[@class='btn btn-rounded btn-warning']")
	WebElement resetButton;
	@FindBy(xpath = "//button[@class='close']")
	WebElement crossButton;
	@FindBy(xpath = "//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]")
	WebElement searchNewuserAssert;
	@FindBy(xpath = "//h1[text()='Admin Users']")
	WebElement adminUserText;

	public AdminUsersPage clickNewButton() {
		newUser.click();
		return this;
	}

	public AdminUsersPage enterUserName(String newUsername) {
		userName.sendKeys(newUsername);
		return this;
	}

	public AdminUsersPage enterPassword(String newPassword) {
		password.sendKeys(newPassword);
		return this;
	}

	public AdminUsersPage selectUserType() {
		PageUtility pageUtility = new PageUtility();
		pageUtility.selectDropdownWithVisibleText(userTypedropDown, Constants.DROPDOWNVALUE);
		return this;

	}

	public AdminUsersPage clickSaveButton() {
		WaitUtility waitUtility = new WaitUtility();
		waitUtility.waitUntilClickable(driver, saveButton);
		saveButton.click();
		return this;
	}

	public AdminUsersPage clickSeach() {
		seachBox.click();
		return this;
	}

	public AdminUsersPage enterUserNameToTextBox(String searchUser) {
		searchUserName.sendKeys(searchUser);
		return this;
	}

	public AdminUsersPage clickSearchButton() {
		searchButtonElement.click();
		return this;

	}

	public AdminUsersPage clickResetButton() {
		resetButton.click();
		return this;
	}

	public boolean isCrossbuttonDisplayed() {
		return crossButton.isDisplayed();

	}

	public String isAdminUserDisplayed() {
		String assertadminUserText = adminUserText.getText();
		return assertadminUserText;
	}

	public String searchNewuserAssert() {
		String assertTextString = searchNewuserAssert.getText();
		return assertTextString;
	}

}

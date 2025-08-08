package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//img[@class='img-circle']")
	WebElement adminLogoutIcon;
	@FindBy(linkText = "Logout")
	WebElement logOut;
	@FindBy(xpath = "//a[text()='More info '][1]")
	WebElement moreInfoLink;
	@FindBy(xpath = "(//a[text()='More info '])[7]")
	WebElement manageNewsInfo;

	public HomePage clickAdminIconForLogOut() {
		adminLogoutIcon.click();
		return this;
	}

	public LoginPage clickLogoutLink() {
		logOut.click();
		return new LoginPage(driver);
	}

	public AdminUsersPage clickOnAdminUserTile() {
		moreInfoLink.click();
		return new AdminUsersPage(driver);
	}

	public ManageNewsPage clickOnManageNewsTile() {
		manageNewsInfo.click();
		return new ManageNewsPage(driver);
	}

}

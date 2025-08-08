package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {

	public WebDriver driver;

	public ManageNewsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@class='btn btn-rounded btn-primary']")
	WebElement manageNewsSearchButton;
	@FindBy(xpath = "//input[@class='form-control']")
	WebElement manageNewsSearchTextBox;
	@FindBy(xpath = "//a[@class='btn btn-rounded btn-danger']")
	WebElement newNewsButton;
	@FindBy(xpath = "//button[text()='Search']")
	WebElement searchNewsButton;
	@FindBy(id = "news")
	WebElement addnews;
	@FindBy(xpath = "//button[text()='Save']")
	WebElement savenewsButton;
	@FindBy(xpath = "//i[@class='icon fas fa-check']")
	WebElement alert;
	@FindBy(xpath = "//div[@class=\"card \"]")
	WebElement newsTable;

	public ManageNewsPage clickOnManageNewsSearchButon() {
		manageNewsSearchButton.click();
		return this;
	}

	public ManageNewsPage enterNewsToSearch(String news) {
		manageNewsSearchTextBox.sendKeys(news);
		return this;

	}

	public ManageNewsPage clickOnSearchButton() {
		searchNewsButton.click();
		return this;
	}

	public ManageNewsPage clickOnAddNewsButon() {
		newNewsButton.click();
		return this;

	}

	public ManageNewsPage addNewNews(String newnews) {
		addnews.sendKeys(newnews);
		return this;
	}

	public ManageNewsPage clickOnSaveNewsButton() {
		savenewsButton.click();
		return this;
	}

	public boolean alertPresent() {
		return alert.isDisplayed();
	}

	public boolean isnewTablePresent() {
		return newsTable.isDisplayed();
	}

}

package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.util.Assert;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeNotificationsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");
	//private By notificationsTitle=By.xpath("(//div[@class='dataTables_scrollBody']//table[@id='datatable']/tbody/tr[@role='row' and @class='odd']/td[2])[1]");




	//2. Create a page constructor
	public EmployeeNotificationsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods
	@Step("...getting  Notifications page URL...")
	public String getNotificationsPageURL() {
		return eleUtil.waitForURLContainsAndFetch(10, AppConstants.EMPLOYEE_NOTIFICATIONS_PAGE_URL_FRACTION_VALUE);
	}

	@Step("...checking employee notifications page url...")
	public boolean checkEmployeeNotificationsPageURL() {
		return eleUtil.waitForURLContains(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.EMPLOYEE_NOTIFICATIONS_PAGE_URL_FRACTION_VALUE);
	}

	@Step("...clicking expandable search Icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		By searchInput=By.xpath("//input[@name='search']");
		eleUtil.doSendKeys(searchInput, searchKey);
	}

	@Step("...checking notification title displayed or not")
	public boolean checkNotificationTitleDisplayedOrNot(String title) {
		By titleXpath=By.xpath("//table/tbody/tr/td[text()='"+title+"']");
		try {
			return eleUtil.doElementIsDisplayed(titleXpath);
		}
		catch(NoSuchElementException e) {
			return false;
		}

	}
}




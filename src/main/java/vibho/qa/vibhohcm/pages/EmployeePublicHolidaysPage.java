package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeePublicHolidaysPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By expandableSearchIcon=By.className("expandable-search-label");

	
	//2. Create a page constructor
	public EmployeePublicHolidaysPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods

	@Step("...getting  Public holidays page URL...")
	public String getPublicHolidayPageURL() {
		return eleUtil.waitForURLContainsAndFetch(10, AppConstants.EMPLOYEE_PUBLIC_HOLIDAY_PAGE_URL_FRACTION_VALUE);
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

	@Step("...checking public holiday name displayed or not...")
	public String getPublicHolidayNameDisplayed(String publicHolidayName1) {
		By publicHolidayName =By.xpath("//tr[@role='row']/td[text()='"+publicHolidayName1+"']"); 
		return eleUtil.doElementGetText(publicHolidayName);
	}
	@Step("...checking public holiday name displayed or not...")
	public boolean isPublicHolidayNameDisplayed1(String publicHolidayName1) {
		try {
		By publicHolidayName =By.xpath("//tr[@role='row']/td[text()='"+publicHolidayName1+"']"); 
		return eleUtil.doElementIsDisplayed(publicHolidayName);
		}
		catch(NoSuchElementException e) {
			return false;
		}
		
	}
}



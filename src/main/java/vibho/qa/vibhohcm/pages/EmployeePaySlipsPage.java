package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeePaySlipsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");
	//private By paySlipMonth=By.xpath("//tr[@role='row' and @class='odd']/td[2]");
	 



	//2. Create a page constructor
	public EmployeePaySlipsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line

	}

	@Step("...clicking expandable search Icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		eleUtil.doSendKeys(searchBar, searchKey);
	}

	@Step("...checking pay slip month displayed or not")
	public boolean checkPaySlipMonthDisplayedOrNot(String month) {
		By paySlipMonth=By.xpath("//tr[@role='row' and @class='odd']/td[2]");
		try {
			return eleUtil.doElementIsDisplayed(paySlipMonth);
		}
		catch(NoSuchElementException e) {
			return false;
		}

	}

}

package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeOtherDocumentsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	
		private By expandableSearchIcon=By.className("expandable-search-label");
		private By searchBar=By.xpath("//input[@name='search']");
        private By documentTitle=By.xpath("//tr[@class='row_1 odd' and @role='row']/td[2]");

		//2. Create a page constructor
		public EmployeeOtherDocumentsPage(WebDriver driver) {
			this.driver=driver;
			eleUtil=new ElementUtil(driver); //for Utils add this line
		}
		//3. Create a page actions

		@Step("...clicking expandable search Icon button...")
		public void clickExpandableSearchButton() {
			eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
		}
		@Step("...entering search key in search bar...")
		public void enterSearchKeyInSearchBar(String searchKey) {
			eleUtil.doSendKeys(searchBar, searchKey);

		}
		@Step("...checking  employee claim amount displayed or not...")
		public String getEmpDocumentTitleDisplayedOrNot() {
			By empDocumentTitle=By.xpath("(//tr[@role='row']/td[2])[1]"); 
			return eleUtil.getElementAttribute(empDocumentTitle,"value");
		}
	}



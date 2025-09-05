package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminPurchaseOrdersPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");
	private By natureOfBussiness=By.xpath("//a[contains(text(),'Nature of Business')]");
	private By ecoSystemPractice=By.xpath("//a[contains(text(),'Eco System Practice')]");
	private By workOrders=By.xpath("//a[contains(text(),'Work Orders')]");
	
 
            
         

	//2. Create a page constructor
	public AdminPurchaseOrdersPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//public holidays page
	@Step("...clicking On Nature of Business tab  in Purchase orders ...")
	public AdminNatureOfBussinessPage clickOnNatureOfBussinessTab() {
		eleUtil.waitForElementPresence(this.natureOfBussiness, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminNatureOfBussinessPage(driver);

	}
	
	@Step("...clicking On Eco System Practice tab  in Purchase orders ...")
	public AdminEcoSystemPracticePage clickOnEcoSystemPracticeTab() {
		eleUtil.waitForElementPresence(this.ecoSystemPractice, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminEcoSystemPracticePage(driver);

	}
	
	@Step("...clicking On Work Orders Practice tab  in Purchase orders ...")
	public AdminWorkOrdersPage clickOnWorkOrdersTab() {
		eleUtil.waitForElementPresence(this.workOrders, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminWorkOrdersPage(driver);

	}






}

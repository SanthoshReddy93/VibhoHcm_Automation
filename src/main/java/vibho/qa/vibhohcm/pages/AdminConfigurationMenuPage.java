package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminConfigurationMenuPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By designtaionsTab=By.xpath("//a[contains(text(),'Designations')]");
	private By ManagementTab=By.xpath("(//a[contains(text(),'Management')])[1]");
	private By identificationTypeTab=By.xpath("//a[contains(text(),'Identification Types')]");
	private By clientManagementTab=By.xpath("//a[contains(text(),'Client Management')]");
	private By clientManagersTab=By.xpath("//a[contains(text(),'Client Managers')]");
	private By claimTypesTab=By.xpath("//a[contains(text(),'Claim Types')]");
	private By leaveTypesTab=By.xpath("//a[contains(text(),'Leave Types')]");
	//2. Create a page constructor
	public AdminConfigurationMenuPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	
	//3. Create page actions/Methods
	@Step("...clicking on Designations Tab in configuration menu page...")
	public AdminDesignationsPage clickOnDesignationsTab() {
		eleUtil.waitForElementPresence(this.designtaionsTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminDesignationsPage(driver);
	}
	
	@Step("...clicking on Management Tab in configuration menu page...")
	public AdminManagementPage clickOnManagementTab() {
		eleUtil.waitForElementPresence(this.ManagementTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminManagementPage(driver);
	}
	
	@Step("...clicking on Identification Type Tab in configuration menu page...")
	public AdminIdentificationTypePage clickOnIdentificationTypeTab() {
		eleUtil.waitForElementPresence(this.identificationTypeTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doclickUsingJavaScript(this.identificationTypeTab);
		return new AdminIdentificationTypePage(driver);
	}
	
	@Step("...clicking on Client Management Tab in configuration menu page...")
	public AdminClientManagementPage clickOnClientManagementTab() {
		eleUtil.waitForElementPresence(this.clientManagementTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doclickUsingJavaScript(this.clientManagementTab);
		return new AdminClientManagementPage(driver);
	}
	
	@Step("...clicking on Client Managers Tab in configuration menu page...")
	public AdminClientManagersPage clickOnClientManagers() {
		eleUtil.waitForElementPresence(this.clientManagersTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminClientManagersPage(driver);
	}
	
	@Step("...clicking on Claim Types Tab in configuration menu page...")
	public AdminClaimTypesPage clickOnClaimTypes() {
		eleUtil.waitForElementPresence(this.claimTypesTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminClaimTypesPage(driver);
	}
	
	@Step("...clicking on Leave Types Tab in configuration menu page...")
	public AdminLeaveTypesPage clickOnLeaveTypes() {
		eleUtil.waitForElementPresence(this.leaveTypesTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminLeaveTypesPage(driver);
	}
	

}

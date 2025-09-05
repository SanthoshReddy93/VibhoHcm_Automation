package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminWorkOrdersPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	//add nature of bussiness
	//Work Order
	private By addWorkOrderButton=By.xpath("//span[text()=' Add Work Order']");
	private By clientName=By.name("clinet_name");
	private By projectName=By.name("project_name");
	private By clientDetails=By.id("client_details");
	private By poDealAmount=By.id("PO_deal_amt");
	private By  po=By.id("PO");
	private By workOrderStartDate=By.name("start_dt");
	private By workOrderEndDate=By.name("end_dt");
	private By poHrs=By.name("PO_Hrs");
	private By natureOfBusiness=By.name("nature_of_business_id");
	private By workOrders=By.name("eco_system_practice_id");
	private By year=By.name("year");
	private By recognizedAmt=By.id("recognized_amt");
	private By backlogAmt=By.id("backlog_amt");
	private By eMPContribution=By.id("EMP_contribution");
	private By fileChooser=By.id("simage");
	
	//No of resources
	private By employeeNameAndCode=By.name("emp_id[]");
	private By employeePerHr=By.name("emp_per_hrs[]");
	private By employeeStartDate=By.name("emp_start_dt[]");
	private By employeeEndDate=By.name("emp_end_dt[]");
	private By employeeTitle=By.name("emp_title[]");
	private By employeeKPIs=By.name("kpis[]");
	
	private By saveButton=By.xpath("(//button[text()='Save'])[1]");
	private By cancelButton=By.xpath("//a[text()='Cancel']");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");

	private By successMessage=By.xpath("//h2[text()='Work Order Added Successfully...']");
	private By okButton=By.xpath("//button[text()='OK']");

	private By updateButton=By.xpath("//button[text()='Update']");

	private By updateSuccessMessage=By.xpath("//h2[text()='Work Order Updated Successfully...']");
	

	//2. Create a page constructor
	public AdminWorkOrdersPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods
	@Step("...clicking expandable search icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		eleUtil.waitForElementVisible(searchBar, AppConstants.DEFAULT_LONG_TIME_OUT ).sendKeys(searchKey);
	}

	@Step("...checking admin Work Orders page url...")
	public boolean getAdminWorkOrdersURL() {
		return eleUtil.waitForURLContains(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_WORK_ORDERS_PAGE_URL_FRACTION_VALUE);
	}
	//work order
	@Step("...clicking Add work order button...")
	public void clickAddWorkOrderButton() {
		eleUtil.waitForElementPresence(this.addWorkOrderButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.addWorkOrderButton);
	}
	@Step("...entering client name...")
	public void enterClientName(String clientName) {
		eleUtil.waitForElementPresence(this.clientName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.clientName, clientName);
	}
	@Step("...entering project name...")
	public void enterProjectName(String projectName) {
		eleUtil.doSendKeys(this.projectName, projectName);
	}
	
	@Step("...entering client details...")
	public void enterClientDetails(String clientDetails) {
		eleUtil.doSendKeys(this.clientDetails, clientDetails);
	}
	
	@Step("...entering PO Deal amount...")
	public void enterPODealAmount(String poDealAmount) {
		eleUtil.doSendKeys(this.poDealAmount, poDealAmount);
	}
	
	@Step("...entering PO...")
	public void enterPO(String po) {
		eleUtil.scrollToViewElement(this.po);
		eleUtil.doSendKeys(this.po, po);
	}
	
	@Step("...selecting Work order start date...")
	public void selectWorkOrderStartDate(String date) {
		eleUtil.waitForElementVisible(this.workOrderStartDate, AppConstants.DEFAULT_SHORT_TIME_OUT ).click();
		eleUtil.selectCalenderDate(date);
	}
	
	@Step("...selecting Work order end date...")
	public void selectWorkOrderEndDate(String date) {
		eleUtil.waitForElementVisible(this.workOrderEndDate, AppConstants.DEFAULT_SHORT_TIME_OUT ).click();
		eleUtil.selectCalenderDate(date);
	}
	
	
	@Step("...entering PO hrs...")
	public void enterPOHrs(String poHrs) {
		eleUtil.doSendKeys(this.poHrs, poHrs);
	}
	
	
	@Step("...selecting nature of business by name...")
	public void selectNatureOfBusiness(String natureOfBusiness) {
		eleUtil.doSelectDropDownByVisibleText(this.natureOfBusiness, natureOfBusiness);
	}

	@Step("...selecting nature of business by index randomly...")
	public String selectNatureOfBusinessRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(this.natureOfBusiness);
	}
	
	@Step("...selecting work orders by name...")
	public void selectEcoSystemPractice(String workOrders) {
		eleUtil.doSelectDropDownByVisibleText(this.workOrders, workOrders);
	}

	@Step("...selecting eco System Practice by index randomly...")
	public String selectEcoSystemPracticeRandomlyByIndexAndGetText() {
		 return eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(this.workOrders);
	}
	
	@Step("...selecting year...")
	public void selectYear(String year) {
		By locator=By.xpath("//table[@class='dp_yearpicker dp_body']//tr/td[text()='"+year+"']");
		eleUtil.getElement(this.year).click();
		eleUtil.doClick(locator);
	}
	
	@Step("...entering Recognized amt...")
	public void enterRecognizedAmt(String recognizedAmt) {
		eleUtil.scrollToViewElement(this.recognizedAmt);
		eleUtil.doSendKeys(this.recognizedAmt, recognizedAmt);
	}
	
	@Step("...entering Backlog amt...")
	public void enterBacklogAmt(String backlogAmt) {
		eleUtil.scrollToViewElement(this.recognizedAmt);
		eleUtil.doSendKeys(this.backlogAmt, backlogAmt);
	}
	
	@Step("...entering EMP Contribution ...")
	public void enterEMPContribution(String eMPContribution) {
		eleUtil.doSendKeys(this.eMPContribution, eMPContribution);
	}
	
	@Step("...choosing File...")
	public void choosingFile(String fileName){
		eleUtil.scrollToViewElement(this.fileChooser);
		eleUtil.waitForElementPresence(this.fileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementPresence(this.fileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/work orders/"+fileName);
	}
	
	@Step("...selecting employee by name...")
	public void selectEmployee(String employeeNameAndCode) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeNameAndCode, employeeNameAndCode);
	}

	@Step("...selecting employee by index randomly...")
	public String selectEmployeeRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(this.employeeNameAndCode);
	}
	
	@Step("...entering employee rate per Hr...")
	public void enterEmployeePerHr(String employeePerHr) {
		eleUtil.scrollToViewElement(this.employeePerHr);
		eleUtil.doSendKeys(this.employeePerHr, employeePerHr);
	}
	
	@Step("...selecting employee start date...")
	public void selectEmployeeStartDate(String date) {
		eleUtil.waitForElementVisible(this.employeeStartDate, AppConstants.DEFAULT_SHORT_TIME_OUT ).click();
		eleUtil.selectCalenderDate(date);
	}
	
	@Step("...selecting employee end date...")
	public void selectEmployeeEndDate(String date) {
		eleUtil.scrollToViewElement(this.employeeEndDate);
		eleUtil.waitForElementVisible(this.employeeEndDate, AppConstants.DEFAULT_SHORT_TIME_OUT ).click();
		eleUtil.selectCalenderDate(date);
	}
	
	@Step("...entering employee title...")
	public void enterEmployeeTitle(String employeeTitle) {
		eleUtil.doSendKeys(this.employeeTitle, employeeTitle);
	}
	
	@Step("...entering employee KPIs...")
	public void enterEmployeeKPIs(String employeeKPIs) {
		eleUtil.doSendKeys(this.employeeKPIs, employeeKPIs);
	}
	
	
	//
	@Step("...clicking Save Button in work orders...")
	public void clickSaveButton() {
		eleUtil.waitForElementVisible(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.saveButton);
	}
	
	@Step("...clicking Update Button in work orders...")
	public void clickUpdateButton() {
		eleUtil.scrollToViewElement(this.updateButton);
		eleUtil.doClick(this.updateButton);
	}
	
	@Step("...clicking Back Button in work orders...")
	public void clickBackButton() {
		eleUtil.waitForElementVisible(this.backButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.backButton);
	}
	
	@Step("... getting success message after saving the work orders")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}
	
	@Step("... checking success message displayed after saving the work orders")
	public boolean isSuccessMessageDisplayedAfterSaving() {
		try {
		return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the work orders");
			return false;
		}
		
	}
	
	@Step("... checking success message displayed after updating the work orders")
	public boolean isSuccessMessageDisplayedAfterUpdating() {
		try {
		return eleUtil.getElement(this.updateSuccessMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after updating the work orders");
			return false;
		}
		
	}
	
	@Step("...clicking Ok Button in work orders...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
	
	
	@Step("... getting text of the searched work orders")
	public String getTextOfTheSeachedWorkOrderCreated(String clientName, String projectName) {
		By locator=By.xpath("//tr/td[text()='"+clientName+"']/following-sibling::td[text()='"+projectName+"']");
		return eleUtil.getTextAfterElementPresenceVisible(locator, AppConstants.DEFAULT_LONG_TIME_OUT);
	}
	@Step("... checking is searched work order exist in the searched work orders")
	public String isWorkOrderDisplayedAfterSearching(String workOrders) {
		eleUtil.waitForElementPresence(By.xpath("//td[text()='"+workOrders+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//td[text()='"+workOrders+"']"));
	}
	
	@Step("...clicking dropdown menu and edit button for corresponding client name  and project name...")
	public void clickDropdownMenuAndEditButton(String clientName, String projectName) {
		By dropdownLocator=By.xpath("//tr/td[text()='"+clientName+"']/following-sibling::td[text()='"+projectName+"']/following-sibling::td/div/div/button");
		By editLocator=By.xpath("//tr/td[text()='"+clientName+"']/following-sibling::td[text()='"+projectName+"']/following-sibling::td/div/div/div/a[text()='Edit']");
		eleUtil.doClickAfterElementClickable(dropdownLocator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClickAfterElementClickable(editLocator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
	}
	
	@Step("...checking element displayed after searching...")
	public boolean isElementDisplayedAfterSearch(String clientName, String projectName) {
		By dropdownLocator=By.xpath("//tr/td[text()='"+clientName+"']/following-sibling::td[text()='"+projectName+"']");
		return eleUtil.isElementDisplaydHandleStaleException(dropdownLocator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);	
	}
	
	//*[@id="datatable"]/tbody/tr[1]/td[1]
	//*[@id="datatable"]/tbody/tr/td[1]
	
	
	//*[@id="datatable"]/tbody/tr/td[2]
	
	//tr/td[text()='"+Auto KfJHdy CN+"']/following-sibling::td[text()='"+Auto ezvPyZ PN+"']/following-sibling::td/div/div/button
		//tr/td[text()='Auto KfJHdy CN']/following-sibling::td[text()='Auto ezvPyZ PN']/following-sibling::td/div/div/div/a[text()='Edit']
	//tr/td[text()='Auto KfJHdy CN']/following-sibling::td[text()='Auto ezvPyZ PN']/following-sibling::td/div/div/button

	
}

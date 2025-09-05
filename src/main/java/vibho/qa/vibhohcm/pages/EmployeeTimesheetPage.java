package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeTimesheetPage {

	
		private WebDriver driver;
		private ElementUtil eleUtil; 	//for Utils add this line
		//1. Private By Locators
		private By selectStartDate = By.id("start_date");
		private By selectEndDate = By.id("end_date");
		private By submitButton = By.id("Submit");
		private By addClientButton = By.id("dropdownMenuButton");
		private By selectClient =By.xpath("//div[@class='dropdown-menu show']/div[1]/button");
		private By selectDetailedTS = By.xpath("//tbody/tr[2]/td/div/input");
		
		private By projectName=By.xpath("//input[@name='project_name[]']");
		private By timeTracked=By.xpath("//input[@name='Hrs[]']");
		private By chooseACategory=By.id("item_management_id_1");
	    private By description=By.id("Cmnts_1");  
	    private By saveDetailedTS=By.xpath("(//button[@type='button'])[10]"); 
	    private By submitForApproval = By.xpath("(//button[@class='hcm-btn hcm-btn-primary'])[1]"); 
	    private By okButton=By.xpath("//button[text()='OK']");
		
	    //2. Create a page constructor
		public EmployeeTimesheetPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line 
    	}
		@Step("...select the start date ....")
		public void selectFromDate(String selectStartDate) {
			eleUtil.doClick(this.selectStartDate);
			eleUtil.selectCalenderDate(selectStartDate);
		}
		@Step("...select the end date....")
		public void selectEndDate(String selectEndDate) {
			eleUtil.doClick(this.selectEndDate);
			eleUtil.selectCalenderDate(selectEndDate);
		}
		@Step("...clicking submit Button...")
		public void clickSubmitButton() {
			eleUtil.waitForElementVisible(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(this.submitButton);
		}
		@Step("...clicking add client Button...")
		public void clickAddClientButton() {
			eleUtil.waitForElementVisible(this.addClientButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(this.addClientButton);
		}
		@Step("...selecting client ...")
		public void clickOnClient() {
			eleUtil.waitForElementPresence(this.selectClient, AppConstants.DEFAULT_LONG_TIME_OUT);
			eleUtil.doClick(this.selectClient);
		}
		@Step("...selecting detailed time sheet ...")
		public void clickOnDetailedTS() {
			eleUtil.waitForElementPresence(this.selectDetailedTS, AppConstants.DEFAULT_LONG_TIME_OUT);
			eleUtil.doClick(this.selectDetailedTS);
		}
		
		@Step("...entering project name...")
		public void enterProjectName(String vibhoHCM) {
			eleUtil.waitForElementPresence(this.projectName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doActionsSendKeys(this.projectName, vibhoHCM);
		}
		@Step("...entering time tracked ...")
		public void enterTimeTracked(String trackedTime) {
			eleUtil.waitForElementVisible(this.timeTracked, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
			eleUtil.doSendKeys(timeTracked, trackedTime);;
		}
		@Step("...selecting category...")
		public void selectCategory(String categoryType) {
			eleUtil.doSelectDropDownByVisibleText(this.chooseACategory, categoryType);
		}
		@Step("...selecting category type by index randomly...")
		public String selectCategoryTypeRandomlyByIndexAndGetText() {
			return eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(this.chooseACategory);
		} 
		
		@Step("...entering description ...") 
		public void enterDescription(String descriptionText) {
			eleUtil.waitForElementVisible(this.description,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
			eleUtil.doSendKeys(description, descriptionText);
		}
		@Step("...clicking save Button in fill detailed timesheet...")
		public void clickSaveButton() {
			eleUtil.waitForElementVisible(this.saveDetailedTS, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(this.saveDetailedTS);
		}	 
		@Step("...clicking submit for approval Button...")
		public void clickSubmitForApprovalButton() {
			eleUtil.waitForElementVisible(this.submitForApproval, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(this.submitForApproval);
		}
		@Step("...clicking Ok Button in resignation...")
		public void clickOkButton() {
			eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(this.okButton);
		}
		
}

package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeResignationsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators	
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");
	//Apply
	private By applyResignationButton=By.xpath("//a[@class='hcm-btn hcm-btn-primary hcm-btn-hasicon waves-effect waves-light']");
	private By resignationReason=By.name("resignation_type_id");
	private By personalEmailId=By.xpath("//input[@id='personal_email_id']");
	private By chooseFilesAttachement=By.name("simage");		
	private By comments=By.xpath("//textarea[@id='comments']");
	private By submitButton=By.xpath("//button[@class='hcm-btn hcm-btn-primary waves-effect waves-light']");
	private By successMessage=By.xpath("//h2[text()='The resignation has been successfully submitted...']");
	private By okButton=By.xpath("//button[text()='OK']");
	

	//2. Create a page constructor
	public EmployeeResignationsPage(WebDriver driver) {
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
	
	@Step("...checking employee resignations page url...")
	public boolean getEmployeeResignationsURL() {
		return eleUtil.waitForURLContains(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.EMPLOYEE_RESIGNATION_PAGE_URL_FRACTION_VALUE);
	}
	//Apply Resignations
	@Step("...clicking apply resignations button...")
	public void clickApplyResignationButton() {
		eleUtil.waitForElementPresence(this.applyResignationButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.applyResignationButton);
	}
	@Step("...selecting resignation reason by name...")
	public void selectResignationReason(String resignationReason) {
		eleUtil.doSelectDropDownByVisibleText(this.resignationReason, resignationReason);
	}

	@Step("...selecting resignation reason by index randomly...")
	public String selectResignationReasonRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(this.resignationReason);
	}
	@Step("...selecting employee personal Email Id...")
	public void enterEmployeePersonalEmailId(String emailId) {
		eleUtil.waitForElementVisible(personalEmailId, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(personalEmailId, emailId);
	}

	@Step("...choosing Attachement Document of employee...")
	public void choosingAttachementDocumentOfEmployee(String fileName){
		eleUtil.waitForElementPresence(chooseFilesAttachement, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/attachement documents/"+fileName);
	}
	@Step("...entering resignation comments...")
	public void enterResignationComments(String comments) {
		eleUtil.waitForElementPresence(this.comments, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsSendKeys(this.comments, comments);
	}
	@Step("...clicking submit Button in resignation...")
	public void clickSubmitButton() {
		eleUtil.scrollToViewElement(this.submitButton);
		eleUtil.waitForElementVisible(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.submitButton);
	}
	@Step("... getting success message after submit the resignation")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}

	@Step("... checking success message displayed after submit the resignation")
	public boolean isSuccessMessageDisplayedAfterSubmit() {
		try {
			return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after submit the resignation");
			return false;
		}
	}
	@Step("...clicking Ok Button in resignation...") 
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
}

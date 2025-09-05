package vibho.qa.vibhohcm.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;
import vibho.qa.vibhohcm.utils.JavaScriptUtil;

public class AdminEmployeeManagementPage {
	private WebDriver driver;
	private ElementUtil eleUtil; //for Utils add this line
	private JavaScriptUtil javaScriptUtil;

	//1. Private By Locators
	private By addEmployeeButton=By.xpath("//span[text()='Add Employee']");
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name=\"search\"]");
	private By dropDownMenuButton=By.xpath("//button[@id='dropdownMenuButton' and @class='hcm-dropdown-button hcm-table-actions-db']");
	private By editButton=By.xpath("//a[text()='Edit']");
	//	Add Employee Locators
	//	Personal Details
	private By employeeFirstName=By.name("fname");
	private By employeeFirstNameRequiredErrorMessage=By.xpath("//input[@id='fname']/parent::div/child::ul/li[contains(text(),'This value is required.')]");
	private By employeeLastName=By.name("lname");
	private By employeeGenderMale=By.xpath("//label[@class='form-radio-field-option-label' and text()='Male']");
	private By employeeGenderFemale= By.xpath("//label[@class='form-radio-field-option-label' and text()='Female']");
	private By employeeCompanyEmailId=By.name("email_id");
	private By employeeCompanyEmailIdRequiredErrorMessage=By.xpath("//input[@id='email_id']/parent::div/child::ul/li[contains(text(),'This value is required.')]");
	private By employeeCompanyEmailIdAlreadyExistErrorMessage=By.xpath("//input[@id='email_id']/parent::div/child::ul/li[contains(text(),'Sorry, Company Email Id already exists')]");
	private By employeePersonalEmailId=By.name("personal_email_id");
	private By employeePersonalEmailIdAlreadyExistErrorMessage=By.xpath("//input[@id='personal_email_id']/parent::div/child::ul/li[contains(text(),'Sorry, Personal Email Id  already exists')]");
	private By employeeMobileNumberCountryCode =By.xpath("(//div[@class='iti__flag-container'])[1]");
	private By employeeMobileNumber=By.name("phone_no");
	private By employeeMobileNumberRequiredErrorMessage=By.xpath("//input[@id='phone_no']/parent::div/child::ul/li[contains(text(),'This value is required.')]");
	private By employeeMobileNumberAlreadyExistErrorMessage=By.xpath("//input[@id='phone_no']/parent::div/child::ul/li[contains(text(),'Sorry, Mobile Number  already exists')]");
	private By employeeDateOfBirth=By.name("dob");
	private By signatureInput=By.id("signature");
	private By employeePermanentAddress= By.name("permanent_address");
	private By employeePresentAddress=By.name("present_address");
	private By localContactName=By.name("local_contact_name");
	private By localContactRelationship=By.name("local_contact_relationship");
	private By localContactMobileNumberCountryCode=By.xpath("(//div[@class='iti__flag-container'])[2]");
	private By localContactMobileNumber=By.name("local_contact_ph");
	private By overseasContactName=By.name("overseas_contact_name");
	private By overseasContactRelationship=By.name("overseas_contact_relationship");
	private By overseasContactMobileNumberCountryCode=By.xpath("(//div[@class='iti__flag-container'])[3]");
	private By overseasContactMobileNumber=By.name("overseas_contact_ph");
	private By personalDetailsNextButton=By.xpath("(//button[text()='Next '])[1]");
	//	Company Details
	private By employeeCode= By.name("e_code");
	private By employeeDesignation=By.name("designation_id");
	private By biometric=By.id("biometric_emp_code");
	private By employmentType=By.name("employment_type");
	private By employmentTypeRequiredErrorMessage=By.xpath("//select[@id='employment_type']/parent::div/child::ul/li[contains(text(),'This value is required.')]");
	private By employeeDateOfJoining=By.name("date_of_joining");
	private By employeeDateOfJoiningRequiredErrorMessage=By.xpath("//input[@id='date_of_joining']/parent::div/child::ul/li[contains(text(),'This value is required.')]");
	private By candidateRole=By.name("role_id");
	private By employeeReportingManager=By.name("reporting_manager_id");
	private By employeeHRManager=By.name("hr_manager_id");
	private By employeeLeadManager=By.name("lead_manager_id");
	private By employeeFinanceManger=By.name("finance_manager_id");
	private By employeeClient=By.id("client_id");
	private By employeeClientManager=By.id("client_manager_id");
	private By leavesIncludedInTheContractYes=By.xpath("//label[@for='leaves_included_in_contract']");
	private By leavesIncludedInTheContractNo=By.xpath("//label[@for='leaves_included_in_contract2']");
	private By holidaysIncludedInTheContractYes=By.id("holidays_included_in_timesheet");
	private By holidaysIncludedInTheContractNo=By.id("holidays_included_in_timesheet2");
	private By employeeShiftTimings=By.name("shift_id");
	private By doYouWantToEnableTheOnboardingFormYes=By.xpath("//label[@for='client_billable']");
	private By doYouWantToEnableTheOnboardingFormNo=By.xpath("//label[@for='client_billable2']");
	private By employeeProbationPeriod=By.name("probation_period");
	private By employeeNoticePeriod=By.name("notice_period_days");
	private By companyDetailsBackButton=By.xpath("(//button[text()=' Back '])[1]");
	private By companyDetailsNextButton=By.xpath("(//button[text()='Next '])[2]");

	//	Bank Details
	private By employeeBankName=By.name("bank_name");
	private By employeeAccountType=By.name("account_type");
	private By employeeBeneficiary=By.name("beneficiary_name");
	private By employeeAccountNumber=By.name("account_number");
	private By employeeAccountNumberAlreadyExistErrorMessage=By.xpath("//input[@id='account_number']/parent::div/child::ul/li[contains(text(),'Sorry, AccountNumber already exists')]");
	private By employeeIFSCCode=By.name("ifsc_code");
	private By bankDetailsBackButton=By.xpath("(//button[text()=' Back '])[2]");
	private By bankDetailsNextButton=By.xpath("(//button[text()='Next '])[3]");

	//	Identification Details
	private By employeeIdentificationType=By.name("identification_type_id");
	private By employeeIdentificationNumber= By.name("identification_number");
	private By employeeIdentificationNumberAlreadyExistErrorMessage=By.xpath("//input[@id='identification_number']/parent::div/child::ul/li[contains(text(),'Sorry, IdentificationNumber already exists')]");
	private By uploadFilesIdentificationDocument=By.name("simage");
	private By identificationDetailsBackButton=By.xpath("(//button[text()=' Back '])[3]");
	private By identificationDetailsNextButton=By.xpath("(//button[text()='Next '])[4]");

	//	Qualification Details
	private By qualification= By.id("qualification_1");
	private By institutionName=By.id("institution_name_1");
	private By specialisation=By.id("specialisation_1");
	private By qualificationDurationFromDate=By.id("edu_duration_start_1");
	private By qualificationDurationEndDate=By.id("edu_duration_end_1");
	private By removeQualificationDetailsButton=By.xpath("(//a[text()=' Remove'])[1]");
	private By qualificationDetailsBackButton=By.xpath("(//button[text()=' Back '])[4]");
	private By qualificationDetailsNextButton=By.xpath("(//button[text()='Next '])[5]");

	//	Previous Employment
	private By isFresherToggle=By.xpath("//label[@data-on-label='Yes']");
	private By companyName=By.name("company_name[]");
	private By previousDesignation=By.id("designation_");
	private By previousEmployementStartDate=By.id("work_duration_start_");
	private By previousEmployementEndDate=By.id("work_duration_end_");
	private By previousCompanyAddress=By.id("company_address_1");
	private By removePreviousEmployementDetailsButton=By.xpath("(//a[text()=' Remove'])[2]");
	private By previousEmployementBackButton=By.xpath("(//button[text()=' Back '])[5]");
	private By previousEmployementSaveButton=By.xpath("(//button[text()=' Save'])[1]");
	private By previousEmployementUpdateButton=By.xpath("//button[text()=' Update']");

	//
	private By employeeCreatedSuccessMessage= By.xpath("//h2[text()='Employee Created Successfully..']");
	private By successMessageOkButton=By.xpath("//button[text()='OK']");
	private By employeeUpdatedSuccessMessage= By.xpath("//h2[text()='Employee Updated Successfully..']");






	//2. Create a page constructor
	public AdminEmployeeManagementPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//3. Create page actions/Methods

	@Step("...clicking expandable search icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doActionsClick(expandableSearchIcon);
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		eleUtil.waitForElementVisible(this.searchBar, AppConstants.DEFAULT_LONG_TIME_OUT );
		eleUtil.doActionsSendKeys(this.searchBar, searchKey);
	}
	@Step("... getting the email id of the added employee after searching from the table")
	public String getEmailIdOfEmployeeAfterSearching(String emailId) {
		By locator=By.xpath("//tbody/tr/td[text()='"+emailId+"']");
		return eleUtil.getTextAfterElementPresenceVisible(locator, AppConstants.DEFAULT_LONG_TIME_OUT);
//		Thread.sleep(8000);
//		WebElement searchEmailId;
//		try {
//			searchEmailId=eleUtil.waitForElementPresence(By.xpath("//tbody/tr/td[text()='"+emailId+"']"), AppConstants.DEFAULT_LONG_TIME_OUT);
//			String outputEmailId=searchEmailId.getText();
//			System.out.println("reached get email id of employee try block");
//			return outputEmailId;
//		}
//		catch (StaleElementReferenceException e) {
//			searchEmailId=eleUtil.waitForElementPresence(By.xpath("//tbody/tr/td[text()='"+emailId+"']"), AppConstants.DEFAULT_LONG_TIME_OUT);
//			String outputEmailId=searchEmailId.getText();
//			System.out.println("reached get email id of employee catch block");
//			return outputEmailId;
//		}
	}

	@Step("... checking the email id of the added employee after searching from the table")
	public boolean isEmailIdOfEmployeeDisplayedAfterSearching(String emailId) throws InterruptedException {
		
		By locator=By.xpath("//tbody/tr/td[text()='"+emailId+"']");
		return eleUtil.isElementDisplaydHandleStaleException(locator, AppConstants.DEFAULT_LONG_TIME_OUT);
//		Thread.sleep(5000);
//		try {
//			return eleUtil.waitForElementPresence(By.xpath("//tbody/tr/td[text()='"+emailId+"']"), AppConstants.DEFAULT_LONG_TIME_OUT).isDisplayed();
//		}
//		catch (StaleElementReferenceException e) {
//			return eleUtil.waitForElementPresence(By.xpath("//tbody/tr/td[text()='"+emailId+"']"), AppConstants.DEFAULT_LONG_TIME_OUT).isDisplayed();
//		}
//		catch(NoSuchElementException e){
//			return false;
//
//		}

	}
	@Step("...clicking dropdown menu button...") 
	public void clickDropdownMenuButton() throws InterruptedException {
		Thread.sleep(6000);
		eleUtil.doActionsClick(dropDownMenuButton);
//		try {
//			eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, dropDownMenuButton);
//			eleUtil.clickWhenReady(AppConstants.DEFAULT_LONG_TIME_OUT,dropDownMenuButton);
//		}
//		catch (StaleElementReferenceException e) {
//			eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, dropDownMenuButton);
//			eleUtil.clickWhenReady(AppConstants.DEFAULT_LONG_TIME_OUT,dropDownMenuButton);
//		}
	}

	@Step("...clicking dropdown menu after searching button...") 
	public void clickDropdownMenuButtonAfterSearching(String searchKey,String emailId) throws InterruptedException {
		By locator=By.xpath("//td[text()='"+emailId+"']/following-sibling::td[@style='position: sticky; right: 0px;']/div/div/button");
		eleUtil.scrollToViewElement(locator);
		eleUtil.doClickAfterElementClickable(locator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
//		try {
//			
//			System.out.println("click droodown menu get email id of employee try block");
//			eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("//td[text()='"+emailId+"']/following-sibling::td[@style='position: sticky; right: 0px;']/div/div/button"));
//			eleUtil.clickWhenReady(AppConstants.DEFAULT_LONG_TIME_OUT,By.xpath("//td[text()='"+emailId+"']/following-sibling::td[@style='position: sticky; right: 0px;']/div/div/button"));
//		}
//		catch (StaleElementReferenceException e) {
//			System.out.println("reached get email id of employee catch block");
//			eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("//td[text()='"+emailId+"']/following-sibling::td[@style='position: sticky; right: 0px;']/div/div/button"));
//			eleUtil.clickWhenReady(AppConstants.DEFAULT_LONG_TIME_OUT,By.xpath("//td[text()='"+emailId+"']/following-sibling::td[@style='position: sticky; right: 0px;']/div/div/button"));
//		}
	}
	@Step("...clicking edit button in dropdown menu...")
	public AdminUpdateEmployeePage clickEditButtonInDropdownMenu() {
		eleUtil.doClickAfterElementClickable(this.editButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return new AdminUpdateEmployeePage(driver);
//		try {
//			eleUtil.clickWhenReady(AppConstants.DEFAULT_LONG_TIME_OUT, editButton);
//		}
//		catch (StaleElementReferenceException e) {
//			eleUtil.clickWhenReady(AppConstants.DEFAULT_LONG_TIME_OUT, editButton);
//		}
		//		eleUtil.doActionsClick(editButton);
	}


	@Step("...clicking add employee button...")
	public void clickAddEmployeeButton() {
		eleUtil.waitForElementPresence(addEmployeeButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doActionsClick(this.addEmployeeButton);
		}

	@Step("...entering employee first Name...")
	public void enterEmployeeFirstName(String firstName) {
		eleUtil.waitForElementVisible(employeeFirstName, AppConstants.DEFAULT_LONG_TIME_OUT );
		eleUtil.doSendKeys(employeeFirstName, firstName);
	}
	@Step("...checking employee first Name required error message...")
	public boolean checkEmployeeFirstnameRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.employeeFirstNameRequiredErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...entering employee last Name...")
	public void enterEmployeeLastName(String lastName) {
		eleUtil.waitForElementVisible(employeeLastName, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(employeeLastName, lastName);
	}

	@Step("...selecting employee employee...")
	public void selectEmployeeGender(String gender) {
		if(gender.toLowerCase()=="male") {
			eleUtil.doClick(employeeGenderMale);
		}
		else if(gender.toLowerCase()=="female") {
			eleUtil.doClick(employeeGenderFemale);
		}
	}

	@Step("...entering employee company Email Id...")
	public void enterEmployeeCompanyEmailId(String emailId) {
		eleUtil.waitForElementVisible(employeeCompanyEmailId, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(employeeCompanyEmailId, emailId);
	}
	@Step("...checking employee company email id required error message...")
	public boolean checkEmployeeCompanyEmailIdRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.employeeCompanyEmailIdRequiredErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...checking employee company email id already exist error message...")
	public boolean checkEmployeeCompanyEmailIdAlreadyExistErrorMessage() {
		return eleUtil.waitForElementPresence(this.employeeCompanyEmailIdAlreadyExistErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}


	@Step("...entering employee personal Email Id...")
	public void enterEmployeePersonalEmailId(String emailId) {
		eleUtil.waitForElementVisible(employeePersonalEmailId, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(employeePersonalEmailId, emailId);
	}

	@Step("...checking employee personal email id already exist error message...")
	public boolean checkEmployeePersonalEmailIdAlreadyExistErrorMessage() {
		return eleUtil.waitForElementPresence(this.employeePersonalEmailIdAlreadyExistErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...selecting employee Phone Number CountryCode...")
	public void selectingEmployeePhoneNumberCountryCode(String countryCode) {
		eleUtil.scrollToViewElement(employeeMobileNumberCountryCode);
		eleUtil.doClick(employeeMobileNumberCountryCode);
		eleUtil.waitForElementPresence(By.xpath("(//span[@class='iti__dial-code' and text()='"+countryCode+"'])[1]"), AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}

	@Step("...entering employee phone Number...")
	public void enterEmployeePhoneNumber(String mobileNumber) {
		eleUtil.waitForElementVisible(employeeMobileNumber, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(employeeMobileNumber, mobileNumber);
	}

	@Step("...checking employee phone number required error message...")
	public boolean checkEmployeePhoneNumberRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.employeeMobileNumberRequiredErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...checking employee phone number already exist error message...")
	public boolean checkEmployeePhoneNumberAlreadyExistErrorMessage() {
		return eleUtil.waitForElementPresence(this.employeeMobileNumberAlreadyExistErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...selecting date of birth of the employee...")
	public void selectingDateOfBirthOfEmployee(String dateOfBirth) {
		eleUtil.waitForElementVisible(employeeDateOfBirth, AppConstants.DEFAULT_SHORT_TIME_OUT ).click();
		eleUtil.selectCalenderDate(dateOfBirth);
	}

	@Step("...choosing Signature file employee...")
	public void choosingSignatureFileOfEmployee(String fileName) {
		eleUtil.waitForElementPresence(signatureInput, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementPresence(signatureInput, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/signature files/"+fileName);
	}

	@Step("...entering employee permanent address...")
	public void enterEmployeePermanentAddress(String permanentAddress) {
		eleUtil.waitForElementVisible(employeePermanentAddress, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(employeePermanentAddress, permanentAddress);
	}

	@Step("...entering employee present address...")
	public void enterEmployeePresentAddress(String presentAddress) {

		eleUtil.waitForElementVisible(employeePresentAddress, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(employeePresentAddress, presentAddress);
	}

	@Step("...entering local contact name...")
	public void enterLocalContactName(String localContactName) {
		eleUtil.scrollToViewElement(this.localContactName);
		eleUtil.waitForElementVisible(this.localContactName, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.localContactName, localContactName);
	}

	@Step("...entering local contact relationship...")
	public void enterLocalContactRelationship(String localContactRelationship) {
		eleUtil.scrollToViewElement(this.localContactRelationship);
		eleUtil.waitForElementVisible(this.localContactRelationship, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.localContactRelationship, localContactRelationship);
	}

	@Step("...selecting local contact Phone Number CountryCode...")
	public void selectingLocalContactPhoneNumberCountryCode(String countryCode) {
		eleUtil.scrollToViewElement(localContactMobileNumberCountryCode);
		eleUtil.waitForElementPresence(By.xpath("(//span[@class='iti__dial-code' and text()='"+countryCode+"'])[2]"), AppConstants.DEFAULT_LONG_TIME_OUT);
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", driver.findElement(By.xpath("(//span[@class='iti__dial-code' and text()='"+countryCode+"'])[2]")));
	}

	@Step("...entering local contact Phone Number...")
	public void enterLocalContactPhoneNumber(String mobileNumber) {
		eleUtil.waitForElementVisible(localContactMobileNumber, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(localContactMobileNumber, mobileNumber);
	}



	@Step("...entering overseas contact name...")
	public void enterOverseasContactName(String overseasContactName) {
		eleUtil.waitForElementVisible(this.overseasContactName, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.overseasContactName, overseasContactName);
	}

	@Step("...entering overseas contact relationship...")
	public void enterOverseasContactRelationship(String overseasContactRelationship) {
		eleUtil.scrollToViewElement(this.overseasContactRelationship);
		eleUtil.waitForElementVisible(this.overseasContactRelationship, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.overseasContactRelationship, overseasContactRelationship);
	}

	@Step("...selecting overseas contact Phone Number CountryCode...")
	public void selectingOverseasContactPhoneNumberCountryCode(String countryCode) {
		eleUtil.scrollToViewElement(overseasContactMobileNumberCountryCode);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, overseasContactMobileNumberCountryCode).click();
		eleUtil.waitForElementPresence(By.xpath("(//span[@class='iti__dial-code' and text()='"+countryCode+"'])[3]"), AppConstants.DEFAULT_LONG_TIME_OUT);
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", driver.findElement(By.xpath("(//span[@class='iti__dial-code' and text()='"+countryCode+"'])[3]")));
	}

	@Step("...entering overseas contact Phone Number...")
	public void enterOverseasPhoneNumber(String mobileNumber) {
		eleUtil.scrollToViewElement(overseasContactMobileNumber);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, overseasContactMobileNumber);
		eleUtil.waitForElementVisible(overseasContactMobileNumber, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(overseasContactMobileNumber, mobileNumber);
	}

	@Step("...clicking Next button in the Personal Details...")
	public void clickNextButtonInPersonalDetailsPage() {
		eleUtil.scrollToViewElement(personalDetailsNextButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, personalDetailsNextButton);
		eleUtil.doActionsClick(personalDetailsNextButton);
	}

	//Company Details Methods

	@Step("...getting employee code...")
	public String getEmployeeCode() {
		eleUtil.scrollToViewElement(employeeCode);
		return eleUtil.getElementAttribute(employeeCode, "value");
	}
	@Step("...checking employee code displayed...")
	public boolean isEmployeeCodeDispalyed() {
		eleUtil.scrollToViewElement(employeeCode);
		return eleUtil.waitForElementPresence(this.employeeCode, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}

	@Step("...selecting employee designation...")
	public void selectEmployeeDesignation(String employeeDesignation) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeDesignation, employeeDesignation);
	}
	
	@Step("...selecting employee designation by index...")
	public String selectEmployeeDesignationRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeDesignation);
	}
	@Step("...entering biometric...")
	public void enterBiometric(String biometric) {
		eleUtil.waitForElementPresence(this.biometric, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsSendKeys(this.biometric, biometric);
	}
	@Step("...selecting employment type...")
	public void selectEmploymentType(String employmentType) {
		eleUtil.doSelectDropDownByVisibleText(this.employmentType, employmentType);
	}
	
	@Step("...selecting employee employment type by index randomly...")
	public String selectEmployeeEmploymentTypeRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employmentType);
	}

	@Step("...checking employment type required error message...")
	public boolean checkEmploymentTypeRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.employmentTypeRequiredErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...selecting employee date of joining...")
	public void selectEmployeeDateOfJoining(String dateOfJoining) {
		eleUtil.waitForElementVisible(employeeDateOfJoining, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.selectCalenderDate(dateOfJoining);
	}
	@Step("...checking employee date of joining required error message...")
	public boolean checkEmployeeDateOfJoiningRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.employeeDateOfJoiningRequiredErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...selecting candidate role...")
	public void selectCandidateRole(String candidateRole) {
		eleUtil.doSelectDropDownByVisibleText(this.candidateRole, candidateRole);
	}
	
	@Step("...selecting candidate role by index randomly...")
	public String selectCandidateRoleRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.candidateRole);
	}
	@Step("...selecting reporting manager...")
	public void selectReportingManager(String reportingManager) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeReportingManager, reportingManager);
	}
	
	@Step("...selecting reporting manager by index randomly...")
	public String selectReportingManagerRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeReportingManager);
	}
	
	


	//select[@name='reporting_manager_id']/option[text()='Automation First Name  (DEV216)']
	public void selectReportingManagerByClicks(String reportingManager) {
		eleUtil.getElement(By.xpath("//select[@name='reporting_manager_id']/following-sibling::span/child::span/child::span/child::span/following-sibling::span[@class='select2-selection__arrow']")).click();
		eleUtil.getElement(By.xpath("//select[@name='reporting_manager_id']/option[text()='"+reportingManager+"']")).click();
	}

	@Step("...selecting HR manager...")
	public void selectHRManager(String hRManager) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeHRManager, hRManager);
	}
	
	@Step("...selecting HR manager by index randomly...")
	public String selectHRManagerRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeHRManager);
	}
	@Step("...selecting HR manager...")
	public void selectHRManagerByClicks(String hRManager) {
		eleUtil.getElement(By.xpath("//select[@name='hr_manager_id']/following-sibling::span/child::span/child::span/child::span/following-sibling::span[@class='select2-selection__arrow']")).click();
		eleUtil.getElement(By.xpath("//select[@name='hr_manager_id']/option[text()='"+hRManager+"']")).click();
	}

	@Step("...selecting Lead manager...")
	public void selectLeadManager(String leadManager) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeLeadManager, leadManager);
	}
	@Step("...selecting Lead manager by index randomly...")
	public String selectLeadManagerRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeLeadManager);
	}
	
	@Step("...selecting Lead manager...")
	public void selectLeadManagerByClicks(String leadManager) {
		eleUtil.getElement(By.xpath("//select[@name='lead_manager_id']/following-sibling::span/child::span/child::span/child::span/following-sibling::span[@class='select2-selection__arrow']")).click();
		eleUtil.getElement(By.xpath("//select[@name='lead_manager_id']/option[text()='"+leadManager+"']")).click();
	}

	@Step("...selecting finance manager...")
	public void selectFinanceManager(String financeManager) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeFinanceManger, financeManager);
	}
	
	@Step("...selecting Finance manager by index randomly...")
	public String selectFinanceManagerRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeFinanceManger);
	}

	@Step("...selecting Finanace manager...")
	public void selectFinanceManagerByClicks(String financeManager) {
		eleUtil.getElement(By.xpath("//select[@name='finance_manager_id']/following-sibling::span/child::span/child::span/child::span/following-sibling::span[@class='select2-selection__arrow']")).click();
		eleUtil.getElement(By.xpath("//select[@name='finance_manager_id']/option[text()='"+financeManager+"']")).click();
	}

	@Step("...selecting client...")
	public void selectClient(String client) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeClient, client);
	}
	@Step("...selecting Client by index randomly...")
	public String selectClientRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeClient);
	}
	@Step("...getting all client manager options count...")
	public int getAllClientManagerOptions() {
		eleUtil.scrollToViewElement(this.employeeClientManager);
		return eleUtil.getTotalDropDownOptions(this.employeeClientManager);
	}
	@Step("...selecting client manager...")
	public void selectClientManager(String clientManager) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeClientManager, clientManager);
	}
	
	@Step("...selecting Client Mangager by index randomly...")
	public String selectClientManagerRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeClientManager);
	}

	@Step("...selecting client manager...")
	public void selectClientManagerByClicks(String clientManager) {
		eleUtil.waitForElementPresence(By.xpath("(//select[@id='client_manager_id']/following-sibling::span/child::span)[1]"), AppConstants.DEFAULT_LONG_TIME_OUT).click();
		eleUtil.waitForElementVisible(By.xpath("//select[@id='client_manager_id']/option[text()='"+clientManager+"']"),AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}

	@Step("...selecting leaves included in contract or not...")
	public void selectLeavesIncludedInContractOrNot(String leavesIncludedInContractOrNot) {
		if(leavesIncludedInContractOrNot.toLowerCase()=="yes") {
			eleUtil.doClick(leavesIncludedInTheContractYes);
		}
		else if(leavesIncludedInContractOrNot.toLowerCase()=="no") {
			eleUtil.doClick(leavesIncludedInTheContractNo);
		}

	}
	@Step("...selecting holidays included in contract or not...")
	public void selectHolidaysIncludedInContractOrNot(String holidaysIncludedInContractOrNot) {
		if(holidaysIncludedInContractOrNot.toLowerCase()=="yes") {
			eleUtil.doClick(holidaysIncludedInTheContractYes);
		}
		else if(holidaysIncludedInContractOrNot.toLowerCase()=="no") {
			eleUtil.doClick(holidaysIncludedInTheContractNo);
		}

	}

	@Step("...selecting shift timings...")
	public void selectShiftTimings(String shiftTimings) {
		eleUtil.scrollToViewElement(this.employeeShiftTimings);
		eleUtil.doSelectDropDownByVisibleText(this.employeeShiftTimings, shiftTimings);
	}
	
	@Step("...selecting shift timings by index randomly...")
	public String selectShiftTimingsRandomlyByIndexAndGetText() {
		eleUtil.scrollToViewElement(this.employeeShiftTimings);
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeShiftTimings);
	}
	

	@Step("...is shift timings field displayed...")
	public boolean isShiftTimingsFieldDisplayed() {
		try {
			eleUtil.scrollToViewElement(this.employeeShiftTimings);
			return eleUtil.getElement(this.employeeShiftTimings).isDisplayed();
		}
		catch(NoSuchElementException e) {
			return false;
		}
	}

	@Step("...selecting leaves included in contract or not...")
	public void selectdoYouWantToEnableTheOnboardingForm(String doYouWantToEnableTheOnboardingForm) {
		if(doYouWantToEnableTheOnboardingForm.toLowerCase()=="yes") {
			eleUtil.doClick(doYouWantToEnableTheOnboardingFormYes);
		}
		else if(doYouWantToEnableTheOnboardingForm.toLowerCase()=="no") {
			eleUtil.doclickUsingJavaScript(doYouWantToEnableTheOnboardingFormNo);
		}	
	}

	@Step("...selecting employee probation period...")
	public void selectEmployeeProbationPeriod(String probationPeriod) {
		eleUtil.waitForElementVisible(employeeProbationPeriod, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.selectCalenderDate(probationPeriod);
	}

	@Step("...entering employee Notice Period...")
	public void enterEmployeeNoticePeriod(String noticePeriod) {
		eleUtil.waitForElementVisible(employeeNoticePeriod, AppConstants.DEFAULT_MEDIUM_TIME_OUT).clear();
		eleUtil.waitForElementVisible(employeeNoticePeriod, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(noticePeriod);		
	}
	@Step("...clicking Back button in the Company Details...")
	public void clickBackButtonInCompanyDetailsPage() {
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, companyDetailsBackButton).click();
	}

	@Step("...clicking Next button in the Company Details...")
	public void clickNextButtonInCompanyDetailsPage() {
		eleUtil.scrollToViewElement(companyDetailsNextButton);
		eleUtil.waitForElementVisible( companyDetailsNextButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doActionsClick(companyDetailsNextButton);
	}

	// Bank Details

	@Step("...entering employee bank name...")
	public void enterEmployeeBankName(String bankName) {
		eleUtil.waitForElementVisible(employeeBankName, AppConstants.DEFAULT_LONG_TIME_OUT).clear();
		eleUtil.waitForElementVisible(employeeBankName, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(bankName);		
	}

	@Step("...selecting employee account type...")
	public void selectEmployeeAccountType(String accountType) {
		eleUtil.doSelectDropDownByVisibleText(employeeAccountType, accountType);
	}
	@Step("...selecting account type by index randomly...")
	public String selectAccountTypeRandomlyByIndexAndGetText() {
		eleUtil.scrollToViewElement(this.employeeAccountType);
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeAccountType);
	}
	
	
	@Step("...entering employee beneficiary name...")
	public void enterEmployeeBeneficiaryName(String beneficiaryName) {
		eleUtil.waitForElementVisible(employeeBeneficiary, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(employeeBeneficiary, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(beneficiaryName);		
	}

	@Step("...entering employee bank account number...")
	public void enterEmployeeBankAccountNumber(String accountNumber) {
		eleUtil.waitForElementVisible(employeeAccountNumber, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(employeeAccountNumber, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(accountNumber);		
	}

	@Step("...entering employee bank IFSC code...")
	public void enterEmployeeBankIFSCCode(String iFSCCode) {
		eleUtil.waitForElementVisible(employeeIFSCCode, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(employeeIFSCCode, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(iFSCCode);		
	}
	@Step("...clicking Back button in the Identication Details...")
	public void bankDetailsBackButton() {
		eleUtil.scrollToViewElement(bankDetailsBackButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, bankDetailsBackButton);
		eleUtil.doActionsClick(bankDetailsBackButton);
	}

	@Step("...clicking Next button in the Bank Details...")
	public void clickNextButtonInBankDetailsPage() {
		eleUtil.scrollToViewElement(bankDetailsNextButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, bankDetailsNextButton);
		eleUtil.doActionsClick(bankDetailsNextButton);
	}

	// Identification Details
	@Step("...selecting Identification type...")
	public void selectIdentificationType(String identificationType) {
		//		eleUtil.scrollToViewElement(this.employeeIdentificationType);
		eleUtil.doSelectDropDownByVisibleText(this.employeeIdentificationType, identificationType);
	}
	
	@Step("...selecting Identification type by index randomly...")
	public String selectIdentificationTypeRandomlyByIndexAndGetText() {
//		eleUtil.scrollToViewElement(this.employeeIdentificationType); 
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeIdentificationType);
	}
	@Step("...entering employee indentification number...")
	public void enterIdentificationNumber(String identificationNumber) {
		eleUtil.waitForElementVisible(employeeIdentificationNumber, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(employeeIdentificationNumber, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(identificationNumber);		
	}

	@Step("...choosing Identification Document of employee...")
	public void choosingIdentificationDocumentOfEmployee(String fileName){
		eleUtil.waitForElementPresence(uploadFilesIdentificationDocument, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/identification documents/"+fileName);
	}

	@Step("...clicking Back button in the Identication Details...")
	public void clickBackButtonInIdentificationDetailsPage() {
		eleUtil.scrollToViewElement(identificationDetailsBackButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, identificationDetailsBackButton);
		eleUtil.doActionsClick(identificationDetailsBackButton);
	}

	@Step("...clicking Next button in the Identication Details...")
	public void clickNextButtonInIdentificationDetailsPage() {
		eleUtil.scrollToViewElement(identificationDetailsNextButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, identificationDetailsNextButton);
		eleUtil.doActionsClick(identificationDetailsNextButton);
	}
	// Qualification Details

	@Step("...directly move to qualification details")
	public void moveToQualificationDetailsTab() {
		driver.findElement(By.xpath("//li[@id='hcm-qualification-det']")).click();
	}

	@Step("...entering employee qualification...")
	public void enterQualification(String qualification) {
		eleUtil.waitForElementVisible(this.qualification, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(this.qualification, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(qualification);		
	}

	@Step("...entering institution name...")
	public void enterInstitutionName(String institutionName) {
		eleUtil.waitForElementVisible(this.institutionName, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(this.institutionName, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(institutionName);		
	}

	@Step("...entering specialisation...")
	public void enterSpecialisation(String specialisation) {
		eleUtil.waitForElementVisible(this.specialisation, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(this.specialisation, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(specialisation);		
	}

	@Step("...entering qualification Duration From Date...")
	public void enterqualificationDurationFromDate(String qualificationDurationStartDate) {
		String qualificationYearMonthArray[]=qualificationDurationStartDate.split("-");
		String qualificationMonth=qualificationYearMonthArray[0];
		int qualificationYear=Integer.parseInt(qualificationYearMonthArray[1]);

		eleUtil.waitForElementVisible(this.qualificationDurationFromDate, AppConstants.DEFAULT_SHORT_TIME_OUT).click();
		String yearArray[]=driver.findElement(By.xpath("(//td[@class='dp_caption'])[1]")).getText().split("-");
		int lowYear=Integer.parseInt(yearArray[0].trim());
		int highYear=Integer.parseInt(yearArray[1].trim());
		while(qualificationYear<lowYear ||qualificationYear>highYear) {
			if(qualificationYear<lowYear) {
				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_previous'])[1]")).click();
				lowYear=lowYear-12;
				highYear=highYear-12;
			}
			else if(qualificationYear>highYear) {
				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_next'])[1]")).click();
				lowYear=lowYear+12;
				highYear=highYear+12;
			}
		}

		driver.findElement(By.xpath("(//table[@class='dp_yearpicker dp_body']/tr/td[text()='"+qualificationYear+"'])[1]")).click();
		driver.findElement(By.xpath("(//table[@class='dp_monthpicker dp_body']/tr/td[text()='"+qualificationMonth+"'])[1]")).click();
	}




	@Step("...entering qualification Duration End Date...")
	public void enterqualificationDurationEndDate(String qualificationDurationEndDate) {

		String qualificationYearMonthArray[]=qualificationDurationEndDate.split("-");
		String qualificationMonth=qualificationYearMonthArray[0];
		int qualificationYear=Integer.parseInt(qualificationYearMonthArray[1]);

		eleUtil.waitForElementVisible(this.qualificationDurationEndDate, AppConstants.DEFAULT_SHORT_TIME_OUT).click();
		String yearArray[]=driver.findElement(By.xpath("(//td[@class='dp_caption'])[2]")).getText().split("-");
		int lowYear=Integer.parseInt(yearArray[0].trim());
		int highYear=Integer.parseInt(yearArray[1].trim());
		while(qualificationYear<lowYear ||qualificationYear>highYear) {
			if(qualificationYear<lowYear) {
				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_previous'])[2]")).click();
				lowYear=lowYear-12;
				highYear=highYear-12;
			}
			else if(qualificationYear>highYear) {
				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_next'])[2]")).click();
				lowYear=lowYear+12;
				highYear=highYear+12;
			}
		}

		driver.findElement(By.xpath("(//table[@class='dp_yearpicker dp_body']/tr/td[text()='"+qualificationYear+"'])[2]")).click();
		driver.findElement(By.xpath("(//table[@class='dp_monthpicker dp_body']/tr/td[text()='"+qualificationMonth+"'])[2]")).click();
	}

	@Step("...clicking Remove button in the qualification Details...")
	public void clickRemoveQualificationDetailsButton() {
		eleUtil.scrollToViewElement(removeQualificationDetailsButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, removeQualificationDetailsButton);
		eleUtil.doActionsClick(removeQualificationDetailsButton);
	}

	@Step("...clicking Back button in the Qualification Details...")
	public void clickBackButtonInQualificationDetailsPage() {
		eleUtil.scrollToViewElement(qualificationDetailsBackButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, qualificationDetailsBackButton);
		eleUtil.doActionsClick(qualificationDetailsBackButton);
	}

	@Step("...clicking Next button in the Qualification Details...")
	public void clickNextButtonInQualificationDetailsPage() {
		eleUtil.scrollToViewElement(qualificationDetailsNextButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, qualificationDetailsNextButton);
		eleUtil.doActionsClick(qualificationDetailsNextButton);
	}
	
	@Step("...directly move to previous employment details")
	public void moveToPreviousEmploymentDetailsTab() {
		driver.findElement(By.xpath("//li[@id='hcm-prev_emp-det']")).click();
		
	}

	//Previous Employment
	@Step("...clicking on Is fresher? toggle...")
	public void changeIsFresherToggle() {

		eleUtil.scrollToViewElement(isFresherToggle);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, isFresherToggle);
		eleUtil.doActionsClick(isFresherToggle);

	}
	@Step("...clicking on Is fresher? toggle...")
	public String isFresherToggleStatus() {

		WebElement checkbox = driver.findElement(By.id("switch4"));

		// Check the status of the toggle
		boolean isChecked = checkbox.isSelected();
		System.out.println(isChecked);
		if (isChecked) {
			return "ON";
		} else {
			return "OFF";
		}

	}

	@Step("...entering previous company name...")
	public void enterPreviousCompanyName(String companyName) {
		eleUtil.waitForElementVisible(this.companyName, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(this.companyName, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(companyName);
	}

	@Step("...entering previous designation...")
	public void enterPreviousDesignation(String designation) {
		eleUtil.waitForElementVisible(this.previousDesignation, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(this.previousDesignation, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(designation);		
	}

	//	@Step("...entering previous employment Duration From Date in add employee...")
	//	public void enterPreviousEmploymentFromDateInAddEmployee(String previousEmploymentFromDate) {
	//		eleUtil.scrollToViewElement(this.previousEmployementStartDate);
	//		String previousEmploymentYearMonthArray[]=previousEmploymentFromDate.split("-");
	//		String previousEmploymentMonth=previousEmploymentYearMonthArray[0];
	//		int previousEmploymentYear=Integer.parseInt(previousEmploymentYearMonthArray[1]);
	//
	//		eleUtil.waitForElementVisible(this.previousEmployementStartDate, AppConstants.DEFAULT_SHORT_TIME_OUT).click();
	//		
	//		String yearArray[]=driver.findElement(By.xpath("(//td[@class='dp_caption'])[3]")).getText().split("-");
	//		int lowYear=Integer.parseInt(yearArray[0].trim());
	//		int highYear=Integer.parseInt(yearArray[1].trim());
	//		while(previousEmploymentYear<lowYear ||previousEmploymentYear>highYear) {
	//			if(previousEmploymentYear<lowYear) {
	//				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_previous'])[3]")).click();
	//				lowYear=lowYear-12;
	//				highYear=highYear-12;
	//			}
	//			else if(previousEmploymentYear>highYear) {
	//				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_next'])[3]")).click();
	//				lowYear=lowYear+12;
	//				highYear=highYear+12;
	//			}
	//		}
	//		eleUtil.doActionsClick(By.xpath("(//table[@class='dp_yearpicker dp_body']/tr/td[text()='"+previousEmploymentYear+"'])[1]"));
	//		eleUtil.doActionsClick(By.xpath("(//table[@class='dp_monthpicker dp_body']/tr/td[text()='"+previousEmploymentMonth+"'])[1]"));
	////		driver.findElement(By.xpath("(//table[@class='dp_yearpicker dp_body']/tr/td[text()='"+previousEmploymentYear+"'])[1]")).click();
	////		driver.findElement(By.xpath("(//table[@class='dp_monthpicker dp_body']/tr/td[text()='"+previousEmploymentMonth+"'])[1]")).click();
	//	}
	//
	//	@Step("...entering previous Employment Duration End Date in add employee...")
	//	public void enterPreviousEmploymentDurationEndDateInAddEmployee(String previousEmploymentDurationEndDate) {
	//		
	//
	//		String previousEmploymentYearMonthArray[]=previousEmploymentDurationEndDate.split("-");
	//		String previousEmploymentMonth=previousEmploymentYearMonthArray[0];
	//		int previousEmploymentYear=Integer.parseInt(previousEmploymentYearMonthArray[1]);
	//		eleUtil.waitForElementVisible(this.previousEmployementEndDate, AppConstants.DEFAULT_SHORT_TIME_OUT).click();
	//		String yearArray[]=driver.findElement(By.xpath("(//td[@class='dp_caption'])[4]")).getText().split("-");
	//		int lowYear=Integer.parseInt(yearArray[0].trim());
	//		int highYear=Integer.parseInt(yearArray[1].trim());
	//		while(previousEmploymentYear<lowYear ||previousEmploymentYear>highYear) {
	//			if(previousEmploymentYear<lowYear) {
	//				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_previous'])[4]")).click();
	//				lowYear=lowYear-12;
	//				highYear=highYear-12;
	//			}
	//			else if(previousEmploymentYear>highYear) {
	//				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_next'])[4]")).click();
	//				lowYear=lowYear+12;
	//				highYear=highYear+12;
	//			}
	//		}
	//		driver.findElement(By.xpath("//div[@class='Zebra_DatePicker']/table[@class='dp_yearpicker dp_body']/tr/td[text()='"+previousEmploymentYear+"']")).click();
	//		driver.findElement(By.xpath("//div[@class='Zebra_DatePicker']/table[@class='dp_monthpicker dp_body']/tr/td[text()='"+previousEmploymentMonth+"']")).click();
	//	}

	@Step("...entering previous employment Duration From Date...")
	public void enterPreviousEmploymentFromDate(String previousEmploymentFromDate) {
		eleUtil.scrollToViewElement(this.previousEmployementStartDate);
		eleUtil.selectZebraCalenderDate(this.previousEmployementStartDate, previousEmploymentFromDate);
		//		String previousEmploymentYearMonthArray[]=previousEmploymentFromDate.split("-");
		//		String previousEmploymentMonth=previousEmploymentYearMonthArray[0];
		//		int previousEmploymentYear=Integer.parseInt(previousEmploymentYearMonthArray[1]);
		//
		//		eleUtil.waitForElementVisible(this.previousEmployementStartDate, AppConstants.DEFAULT_SHORT_TIME_OUT).click();
		//		
		//		String yearArray[]=driver.findElement(By.xpath("(//td[@class='dp_caption'])[3]")).getText().split("-");
		//		int lowYear=Integer.parseInt(yearArray[0].trim());
		//		int highYear=Integer.parseInt(yearArray[1].trim());
		//		while(previousEmploymentYear<lowYear ||previousEmploymentYear>highYear) {
		//			if(previousEmploymentYear<lowYear) {
		//				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_previous'])[3]")).click();
		//				lowYear=lowYear-12;
		//				highYear=highYear-12;
		//			}
		//			else if(previousEmploymentYear>highYear) {
		//				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_next'])[3]")).click();
		//				lowYear=lowYear+12;
		//				highYear=highYear+12;
		//			}
		//		}
		//		eleUtil.doActionsClick(By.xpath("//div[@class='Zebra_DatePicker']/table[@class='dp_yearpicker dp_body']/tr/td[text()='"+previousEmploymentYear+"']"));
		//		eleUtil.doActionsClick(By.xpath("//div[@class='Zebra_DatePicker']/table[@class='dp_monthpicker dp_body']/tr/td[text()='"+previousEmploymentMonth+"']"));
		//		driver.findElement(By.xpath("(//table[@class='dp_yearpicker dp_body']/tr/td[text()='"+previousEmploymentYear+"'])[1]")).click();
		//		driver.findElement(By.xpath("(//table[@class='dp_monthpicker dp_body']/tr/td[text()='"+previousEmploymentMonth+"'])[1]")).click();
	}

	@Step("...entering previous Employment Duration End Date ...")
	public void enterPreviousEmploymentDurationEndDate(String previousEmploymentDurationEndDate) {
		eleUtil.selectZebraCalenderDate(this.previousEmployementEndDate, previousEmploymentDurationEndDate);

		//		String previousEmploymentYearMonthArray[]=previousEmploymentDurationEndDate.split("-");
		//		String previousEmploymentMonth=previousEmploymentYearMonthArray[0];
		//		int previousEmploymentYear=Integer.parseInt(previousEmploymentYearMonthArray[1]);
		//		eleUtil.waitForElementVisible(this.previousEmployementEndDate, AppConstants.DEFAULT_SHORT_TIME_OUT).click();
		//		String yearArray[]=driver.findElement(By.xpath("(//td[@class='dp_caption'])[4]")).getText().split("-");
		//		int lowYear=Integer.parseInt(yearArray[0].trim());
		//		int highYear=Integer.parseInt(yearArray[1].trim());
		//		while(previousEmploymentYear<lowYear ||previousEmploymentYear>highYear) {
		//			if(previousEmploymentYear<lowYear) {
		//				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_previous'])[4]")).click();
		//				lowYear=lowYear-12;
		//				highYear=highYear-12;
		//			}
		//			else if(previousEmploymentYear>highYear) {
		//				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[@class='dp_next'])[4]")).click();
		//				lowYear=lowYear+12;
		//				highYear=highYear+12;
		//			}
		//		}
		//		driver.findElement(By.xpath("//div[@class='Zebra_DatePicker']/table[@class='dp_yearpicker dp_body']/tr/td[text()='"+previousEmploymentYear+"']")).click();
		//		driver.findElement(By.xpath("//div[@class='Zebra_DatePicker']/table[@class='dp_monthpicker dp_body']/tr/td[text()='"+previousEmploymentMonth+"']")).click();
	}

	@Step("...entering previous company address...")
	public void enterPreviousCompanyAddress(String companyAddress) {
		eleUtil.waitForElementVisible(this.previousCompanyAddress, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(this.previousCompanyAddress, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(companyAddress);		
	}
	@Step("...checking Remove button is Displayed or not in the previous Employment Details...")
	public boolean checkIsRemoveButtonExistInPreviousEmploymentPage() {
		return eleUtil.doElementIsDisplayed(this.removePreviousEmployementDetailsButton);
	}
	@Step("...clicking Remove button in the previous Employment Details...")
	public void clickRemoveButtonInPreviousEmploymentPage() {
		eleUtil.scrollToViewElement(this.removePreviousEmployementDetailsButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, this.removePreviousEmployementDetailsButton);
		eleUtil.doActionsClick(this.removePreviousEmployementDetailsButton);
	}

	@Step("...clicking Save button in the previous Employment Details...")
	public void clickSaveButtonInPreviousEmploymentPage() {
		eleUtil.scrollToViewElement(this.previousEmployementSaveButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, this.previousEmployementSaveButton);
		eleUtil.doActionsClick(this.previousEmployementSaveButton);
	}
	@Step("...clicking Update button in the previous Employment Details...")
	public void clickUpdateButtonInPreviousEmploymentPage() {
		eleUtil.scrollToViewElement(this.previousEmployementUpdateButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, this.previousEmployementUpdateButton);
		eleUtil.doActionsClick(this.previousEmployementUpdateButton);
	}


	@Step("...getting success message text after employee created...")
	public String getSuccessMessageAfterEmployeeCreated() {
		eleUtil.scrollToViewElement(this.employeeCreatedSuccessMessage);
		eleUtil.waitForElementVisible(this.employeeCreatedSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.employeeCreatedSuccessMessage);
	}

	@Step("...checking success message is displayed text after employee created...")
	public boolean isSuccessMessageDisplayedAfterEmployeeCreated() {
		try {
			return eleUtil.getElement(this.employeeCreatedSuccessMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after employee created");
			return false;
		}
	}


	@Step("...clicking Ok button after employee created/updated successfully...")
	public void clickOkButtonAfterEmployeeCreatedOrUpdatedSuccessfully() {
		eleUtil.scrollToViewElement(this.successMessageOkButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, this.successMessageOkButton);
		eleUtil.doActionsClick(this.successMessageOkButton);
	}

	@Step("...getting success message text after employee updated...")
	public String getSuccessMessageAfterEmployeeUpdated() {
		eleUtil.scrollToViewElement(this.employeeUpdatedSuccessMessage);
		eleUtil.waitForElementVisible(this.employeeUpdatedSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.employeeUpdatedSuccessMessage);
	}

	@Step("...checking success message displayed after employee updated...")
	public boolean isSuccessMessageDisplayedAfterEmployeeUpdated() {
		try{
			return eleUtil.getElement(this.employeeUpdatedSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after employee updated");
			return false;
		}
	}





}

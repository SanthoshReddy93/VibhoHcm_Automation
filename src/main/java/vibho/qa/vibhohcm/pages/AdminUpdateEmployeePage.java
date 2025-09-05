package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminUpdateEmployeePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	//	Personal Details
	//private By personalDetails=By.id("hcm-personal-det");
	private By employeePhoneNumberCountryCode =By.xpath("(//div[@class='iti__flag-container'])[1]");
	private By employeePhoneNumber=By.name("phone_no");
	private By employeePhoneNumberRequiredErrorMessage=By.xpath("//input[@id='phone_no']/parent::div/child::ul/li[contains(text(),'This value is required.')]");
	private By employeePhoneNumberAlreadyExistErrorMessage=By.xpath("//input[@id='phone_no']/parent::div/child::ul/li[contains(text(),'Sorry, Mobile Number  already exists')]");
	private By employeePresentAddress=By.name("present_address");
	private By personalDetailsNextButton=By.xpath("(//button[text()='Next '])[1]");
	//	Company Details
	private By employmentType=By.name("employment_type");
	private By employeeReportingManager=By.name("reporting_manager_id");
	private By employeeHRManager=By.name("hr_manager_id");
	private By employeeDesignation=By.name("designation_id");
	private By employeeLeadManager=By.name("lead_manager_id");
	private By employeeFinanceManger=By.name("finance_manager_id");
	private By employeeClient=By.id("client_id");
	private By employeeClientManager=By.id("client_manager_id");
	private By leavesIncludedInTheContractYes=By.xpath("//label[@for='leaves_included_in_contract']");
	private By leavesIncludedInTheContractNo=By.xpath("//label[@for='leaves_included_in_contract2']");
	private By holidaysIncludedInTheContractYes=By.xpath("//label[@for='leaves_included_in_contract']");
	private By holidaysIncludedInTheContractNo=By.xpath("//label[@for='leaves_included_in_contract2']");
	private By companyDetailsBackButton=By.xpath("(//button[text()=' Back '])[1]");
	private By companyDetailsNextButton=By.xpath("(//button[text()='Next '])[2]");

	//	Bank Details
	private By employeeBankName=By.name("bank_name");
	private By employeeAccountNumber=By.name("account_number");
	private By employeeIFSCCode=By.name("ifsc_code");
	private By bankDetailsBackButton=By.xpath("(//button[text()=' Back '])[2]");
	private By bankDetailsNextButton=By.xpath("(//button[text()='Next '])[3]");

	//  Identification Details
	private By employeeIdentificationType=By.name("identification_type_id");
	private By employeeIdentificationNumber= By.name("identification_number");
	private By uploadFilesIdentificationDocument=By.name("simage");
	private By identificationDetailsBackButton=By.xpath("(//button[text()=' Back '])[3]");
	private By identificationDetailsNextButton=By.xpath("(//button[text()='Next '])[4]");

	//	Qualification Details
	private By addMoreButton=By.id("edit_edu_addmore");
	private By qualification= By.id("qualification_1");
	private By institutionName=By.id("institution_name_1");
	private By specialisation=By.id("specialisation_1");
	private By qualificationDurationFromDate=By.id("edu_duration_start_1");
	private By qualificationDurationEndDate=By.id("edu_duration_end_1");
	private By removeQualificationDetailsButton=By.xpath("(//a[text()=' Remove'])[1]");
	private By qualificationDetailsBackButton=By.xpath("(//button[text()=' Back '])[4]");
	private By qualificationDetailsNextButton=By.xpath("(//button[text()='Next '])[5]");


	//	Previous Employment
	private By previousEmployementUpdateButton=By.xpath("//button[text()=' Update']");
	private By employeeUpdatedSuccessMessage= By.xpath("//h2[text()='Employee Updated Successfully..']");
	private By successMessageOkButton=By.xpath("//button[text()='OK']");







	//2. Create a page constructor
	public AdminUpdateEmployeePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
//	Personal Details
	@Step("...selecting employee Phone Number CountryCode...")
	public void selectingEmployeePhoneNumberCountryCode(String countryCode) {
		eleUtil.scrollToViewElement(employeePhoneNumberCountryCode);
		eleUtil.doClick(employeePhoneNumberCountryCode);
		eleUtil.waitForElementPresence(By.xpath("(//span[@class='iti__dial-code' and text()='"+countryCode+"'])[1]"), AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}

	@Step("...entering employee phone Number...")
	public void enterEmployeePhoneNumber(String phoneNumber) {
		eleUtil.waitForElementVisible(employeePhoneNumber, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(employeePhoneNumber, phoneNumber);
	}

	@Step("...checking employee phone number required error message...")
	public boolean checkEmployeePhoneNumberRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.employeePhoneNumberRequiredErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...checking employee phone number already exist error message...")
	public boolean checkEmployeePhoneNumberAlreadyExistErrorMessage() {
		return eleUtil.waitForElementPresence(this.employeePhoneNumberAlreadyExistErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	@Step("...entering employee present address...")
	public void enterEmployeePresentAddress(String presentAddress) {
		eleUtil.waitForElementVisible(employeePresentAddress, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(employeePresentAddress, presentAddress);
	}
	@Step("...clicking Next button in the Personal Details...")
	public void clickNextButtonInPersonalDetailsPage() {
		eleUtil.scrollToViewElement(personalDetailsNextButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, personalDetailsNextButton);
		eleUtil.doActionsClick(personalDetailsNextButton);
	}



	//	Company Details
	@Step("...selecting employee designation...")
	public void selectEmployeeDesignation(String employeeDesignation) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeDesignation, employeeDesignation);
	}
	@Step("...selecting employee designation by index...")
	public String selectEmployeeDesignationRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeDesignation);
	}

	@Step("...selecting employment type...")
	public void selectEmploymentType(String employmentType) {
		eleUtil.doSelectDropDownByVisibleText(this.employmentType, employmentType);
	}

	@Step("...selecting employee employment type by index randomly...")
	public String selectEmployeeEmploymentTypeRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employmentType);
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
		//			eleUtil.scrollToViewElement(this.employeeIdentificationType); 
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
	@Step("...clicking Addmore button in the qualification Details...")
	public void clickqualificationAddMoreButton() {
		eleUtil.scrollToViewElement(addMoreButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, addMoreButton);
		eleUtil.doActionsClick(addMoreButton);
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

	@Step("...clicking Update button in the previous Employment Details...")
	public void clickUpdateButtonInPreviousEmploymentPage() {
		eleUtil.scrollToViewElement(this.previousEmployementUpdateButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, this.previousEmployementUpdateButton);
		eleUtil.doActionsClick(this.previousEmployementUpdateButton);
	}

	@Step("...getting success message text after employee updated...")
	public String getSuccessMessageAfterEmployeeUpdated() {
		eleUtil.scrollToViewElement(this.employeeUpdatedSuccessMessage);
		eleUtil.waitForElementVisible(this.employeeUpdatedSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.employeeUpdatedSuccessMessage);
	}

	@Step("...clicking Ok button after employee created/updated successfully...")
	public void clickOkButtonAfterEmployeeCreatedOrUpdatedSuccessfully() {
		eleUtil.scrollToViewElement(this.successMessageOkButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, this.successMessageOkButton);
		eleUtil.doActionsClick(this.successMessageOkButton);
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

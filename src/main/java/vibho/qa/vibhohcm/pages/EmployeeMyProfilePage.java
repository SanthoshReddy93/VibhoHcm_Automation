package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeMyProfilePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line


	//	Personal Details
	//private By MobileNumber=By.name("phone_no");
	//private By employeePresentAddress=By.name("present_address");
	private By personalDetailsNextButton=By.xpath("(//button[text()='Next '])[1]");


	//	Company Details
	//private By employmentType=By.name("employment_type");
	//private By employeeDesignation=By.name("designation_id");
	//private By employeeLeadManager=By.name("lead_manager_id");
	//private By employeeFinanceManger=By.name("finance_manager_id");
	private By companyDetailsBackButton=By.xpath("(//button[text()=' Back '])[1]");
	private By companyDetailsNextButton=By.xpath("(//button[text()='Next '])[2]");


	//  Qualification Details

	//private By qualification= By.id("qualification_1");
	//private By institutionName=By.id("institution_name_1");
	//private By specialisation=By.id("specialisation_1");
	//private By qualificationDurationFromDate=By.id("edu_duration_start_1");
	//private By qualificationDurationEndDate=By.id("edu_duration_end_1");
	private By qualificationDetailsBackButton=By.xpath("(//button[text()='Back'])[4]");
	private By qualificationDetailsNextButton=By.xpath("(//button[text()='Next '])[3]");

	//	Previous Employment
	private By previousEmploymentNextButton=By.xpath("(//button[text()='Next '])[4]");

	//	Bank Details
	//private By employeeBankName=By.name("bank_name");
	//private By employeeAccountNumber=By.name("account_number");
	//private By employeeIFSCCode=By.name("ifsc_code");
	private By bankDetailsBackButton=By.xpath("(//button[text()=' Back '])[2]");
	private By bankDetailsNextButton=By.xpath("(//button[text()='Next '])[5]");

	//  Identification Details
	//private By employeeIdentificationType=By.name("identification_type_id");
	//private By employeeIdentificationNumber= By.name("identification_number");

	//private By identificationDetailsBackButton=By.xpath("(//button[text()=' Back '])[3]");


	//2. Create a page constructor
	public EmployeeMyProfilePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//3. Create page actions/Methods

	//	Personal Details

	@Step("...checking phonenumber displayed or not")
	public String getThePhoneNumberDisplayed() {
		By phoneNumber=By.name("phone_no");
		String displayedPhoneNumber=eleUtil.getElementAttribute(phoneNumber, "value");
		return displayedPhoneNumber;
	}
	@Step("...checking present address displayed or not")
	public String getPresentAddressDisplayed() {
		By PresentAddress=By.name("present_address");
		String displayedPresentAddress=eleUtil.doElementGetText(PresentAddress);
		return displayedPresentAddress;
	}
	@Step("...clicking Next button in the Personal Details...")
	public void clickNextButtonInPersonalDetailsPage() {
		eleUtil.scrollToViewElement(personalDetailsNextButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, personalDetailsNextButton);
		eleUtil.doActionsClick(personalDetailsNextButton);
	}

	//	Company Details

	@Step("...checking  employee designation displayed or not...")
	public String getEmployeeDesignation() {
		By employeDesignation=By.name("designation_id");
		Select dropdown= new Select(driver.findElement(employeDesignation));
		String selectedElement=dropdown.getFirstSelectedOption().getText();
		return selectedElement;

	}
	@Step("...checking  employee type displayed or not...")
	public String getEmployeeType() {
		By employeeType=By.name("employment_type");
		Select dropdown= new Select(driver.findElement(employeeType));
		String selectedElement=dropdown.getFirstSelectedOption().getText();
		return selectedElement;
	}


	@Step("...checking  employee lead manager  displayed or not...")
	public String getEmployeeLeadManager() {
		By employeeLeadManager=By.name("lead_manager_id");
		Select dropdown= new Select(driver.findElement(employeeLeadManager));
		String selectedElement=dropdown.getFirstSelectedOption().getText();
		return selectedElement;
	}

	@Step("...checking  employee finance manager  displayed or not...")
	public String getEmployeeFinanceManager() {
		By employeeFinanceManager=By.name("finance_manager_id");

		Select dropdown= new Select(driver.findElement(employeeFinanceManager));
		String selectedElement=dropdown.getFirstSelectedOption().getText();
		return selectedElement;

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

	// Qualification Details

	@Step("...checking  employee qualification  displayed or not...")
	public String getDisplayedQualification() {
		By employeeQualification= By.id("qualification_2");
		String diplayedQualification=eleUtil.getElementAttribute(employeeQualification, "value");
		return diplayedQualification;

	}

	@Step("...checking  employee institution name  displayed or not...")
	public String getInstitutionNameDisplayed() {
		By employeeinstitution=By.id("institution_name_2");
		return eleUtil.getElementAttribute(employeeinstitution, "value");
		
	}

	@Step("...checking  employee specialisation  displayed or not...")
	public String getSpecialisationDisplayed() {
		By employeeSpecialisation=By.id("specialisation_2");
		return eleUtil.getElementAttribute(employeeSpecialisation, "value");

	}

	@Step("...checking  employee qualification duration start date displayed or not...")
	public String getQualificationDurationFromDateDisplayed() {
		By qualificationDurationFromDate=By.id("edu_duration_start_2");
		return eleUtil.getElementAttribute(qualificationDurationFromDate, "value");
	}

	@Step("...checking  employee qualification duration end Date  displayed or not...")
	public String getQualificationDurationEndDateDisplayed() {
		By qualificationDurationEndDate1=By.id("edu_duration_end_2");
		return eleUtil.getElementAttribute(qualificationDurationEndDate1, "value");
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

	//	Previous Employment

	@Step("...clicking Next button in the previous employment Details...")
	public void clickNextButtonInpreviousEmploymentPage() {
		eleUtil.scrollToViewElement(previousEmploymentNextButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, previousEmploymentNextButton);
		eleUtil.doActionsClick(previousEmploymentNextButton);
	}


	// Bank Details

	@Step("...checking  employee bank name displayed or not...")
	public String getBankNameDisplayed() {
		By employeeBankName=By.name("bank_name");
		return eleUtil.getElementAttribute(employeeBankName, "value");
	}

	@Step("...checking  employee bank account number displayed or not...")
	public String getBankAccountNumberDisplayed() {
		By bankAccountNumber=By.name("account_number");
		return eleUtil.getElementAttribute(bankAccountNumber, "value");
	}

	@Step("...checking  employee bank IFSC code displayed or not...")
	public String getBankIfscCodeDisplayedOrNot() {
		By bankIFSC=By.name("ifsc_code");
		return eleUtil.getElementAttribute(bankIFSC, "value");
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

	@Step("...checking  employee identification type displayed or not...")
	public String getIdentificationTypeDisplayed() {
		By employeeIdentificationType=By.name("identification_type_id");

		Select dropdown= new Select(driver.findElement(employeeIdentificationType));
		String selectedElement=dropdown.getFirstSelectedOption().getText();
		return selectedElement;
	}

	@Step("...checking  employee identification number displayed or not...")
	public String getIdentificationNumberDisplayed() {
		By employeeidentificationNumber =By.name("identification_number");
		return eleUtil.getElementAttribute(employeeidentificationNumber, "value");
	}
}



package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class EmployeeMyProfilePageTest extends BaseTest {
	String employeePhoneNumber=testUtil.generateRandomNumberAsString(10);
	String presentAddress="present address "+testUtil.generateRandomText(6);
	String bankName=testUtil.generateRandomText(6);
	String accountNumber=testUtil.generateRandomNumberAsString(12);
	String iFSCCode=" India "+testUtil.generateRandomNumberAsString(4);
	String identificationNumber=testUtil.generateRandomNumberAsString(12);
	String qualification=testUtil.generateRandomText(5);
	String institutionName=testUtil.generateRandomText(6);
	String specialisation=testUtil.generateRandomText(5);

	@Test
	public void employeeMyProfilePagetest() throws InterruptedException {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminEmployeePage=adminHomePage.clickOnEmployeeTab();
		Thread.sleep(3000);
		adminEmployeeManagementPage= adminEmployeePage.clickOnEmployeeManagementTab();
		adminEmployeeManagementPage.clickExpandableSearchButton();
		adminEmployeeManagementPage.enterSearchKeyInSearchBar(prop.getProperty("employeeId").trim());
		Thread.sleep(5000);
		adminEmployeeManagementPage.clickDropdownMenuButton();
		adminEmployeeManagementPage.clickEditButtonInDropdownMenu();
		// Personal Details
		adminEmployeeManagementPage.enterEmployeePhoneNumber(employeePhoneNumber);
		adminEmployeeManagementPage.enterEmployeePresentAddress(presentAddress);
		adminEmployeeManagementPage.clickNextButtonInPersonalDetailsPage();
		// Company Details
		String employeeDesignation=adminEmployeeManagementPage.selectEmployeeDesignationRandomlyByIndexAndGetText();
		String employeeType=adminEmployeeManagementPage.selectEmployeeEmploymentTypeRandomlyByIndexAndGetText();
		String employeeLeadManager=adminEmployeeManagementPage.selectLeadManagerRandomlyByIndexAndGetText();
		String employeeFinanaceManager=adminEmployeeManagementPage.selectFinanceManagerRandomlyByIndexAndGetText();
		adminEmployeeManagementPage.clickNextButtonInCompanyDetailsPage();
		// Bank Details
		adminEmployeeManagementPage.enterEmployeeBankName(bankName);
		adminEmployeeManagementPage.enterEmployeeBankAccountNumber(accountNumber);
		adminEmployeeManagementPage.enterEmployeeBankIFSCCode(iFSCCode);
		adminEmployeeManagementPage.clickNextButtonInBankDetailsPage();  
		// Identification Details
		String identifcationType=adminEmployeeManagementPage.selectIdentificationTypeRandomlyByIndexAndGetText();
		adminEmployeeManagementPage.enterIdentificationNumber(identificationNumber);
		adminEmployeeManagementPage.clickNextButtonInIdentificationDetailsPage();
		// Qualification Details
		adminEmployeeManagementPage.enterQualification(qualification);
		adminEmployeeManagementPage.enterInstitutionName(institutionName);
		adminEmployeeManagementPage.enterSpecialisation(specialisation);
		//adminEmployeeManagementPage.enterqualificationDurationFromDate("Jun-2018");
		//adminEmployeeManagementPage.enterqualificationDurationEndDate("Mar-2022");
		adminEmployeeManagementPage.clickNextButtonInQualificationDetailsPage();
		// Previous Employment
		adminEmployeeManagementPage.clickUpdateButtonInPreviousEmploymentPage();
		Assert.assertEquals(adminEmployeeManagementPage.getSuccessMessageAfterEmployeeUpdated(), "Employee Updated Successfully..");
		adminEmployeeManagementPage.clickOkButtonAfterEmployeeCreatedOrUpdatedSuccessfully();

		adminHomePage.clickLogoutButton();
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeeMyProfilePage=employeeHomePage.clickOnMyProfileTab();

		// Personal Details
		Assert.assertEquals(employeeMyProfilePage.getThePhoneNumberDisplayed(),employeePhoneNumber );
		Assert.assertEquals(employeeMyProfilePage.getPresentAddressDisplayed(),presentAddress);
		employeeMyProfilePage.clickNextButtonInPersonalDetailsPage();
		// Company Details
		Assert.assertEquals(employeeMyProfilePage.getEmployeeDesignation(), employeeDesignation);
		Assert.assertEquals(employeeMyProfilePage.getEmployeeType(),employeeType);
		
		Assert.assertEquals(employeeMyProfilePage.getEmployeeLeadManager(), employeeLeadManager);
		Assert.assertEquals(employeeMyProfilePage.getEmployeeFinanceManager(), employeeFinanaceManager);
		employeeMyProfilePage.clickNextButtonInCompanyDetailsPage();
		
		//qualification details
		Assert.assertEquals(employeeMyProfilePage.getDisplayedQualification(), qualification);
		Assert.assertEquals(employeeMyProfilePage.getInstitutionNameDisplayed(), institutionName);
		Assert.assertEquals(employeeMyProfilePage.getSpecialisationDisplayed(),specialisation);
	    //Assert.assertEquals(employeeMyProfilePage.getQualificationDurationFromDateDisplayed(), "Jun-2018");
		//Assert.assertEquals(employeeMyProfilePage.getQualificationDurationEndDateDisplayed(), "Mar-2022");
		
		employeeMyProfilePage.clickNextButtonInQualificationDetailsPage();
		employeeMyProfilePage.clickNextButtonInpreviousEmploymentPage();
		
		//Bank Details
		Assert.assertEquals(employeeMyProfilePage.getBankNameDisplayed(), bankName);
		Assert.assertEquals(employeeMyProfilePage.getBankAccountNumberDisplayed(), accountNumber);
		Assert.assertEquals(employeeMyProfilePage.getBankIfscCodeDisplayedOrNot(), iFSCCode);
		employeeMyProfilePage.clickNextButtonInBankDetailsPage();
		
		//identification type
		Assert.assertEquals(employeeMyProfilePage.getIdentificationTypeDisplayed(), identifcationType);
		Assert.assertEquals(employeeMyProfilePage.getIdentificationNumberDisplayed(), identificationNumber);
		
	}
}

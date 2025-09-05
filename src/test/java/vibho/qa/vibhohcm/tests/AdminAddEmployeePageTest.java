   package vibho.qa.vibhohcm.tests;

import java.util.NoSuchElementException;
import java.util.Random;


import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.WebDriver;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.pages.AdminManagementPage;
import vibho.qa.vibhohcm.utils.ExcelUtil;

@Epic("EPIC-100: design Employee Management for vibhohcm")
@Story("US-AddEmployee: 101: design Add Employee and Update Employee features for vibhohcm ")
public class AdminAddEmployeePageTest extends BaseTest{
	String designationName="Automation "+testUtil.generateRandomText(10)+" Designation";
	String roleName="Automation "+testUtil.generateRandomText(5)+" role";
	String managerName;
	String identificationTypeName="Automation"+testUtil.generateRandomText(5)+"IT";
	String clientName="Automation "+testUtil.generateRandomText(10)+" client";
	String clientManagerName="Automation "+testUtil.generateRandomText(10)+"client manager";

	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminConfigurationMenuPage= adminHomePage.clickOnConfigurationMenuTab();
		adminDesignationsPage= adminConfigurationMenuPage.clickOnDesignationsTab();
		adminDesignationsPage.clickAddDesignationButton();
		adminDesignationsPage.enterDesignationName(designationName);
		adminDesignationsPage.clickSaveButton();
		if(adminDesignationsPage.isSuccessMessageDisplayedAfterSaving()) {
			adminDesignationsPage.clickOkButton();
		}
		adminRoleManagementPage= adminHomePage.clickOnRoleManagementTab();
		adminRoleManagementPage.clickAddRoleButton();
		adminRoleManagementPage.enterRoleName(roleName);
		adminRoleManagementPage.clickSaveButton();
		if(adminRoleManagementPage.isSuccessMessageDisplayedAfterSaving()) {
			adminRoleManagementPage.clickOkButton();
		}
		adminEmployeePage=adminHomePage.clickOnEmployeeTab();
		adminEmployeeManagementPage=adminEmployeePage.clickOnEmployeeManagementTab();
		adminEmployeeManagementPage.clickAddEmployeeButton();
		adminEmployeeManagementPage.enterEmployeeFirstName("Automation first name");
		adminEmployeeManagementPage.selectEmployeeGender("male");
		adminEmployeeManagementPage.enterEmployeeCompanyEmailId(testUtil.getRandomEmail());
		adminEmployeeManagementPage.enterEmployeePhoneNumber(testUtil.getRandomPhoneNumber());
		adminEmployeeManagementPage.clickNextButtonInPersonalDetailsPage();
		String employeeCode=adminEmployeeManagementPage.getEmployeeCode();
		adminEmployeeManagementPage.selectEmploymentType("Fixed term Employee");
		adminEmployeeManagementPage.selectEmployeeDateOfJoining("11-May-2024");
		adminEmployeeManagementPage.selectCandidateRole(roleName);
		adminEmployeeManagementPage.moveToQualificationDetailsTab();
		adminEmployeeManagementPage.clickRemoveQualificationDetailsButton();
		adminEmployeeManagementPage.clickNextButtonInQualificationDetailsPage();
		adminEmployeeManagementPage.clickSaveButtonInPreviousEmploymentPage();
		if(adminEmployeeManagementPage.isSuccessMessageDisplayedAfterEmployeeCreated()) {
			adminEmployeeManagementPage.clickOkButtonAfterEmployeeCreatedOrUpdatedSuccessfully();
		}
		adminConfigurationMenuPage= adminHomePage.clickOnConfigurationMenuTab();
		adminManagementPage= adminConfigurationMenuPage.clickOnManagementTab();

		adminManagementPage.clickAddManagementButton();
		managerName= "Automation First Name  ("+employeeCode+")";
		adminManagementPage.selectEmployeeToAddManagement(managerName);
		adminManagementPage.enterManagementDescription("Mangement Description");
		adminManagementPage.clickSaveButton();
		if(adminManagementPage.isSuccessMessageDisplyedAfterSaving()) {
			adminManagementPage.clickOkButton();
		}


		adminIdentificationTypePage= adminConfigurationMenuPage.clickOnIdentificationTypeTab();

		adminIdentificationTypePage.clickAddIdentificationTypeButton();
		adminIdentificationTypePage.enterIdentificationTypeName(identificationTypeName);
		adminIdentificationTypePage.clickSaveButton();
		if(adminIdentificationTypePage.isSuccessMessageDisplayedAfterSaving()) {
			adminIdentificationTypePage.clickOkButton();
		}


		adminClientManagementPage= adminConfigurationMenuPage.clickOnClientManagementTab();

		adminClientManagementPage.clickAddClientButton();
		adminClientManagementPage.enterClientName(clientName);
		adminClientManagementPage.clickSaveButton();
		if(adminClientManagementPage.isSuccessMessageDisplayedAfterSaving()) {
			adminClientManagementPage.clickOkButton();
		}


		adminClientManagersPage= adminConfigurationMenuPage.clickOnClientManagers();

		adminClientManagersPage.clickAddClientManagerButton();
		adminClientManagersPage.selectClientName(clientName);
		adminClientManagersPage.enterClientManagerName(clientManagerName);
		adminClientManagersPage.clickSaveButton();

		if(adminClientManagersPage.isSuccessMessageDisplayedAfterSaving()) {
			System.out.println("success message displayed in client manager");
			adminClientManagersPage.clickOkButton();
		}

	}


	private  String randomCompanyEmail=testUtil.getRandomEmail();
	private  String randomPersonalEmail=testUtil.getRandomEmail();
	private String randomPhoneNumber=testUtil.getRandomPhoneNumber();
	@Test(priority=1)
	public void addRandomEmployeeByFillingAllDetailsTest() {
		adminHomePage.clickOnEmployeeTab();
		adminEmployeeManagementPage.clickAddEmployeeButton();
		adminEmployeeManagementPage.enterEmployeeFirstName("Automation first name");
		adminEmployeeManagementPage.enterEmployeeLastName("Automantion last name");
		adminEmployeeManagementPage.selectEmployeeGender("male");
		adminEmployeeManagementPage.enterEmployeeCompanyEmailId(randomCompanyEmail);
		adminEmployeeManagementPage.enterEmployeePersonalEmailId(randomPersonalEmail);
		adminEmployeeManagementPage.selectingEmployeePhoneNumberCountryCode("+91");
		adminEmployeeManagementPage.enterEmployeePhoneNumber(randomPhoneNumber);
		adminEmployeeManagementPage.selectingDateOfBirthOfEmployee("25-Feb-2020");
		adminEmployeeManagementPage.choosingSignatureFileOfEmployee("hemanth sign.png");
		adminEmployeeManagementPage.enterEmployeePermanentAddress("Automation permanent Address");
		adminEmployeeManagementPage.enterEmployeePresentAddress("Automation present Address");
		adminEmployeeManagementPage.enterLocalContactName("Automation LCN");
		adminEmployeeManagementPage.enterLocalContactRelationship("automation LCR");
		adminEmployeeManagementPage.selectingLocalContactPhoneNumberCountryCode("+27");
		adminEmployeeManagementPage.enterLocalContactPhoneNumber(testUtil.getRandomPhoneNumber());
		adminEmployeeManagementPage.enterOverseasContactName("Automation OCN");
		adminEmployeeManagementPage.enterOverseasContactRelationship("Automation OCR");
		adminEmployeeManagementPage.selectingOverseasContactPhoneNumberCountryCode("+27");
		adminEmployeeManagementPage.enterOverseasPhoneNumber(testUtil.getRandomPhoneNumber());
		adminEmployeeManagementPage.clickNextButtonInPersonalDetailsPage();

		//company details
		Assert.assertTrue(adminEmployeeManagementPage.isEmployeeCodeDispalyed());
		System.out.println(adminEmployeeManagementPage.getEmployeeCode());
		adminEmployeeManagementPage.selectEmployeeDesignation(designationName);
		adminEmployeeManagementPage.selectEmploymentType("Fixed term Employee");
		adminEmployeeManagementPage.selectEmployeeDateOfJoining("11-May-2024");
		adminEmployeeManagementPage.selectCandidateRole("Employee");
		adminEmployeeManagementPage.selectReportingManagerByClicks(managerName);
		adminEmployeeManagementPage.selectHRManagerByClicks(managerName);
		adminEmployeeManagementPage.selectLeadManagerByClicks(managerName);
		adminEmployeeManagementPage.selectFinanceManagerByClicks(managerName);
		adminEmployeeManagementPage.selectClient(clientName);
		adminEmployeeManagementPage.selectClientManagerByClicks(clientManagerName+"("+clientName+")");
		adminEmployeeManagementPage.selectLeavesIncludedInContractOrNot("no");
		if(adminEmployeeManagementPage.isShiftTimingsFieldDisplayed()) {
		adminEmployeeManagementPage.selectShiftTimings(" General - (11:00:am To 08:00:pm) ");
		}
		adminEmployeeManagementPage.selectdoYouWantToEnableTheOnboardingForm("yes");
		adminEmployeeManagementPage.selectEmployeeProbationPeriod("11-Mar-2024");
		adminEmployeeManagementPage.enterEmployeeNoticePeriod("60");
		adminEmployeeManagementPage.clickNextButtonInCompanyDetailsPage();
		adminEmployeeManagementPage.enterEmployeeBankName("Automation BN");
		adminEmployeeManagementPage.selectEmployeeAccountType("Business Account");//Savings Account
		adminEmployeeManagementPage.enterEmployeeBeneficiaryName("Automatio FN");
		adminEmployeeManagementPage.enterEmployeeBankAccountNumber(testUtil.generateRandomNumberAsString(10));
		adminEmployeeManagementPage.enterEmployeeBankIFSCCode("AutomationIFSC");
		adminEmployeeManagementPage.clickNextButtonInBankDetailsPage();
		adminEmployeeManagementPage.selectIdentificationType(identificationTypeName);
		adminEmployeeManagementPage.enterIdentificationNumber(testUtil.generateRandomNumberAsString(10));
		adminEmployeeManagementPage.choosingIdentificationDocumentOfEmployee("hemanth identification document.png");
		adminEmployeeManagementPage.clickNextButtonInIdentificationDetailsPage();
		//		adminEmployeeManagementPage.moveToQualificationDetailsTab();
		adminEmployeeManagementPage.enterQualification("Automation Qualification");
		adminEmployeeManagementPage.enterInstitutionName("Automation IN");
		adminEmployeeManagementPage.enterSpecialisation("Automation Specialisation");
		adminEmployeeManagementPage.enterqualificationDurationFromDate("Apr-2023");
		adminEmployeeManagementPage.enterqualificationDurationEndDate("Mar-2024");
		//		adminEmployeeManagementPage.clickRemoveQualificationDetailsButton();
		adminEmployeeManagementPage.clickNextButtonInQualificationDetailsPage();
		adminEmployeeManagementPage.changeIsFresherToggle();
		adminEmployeeManagementPage.enterPreviousCompanyName("previous company");
		adminEmployeeManagementPage.enterPreviousDesignation("Automation previous des");
		adminEmployeeManagementPage.enterPreviousEmploymentFromDate("Sep-2023");
		adminEmployeeManagementPage.enterPreviousEmploymentDurationEndDate("Jan-2024");
		adminEmployeeManagementPage.enterPreviousCompanyAddress("automation previous company");
		adminEmployeeManagementPage.clickSaveButtonInPreviousEmploymentPage();
		Assert.assertTrue(adminEmployeeManagementPage.isSuccessMessageDisplayedAfterEmployeeCreated());
		adminEmployeeManagementPage.clickOkButtonAfterEmployeeCreatedOrUpdatedSuccessfully();
	}

	@Test(priority=2)
	public void searchingRandomEmployeeByFillingAllDetailsTest() throws InterruptedException {

		adminEmployeeManagementPage.clickExpandableSearchButton();
		adminEmployeeManagementPage.enterSearchKeyInSearchBar(randomCompanyEmail);
		Assert.assertTrue(adminEmployeeManagementPage.getEmailIdOfEmployeeAfterSearching(randomCompanyEmail).equals(randomCompanyEmail)); 
	}
	@Test(priority=3)
	public void updateRandomEmployeeByFillingAllDetailsTest() throws InterruptedException {
		adminEmployeeManagementPage.clickDropdownMenuButtonAfterSearching(randomCompanyEmail, randomCompanyEmail);
		adminEmployeeManagementPage.clickEditButtonInDropdownMenu();
		adminEmployeeManagementPage.enterEmployeeFirstName("New Automation first name");
		adminEmployeeManagementPage.enterEmployeeLastName("New Automantion last name");
		adminEmployeeManagementPage.selectEmployeeGender("female");
		adminEmployeeManagementPage.enterEmployeeCompanyEmailId("new"+randomCompanyEmail);
		adminEmployeeManagementPage.enterEmployeePersonalEmailId("new"+randomPersonalEmail);

		adminEmployeeManagementPage.enterEmployeePhoneNumber(randomPhoneNumber+1);
		adminEmployeeManagementPage.selectingDateOfBirthOfEmployee("27-Feb-2020");
		adminEmployeeManagementPage.choosingSignatureFileOfEmployee("hemanth sign.png");
		adminEmployeeManagementPage.enterEmployeePermanentAddress("New Automation permanent Address");
		adminEmployeeManagementPage.enterEmployeePresentAddress("New Automation present Address");
		adminEmployeeManagementPage.enterLocalContactName("New Automation LCN");
		adminEmployeeManagementPage.enterLocalContactRelationship("New automation LCR");
		adminEmployeeManagementPage.enterLocalContactPhoneNumber(testUtil.getRandomPhoneNumber()+1);
		adminEmployeeManagementPage.enterOverseasContactName("New Automation OCN");
		adminEmployeeManagementPage.enterOverseasContactRelationship("New Automation OCR");
		adminEmployeeManagementPage.enterOverseasPhoneNumber(testUtil.getRandomPhoneNumber()+1);
		adminEmployeeManagementPage.clickNextButtonInPersonalDetailsPage();

		//company details
		Assert.assertTrue(adminEmployeeManagementPage.isEmployeeCodeDispalyed());
		System.out.println(adminEmployeeManagementPage.getEmployeeCode());
		adminEmployeeManagementPage.selectEmployeeDesignation(designationName);
		adminEmployeeManagementPage.selectEmploymentType("Fixed term Employee");
		adminEmployeeManagementPage.selectEmployeeDateOfJoining("12-May-2024");
		adminEmployeeManagementPage.selectCandidateRole("Employee");
		adminEmployeeManagementPage.selectReportingManagerByClicks(managerName);
		adminEmployeeManagementPage.selectHRManagerByClicks(managerName);
		adminEmployeeManagementPage.selectLeadManagerByClicks(managerName);
		adminEmployeeManagementPage.selectFinanceManagerByClicks(managerName);
		adminEmployeeManagementPage.selectClient(clientName);
		adminEmployeeManagementPage.selectClientManagerByClicks(clientManagerName+"("+clientName+")");
		adminEmployeeManagementPage.selectLeavesIncludedInContractOrNot("no");
		adminEmployeeManagementPage.selectShiftTimings(" General - (11:00:am To 08:00:pm) ");
		adminEmployeeManagementPage.selectdoYouWantToEnableTheOnboardingForm("yes");
		adminEmployeeManagementPage.selectEmployeeProbationPeriod("11-Mar-2024");
		adminEmployeeManagementPage.enterEmployeeNoticePeriod("60");
		adminEmployeeManagementPage.clickNextButtonInCompanyDetailsPage();
		adminEmployeeManagementPage.enterEmployeeBankName("Automation BN");
		adminEmployeeManagementPage.selectEmployeeAccountType("Business Account");//Savings Account
		adminEmployeeManagementPage.enterEmployeeBeneficiaryName("new Automatio FN");
		adminEmployeeManagementPage.enterEmployeeBankAccountNumber(testUtil.generateRandomNumberAsString(10));
		adminEmployeeManagementPage.enterEmployeeBankIFSCCode("AutomationIFSC");
		adminEmployeeManagementPage.clickNextButtonInBankDetailsPage();
		adminEmployeeManagementPage.selectIdentificationType(identificationTypeName);
		adminEmployeeManagementPage.enterIdentificationNumber(testUtil.generateRandomNumberAsString(10));
		adminEmployeeManagementPage.choosingIdentificationDocumentOfEmployee("hemanth identification document.png");
		adminEmployeeManagementPage.clickNextButtonInIdentificationDetailsPage();
		//		adminEmployeeManagementPage.moveToQualificationDetailsTab();
		adminEmployeeManagementPage.enterQualification("Automation Qualification");
		adminEmployeeManagementPage.enterInstitutionName("Automation IN");
		adminEmployeeManagementPage.enterSpecialisation("Automation Specialisation");
		adminEmployeeManagementPage.enterqualificationDurationFromDate("Apr-2023");
		adminEmployeeManagementPage.enterqualificationDurationEndDate("Mar-2024");
		//		adminEmployeeManagementPage.clickRemoveQualificationDetailsButton();
		adminEmployeeManagementPage.clickNextButtonInQualificationDetailsPage();
		adminEmployeeManagementPage.clickUpdateButtonInPreviousEmploymentPage();
		Assert.assertTrue(adminEmployeeManagementPage.isSuccessMessageDisplayedAfterEmployeeUpdated());
		if(adminEmployeeManagementPage.isSuccessMessageDisplayedAfterEmployeeUpdated()) {
		adminEmployeeManagementPage.clickOkButtonAfterEmployeeCreatedOrUpdatedSuccessfully();
		}
	
	}

	@Test(priority=4)
	public void addRandomEmployeeByFillingRequiredDetailsTest() {
		adminHomePage.clickOnEmployeeTab();
		adminEmployeeManagementPage.clickAddEmployeeButton();
		adminEmployeeManagementPage.enterEmployeeFirstName("Automation first name");
		adminEmployeeManagementPage.selectEmployeeGender("male");
		adminEmployeeManagementPage.enterEmployeeCompanyEmailId(testUtil.getRandomEmail());
		adminEmployeeManagementPage.enterEmployeePhoneNumber(testUtil.getRandomPhoneNumber());
		adminEmployeeManagementPage.clickNextButtonInPersonalDetailsPage();

		//company details
		Assert.assertTrue(adminEmployeeManagementPage.isEmployeeCodeDispalyed());

		adminEmployeeManagementPage.selectEmploymentType("Fixed term Employee");
		adminEmployeeManagementPage.selectEmployeeDateOfJoining("11-May-2024");
		adminEmployeeManagementPage.selectCandidateRole("Employee");
		adminEmployeeManagementPage.selectLeavesIncludedInContractOrNot("yes");

		adminEmployeeManagementPage.selectdoYouWantToEnableTheOnboardingForm("no");

		adminEmployeeManagementPage.enterEmployeeNoticePeriod("30");
		adminEmployeeManagementPage.moveToQualificationDetailsTab();
		adminEmployeeManagementPage.enterQualification("Automation Qualification");
		adminEmployeeManagementPage.enterInstitutionName("Automation IN");
		adminEmployeeManagementPage.enterSpecialisation("Automation Specialisation");
		adminEmployeeManagementPage.enterqualificationDurationFromDate("Apr-2023");
		adminEmployeeManagementPage.enterqualificationDurationEndDate("Mar-2024");
		//		adminEmployeeManagementPage.clickRemoveQualificationDetailsButton();
		adminEmployeeManagementPage.clickNextButtonInQualificationDetailsPage();

		adminEmployeeManagementPage.clickSaveButtonInPreviousEmploymentPage();
		Assert.assertTrue(adminEmployeeManagementPage.isSuccessMessageDisplayedAfterEmployeeCreated());
		adminEmployeeManagementPage.clickOkButtonAfterEmployeeCreatedOrUpdatedSuccessfully();
	}




	@Test(priority=5)
	public void requiredFieldsErrorMessagesDisplayingOrNotInPersonalDetailsTest(){
		adminHomePage.clickOnEmployeeTab();
		adminEmployeeManagementPage.clickAddEmployeeButton();
		adminEmployeeManagementPage.clickNextButtonInPersonalDetailsPage();
		softAssert.assertTrue(adminEmployeeManagementPage.checkEmployeeFirstnameRequiredErrorMessage());
		softAssert.assertTrue(adminEmployeeManagementPage.checkEmployeeCompanyEmailIdRequiredErrorMessage());
		softAssert.assertTrue(adminEmployeeManagementPage.checkEmployeePhoneNumberRequiredErrorMessage());	
	}

	@Test(priority=6)
	public void requiredFieldsErrorMessagesDisplayingOrNotInCompanyDetailsTest(){
		adminHomePage.clickOnEmployeeTab();
		adminEmployeeManagementPage.clickAddEmployeeButton();
		adminEmployeeManagementPage.enterEmployeeFirstName("Automation FirstName");
		adminEmployeeManagementPage.enterEmployeeCompanyEmailId(testUtil.getRandomEmail());
		adminEmployeeManagementPage.enterEmployeePhoneNumber(testUtil.getRandomPhoneNumber());
		adminEmployeeManagementPage.clickNextButtonInPersonalDetailsPage();
		adminEmployeeManagementPage.clickNextButtonInCompanyDetailsPage();
		softAssert.assertTrue(adminEmployeeManagementPage.checkEmploymentTypeRequiredErrorMessage());
		softAssert.assertTrue(adminEmployeeManagementPage.checkEmployeeDateOfJoiningRequiredErrorMessage());
	}



}


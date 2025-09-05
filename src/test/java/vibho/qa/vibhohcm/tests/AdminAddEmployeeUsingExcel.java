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
import vibho.qa.vibhohcm.utils.ExcelUtil;

@Epic("EPIC-100: design Home page for vibhohcm")
@Story("US-Login: 101: design Home page features for vibhohcm ")
public class AdminAddEmployeeUsingExcel extends BaseTest{
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminEmployeePage=adminHomePage.clickOnEmployeeTab();
		adminEmployeeManagementPage=adminEmployeePage.clickOnEmployeeManagementTab();
	}

	@DataProvider
	public Object[][] getEmployeeTestData(){
		Object employeeData[][]=ExcelUtil.getTestData("addEmployeeData");
		return employeeData;
	}
	@Test(priority=1, dataProvider = "getEmployeeTestData")
	public void addEmployeeFromExcelTest(String firstName, String lastName, String gender, String companyEmail, String personalEmail, String countryCode, String phoneNumber, 
			String dateOfBirth, String signature,String permanentAddress, String presentAddress, String localContactName, String localContactRelationship, String localContactCountryCode, String localContactMobileNumber,
			String overseasContactName, String overseasContactRelationship, String overseasContactCountryCode, String overseasContactMobileNumber,
			String employeeDesignation, String employmentType, String dateOfJoining, String candidateRole, String reportingManager, String hRManager, String leadManager, String financeManager,
			String client, String clientManager, String leavesIncludedInContract, String shiftTimings, String enableOnBoardingForm, String probationPeriod, String noticePeriod,
			String bankName, String accountType, String beneficiaryName, String accountNumber, String iFSCCode,
			String identificationType, String identificationNumber, String identificationDocument,
			String qualification, String institutionName, String specialisation, String qualificationDurationStartDate, String qualificationDurationEndDate,
			String isFresher,String previousCompanyName, String previousDesignation, String previousEmploymentStartDate, String previousEmploymentEndDate, String previousEmploymentCompanyAddress ) {

		try {
			adminEmployeeManagementPage.clickAddEmployeeButton();


			adminEmployeeManagementPage.enterEmployeeFirstName(firstName); 
			if(lastName!="") {
				adminEmployeeManagementPage.enterEmployeeLastName(lastName);
			}
			adminEmployeeManagementPage.selectEmployeeGender(gender);
			adminEmployeeManagementPage.enterEmployeeCompanyEmailId(companyEmail);
			if(personalEmail!="") {
				adminEmployeeManagementPage.enterEmployeePersonalEmailId(personalEmail);
			}
			if(countryCode!="") {
				adminEmployeeManagementPage.selectingEmployeePhoneNumberCountryCode(countryCode);
			}
			adminEmployeeManagementPage.enterEmployeePhoneNumber(phoneNumber);
			if(dateOfBirth!="") {
				adminEmployeeManagementPage.selectingDateOfBirthOfEmployee(dateOfBirth);
			}
			if(signature!="") {
				adminEmployeeManagementPage.choosingSignatureFileOfEmployee(signature);
			}
			if(permanentAddress!="") {
				adminEmployeeManagementPage.enterEmployeePermanentAddress(permanentAddress);
			}
			if(presentAddress!="") {
				adminEmployeeManagementPage.enterEmployeePresentAddress(presentAddress);
			}
			if(localContactName!="") {
				adminEmployeeManagementPage.enterLocalContactName(localContactName);
			}
			if(localContactRelationship!="") {
				adminEmployeeManagementPage.enterLocalContactRelationship(localContactRelationship);
			}
			if(localContactCountryCode!="") {
				adminEmployeeManagementPage.selectingLocalContactPhoneNumberCountryCode(localContactCountryCode);
			}
			if(localContactMobileNumber!="") {
				adminEmployeeManagementPage.enterLocalContactPhoneNumber(localContactMobileNumber);
			}
			if(overseasContactName!="") {
				adminEmployeeManagementPage.enterOverseasContactName(overseasContactName);
			}
			if(overseasContactRelationship!="") {
				adminEmployeeManagementPage.enterOverseasContactRelationship(overseasContactRelationship);
			}
			if(overseasContactCountryCode!="") {
				adminEmployeeManagementPage.selectingOverseasContactPhoneNumberCountryCode(overseasContactCountryCode);
			}
			if(overseasContactMobileNumber!="") {
				adminEmployeeManagementPage.enterOverseasPhoneNumber(overseasContactMobileNumber);
			}

			adminEmployeeManagementPage.clickNextButtonInPersonalDetailsPage();


			//		Assert.assertEquals(adminEmployeeManagementPage.getEmployeeCode(), "DEV110");
			//		System.out.println(adminEmployeeManagementPage.getEmployeeCode());
			if(employeeDesignation!="") {
				adminEmployeeManagementPage.selectEmployeeDesignation(employeeDesignation);
			}
			if(employmentType!="") {
				adminEmployeeManagementPage.selectEmploymentType(employmentType);
			}
			if(dateOfJoining!="") {
				adminEmployeeManagementPage.selectEmployeeDateOfJoining(dateOfJoining);
			}
			if(candidateRole!="") {
				adminEmployeeManagementPage.selectCandidateRole(candidateRole);
			}
			if(reportingManager!="") {
				adminEmployeeManagementPage.selectReportingManager(reportingManager);
			}
			if(hRManager!="") {
				adminEmployeeManagementPage.selectHRManager(hRManager);
			}
			if(leadManager!="") {
				adminEmployeeManagementPage.selectLeadManager(leadManager);
			}
			if(financeManager!="") {
				adminEmployeeManagementPage.selectFinanceManager(financeManager);
			}
			if(client!="") {
				adminEmployeeManagementPage.selectClient(client);
			}
			if(clientManager!="") {
				adminEmployeeManagementPage.selectClientManager(clientManager);
			}
			if(leavesIncludedInContract!="") {
				adminEmployeeManagementPage.selectLeavesIncludedInContractOrNot(leavesIncludedInContract);
			}
			if(shiftTimings!="") {
				adminEmployeeManagementPage.selectShiftTimings(shiftTimings);
			}
			if(enableOnBoardingForm!="") {
				adminEmployeeManagementPage.selectdoYouWantToEnableTheOnboardingForm(enableOnBoardingForm);
			}
			if(probationPeriod!="") {
				adminEmployeeManagementPage.selectEmployeeProbationPeriod(probationPeriod);
			}
			if(noticePeriod!="") {
				adminEmployeeManagementPage.enterEmployeeNoticePeriod(noticePeriod);
			}

			adminEmployeeManagementPage.clickNextButtonInCompanyDetailsPage();

			if(bankName!="") {
				adminEmployeeManagementPage.enterEmployeeBankName(bankName);
			}
			if(accountType!="") {
				adminEmployeeManagementPage.selectEmployeeAccountType(accountType);//Savings Account
			}
			if(beneficiaryName!="") {
				adminEmployeeManagementPage.enterEmployeeBeneficiaryName(beneficiaryName);
			}
			if(accountNumber!="") {
				adminEmployeeManagementPage.enterEmployeeBankAccountNumber(accountNumber);
			}
			if(iFSCCode!="") {
				adminEmployeeManagementPage.enterEmployeeBankIFSCCode(iFSCCode);
			}
			adminEmployeeManagementPage.clickNextButtonInBankDetailsPage();
			if(identificationType!="") {
				adminEmployeeManagementPage.selectIdentificationType(identificationType);
			}
			if(identificationNumber!="") {
				adminEmployeeManagementPage.enterIdentificationNumber(identificationNumber);
			}
			if(identificationDocument!="") {
				adminEmployeeManagementPage.choosingIdentificationDocumentOfEmployee(identificationDocument);
			}
			adminEmployeeManagementPage.clickNextButtonInIdentificationDetailsPage();
			//		adminEmployeeManagementPage.moveToQualificationDetailsTab();
			if(qualification!="" && institutionName!="" && specialisation!="" && qualificationDurationStartDate!="" && qualificationDurationEndDate!="") {
				if(qualification!="") {
					adminEmployeeManagementPage.enterQualification(qualification);
				}
				if(institutionName!="") {
					adminEmployeeManagementPage.enterInstitutionName(institutionName);
				}
				if(specialisation!="") {
					adminEmployeeManagementPage.enterSpecialisation(specialisation);
				}
				if(qualificationDurationStartDate!="") {
					adminEmployeeManagementPage.enterqualificationDurationFromDate(qualificationDurationStartDate);
				}
				if(qualificationDurationEndDate!="") {
					adminEmployeeManagementPage.enterqualificationDurationEndDate(qualificationDurationEndDate);
				}
			}
			else {
				adminEmployeeManagementPage.clickRemoveQualificationDetailsButton();
			}
			//		adminEmployeeManagementPage.clickRemoveQualificationDetailsButton();
			adminEmployeeManagementPage.clickNextButtonInQualificationDetailsPage();
			if(!isFresher.toLowerCase().equals("yes")) {
				adminEmployeeManagementPage.changeIsFresherToggle();
				adminEmployeeManagementPage.enterPreviousCompanyName(previousCompanyName);
				adminEmployeeManagementPage.enterPreviousDesignation(previousDesignation);
				adminEmployeeManagementPage.enterPreviousEmploymentFromDate(previousEmploymentStartDate);
				adminEmployeeManagementPage.enterPreviousEmploymentDurationEndDate(previousEmploymentEndDate);
				adminEmployeeManagementPage.enterPreviousCompanyAddress(previousEmploymentCompanyAddress);
			}
			adminEmployeeManagementPage.clickSaveButtonInPreviousEmploymentPage();
			Assert.assertEquals(adminEmployeeManagementPage.getSuccessMessageAfterEmployeeCreated(), "Employee Created Successfully..");
			adminEmployeeManagementPage.clickOkButtonAfterEmployeeCreatedOrUpdatedSuccessfully();
		}
		catch (JavascriptException e) {
			adminEmployeePage=adminHomePage.clickOnEmployeeTab();
			adminEmployeeManagementPage=adminEmployeePage.clickOnEmployeeManagementTab();
			System.out.println("JavaScriptException occurred: " + e.getMessage());
			throw new AssertionError("Test failed due to JavaScriptException: " + e.getMessage());
		}
		catch (NoSuchElementException e) {
			adminEmployeePage=adminHomePage.clickOnEmployeeTab();
			adminEmployeeManagementPage=adminEmployeePage.clickOnEmployeeManagementTab();
			System.out.println("NoSuchElementException occurred: " + e.getMessage());
			throw new AssertionError("Test failed due to NoSuchElementException: " + e.getMessage());
		}
		catch (org.openqa.selenium.TimeoutException e) {
			adminEmployeePage=adminHomePage.clickOnEmployeeTab();
			adminEmployeeManagementPage=adminEmployeePage.clickOnEmployeeManagementTab();
			System.out.println("TimeoutException occurred: " + e.getMessage());
			throw new AssertionError("Test failed due to TimeoutException: " + e.getMessage());
		}
	}
}


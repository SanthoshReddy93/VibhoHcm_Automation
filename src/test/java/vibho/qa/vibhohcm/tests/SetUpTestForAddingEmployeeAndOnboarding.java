package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class SetUpTestForAddingEmployeeAndOnboarding extends BaseTest {
	String designationName="Automation "+testUtil.generateRandomText(5)+" Designation";
	String roleName="Automation "+testUtil.generateRandomText(5)+" role";
	String randomCompanyEmail=testUtil.getRandomEmail();
	String randomPersonalEmail=testUtil.getRandomEmail();
	String employeeCode;
	@Test
	public void setUpBeforeAddingEmployeeTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminConfigurationMenuPage= adminHomePage.clickOnConfigurationMenuTab();
		adminDesignationsPage=adminConfigurationMenuPage.clickOnDesignationsTab();
		adminDesignationsPage.clickAddDesignationButton();
		adminDesignationsPage.enterDesignationName(designationName);
		adminDesignationsPage.clickSaveButton();
		Assert.assertEquals(adminDesignationsPage.getSuccessMessageAfterSaving(), "Designation saved successfully...");
		adminDesignationsPage.clickOkButton();
		adminRoleManagementPage= adminHomePage.clickOnRoleManagementTab();
		adminRoleManagementPage.clickAddRoleButton();
		adminRoleManagementPage.enterRoleName(roleName);
		adminRoleManagementPage.clickSaveButton();
		Assert.assertEquals(adminRoleManagementPage.getSuccessMessageAfterSaving(), "Role saved successfully...");
		adminRoleManagementPage.clickOkButton();
		adminEmployeePage=adminHomePage.clickOnEmployeeTab();
		adminEmployeeManagementPage=adminEmployeePage.clickOnEmployeeManagementTab();
		adminEmployeeManagementPage.clickAddEmployeeButton();
		adminEmployeeManagementPage.enterEmployeeFirstName("Automation first name");
		adminEmployeeManagementPage.enterEmployeeLastName("Automantion last name");
		adminEmployeeManagementPage.selectEmployeeGender("male");
		randomCompanyEmail=testUtil.getRandomEmail();
		adminEmployeeManagementPage.enterEmployeeCompanyEmailId(randomCompanyEmail);
		randomPersonalEmail=testUtil.getRandomEmail();
		adminEmployeeManagementPage.enterEmployeePersonalEmailId(randomPersonalEmail);
		adminEmployeeManagementPage.selectingEmployeePhoneNumberCountryCode("+91");
		adminEmployeeManagementPage.enterEmployeePhoneNumber(testUtil.getRandomPhoneNumber());
		adminEmployeeManagementPage.selectingDateOfBirthOfEmployee("25-Feb-2020");
		adminEmployeeManagementPage.choosingSignatureFileOfEmployee("hemanth sign.png");
		adminEmployeeManagementPage.enterEmployeePermanentAddress("Automation permanent Address");
		adminEmployeeManagementPage.enterEmployeePresentAddress("Automation present Address");
		adminEmployeeManagementPage.enterLocalContactName("Automation local Contact Name");
		adminEmployeeManagementPage.enterLocalContactRelationship("Automation local contact relationship");
		adminEmployeeManagementPage.selectingLocalContactPhoneNumberCountryCode("+27");
		adminEmployeeManagementPage.enterLocalContactPhoneNumber(testUtil.getRandomPhoneNumber());
		adminEmployeeManagementPage.enterOverseasContactName("Automation overseas Contact Name");
		adminEmployeeManagementPage.enterOverseasContactRelationship("Automation overseas contact relationship");
		adminEmployeeManagementPage.selectingOverseasContactPhoneNumberCountryCode("+27");
		adminEmployeeManagementPage.enterOverseasPhoneNumber(testUtil.getRandomPhoneNumber());
		adminEmployeeManagementPage.clickNextButtonInPersonalDetailsPage();
		employeeCode= adminEmployeeManagementPage.getEmployeeCode();
		adminEmployeeManagementPage.selectEmployeeDesignation(designationName);
		adminEmployeeManagementPage.selectEmploymentType("Fixed term Employee");
		adminEmployeeManagementPage.selectEmployeeDateOfJoining("11-May-2024");
		adminEmployeeManagementPage.selectCandidateRole(roleName);
		adminEmployeeManagementPage.selectLeavesIncludedInContractOrNot("no");
		adminEmployeeManagementPage.selectShiftTimings(" General - (11:00:am To 08:00:pm) ");
		
	}


}

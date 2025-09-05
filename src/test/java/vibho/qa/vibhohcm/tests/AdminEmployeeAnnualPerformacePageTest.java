package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminEmployeeAnnualPerformacePageTest extends BaseTest {
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminEmployeePage= adminHomePage.clickOnEmployeeTab();
		adminEmployeeAnnualPerformancePage= adminEmployeePage.clickOnEmployeeAnnualPerformanceTab();	
	}
	String employee;
	String appraisalDate;
	String existingSalaryString;
	String newSalary;
	@Test(priority=1)
	public void addEmployeeAnnualPerformanceTest() {
		adminEmployeeAnnualPerformancePage.clickAddEmployeeAnnualPerformanceButton();
		employee=adminEmployeeAnnualPerformancePage.selectEmployeeRandomlyByIndexAndGetText();
		appraisalDate=testUtil.generateRandomNextCalendarDate();
		adminEmployeeAnnualPerformancePage.selectEmployeeAppraisalDate(appraisalDate);
		adminEmployeeAnnualPerformancePage.enterEmployeeAppraisalRating(testUtil.generateRandomNumberTill(5));
		Assert.assertTrue(adminEmployeeAnnualPerformancePage.isEmployeeCurrentDesignationDispalyed()); 
		String newDesignation=adminEmployeeAnnualPerformancePage.selectEmployeeNewDesignationRandomlyByIndexAndGetText();
		
		Assert.assertTrue(adminEmployeeAnnualPerformancePage.isEmployeeExistingSalaryDispalyed());
		double existingSalary= Double.parseDouble(adminEmployeeAnnualPerformancePage.getEmployeeExistingSalary());
		int existingSalaryInteger=(int)existingSalary;
		existingSalaryString=Integer.toString(existingSalaryInteger);
		newSalary=Integer.toString((int)existingSalary+10000);
		adminEmployeeAnnualPerformancePage.enterEmployeeNewSalary(newSalary);
		Assert.assertTrue(adminEmployeeAnnualPerformancePage.isEmployeeHikePercentageDispalyed());
		adminEmployeeAnnualPerformancePage.enterHRFeedback("hr feedback");
		adminEmployeeAnnualPerformancePage.enterEmployeeFeedback("employee feedback");
		adminEmployeeAnnualPerformancePage.enterRelationshipManagerFeedback("relationship manager feedback");
		adminEmployeeAnnualPerformancePage.clickSaveButton();
		if(adminEmployeeAnnualPerformancePage.isSuccessMessageDisplayed()) {
			adminEmployeeAnnualPerformancePage.clickOkButton();
		}
	}
	
	@Test(priority=2, dependsOnMethods="addEmployeeAnnualPerformanceTest")
	public void searchEmployeeAfterAddingAnnualPerformanceTest() {
		adminEmployeeAnnualPerformancePage.clickExpandableSearchButton();
		String employeeCode=testUtil.gettingEmployeeCodeFromEmployeeName(employee);
		adminEmployeeAnnualPerformancePage.enterSearchKeyInSearchBar(employeeCode);
		adminEmployeeAnnualPerformancePage.clickDropdownMenuButtonOfSearchedEmployee(employee);
		adminEmployeeAnnualPerformancePage.clickOverviewButton();
		Assert.assertTrue(adminEmployeeAnnualPerformancePage.isAnnualPerformaceAddedToThatEmployee(appraisalDate, existingSalaryString, newSalary));
	}
}

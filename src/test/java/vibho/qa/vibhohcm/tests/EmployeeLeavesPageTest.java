package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class EmployeeLeavesPageTest extends BaseTest {
	LocalDate date = LocalDate.now(); 
	String Date=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	LocalDate date1 = LocalDate.now(); 
	private String ativityDate=date1.format(DateTimeFormatter.ofPattern("d"));
	String randomDate=testUtil.generateRandomNextCalendarDate();
	String randomDate1=testUtil.generateRandomNextCalendarDate();
	String randomDate2=testUtil.generateRandomNextCalendarDate();
	String reason=testUtil.generateRandomText(7);
	private String endDate="31-Dec-2025";
	@Test
	public void employeeApplyLeavePageTest() throws InterruptedException {	
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeeLeavesPage=employeeHomePage.clickOnLeavesTab();

		//Applying Sick leave
		employeeLeavesPage.clickApplyLeavesButton();
		employeeLeavesPage.clickLeaveTypeButton();
		Thread.sleep(2000);
		employeeLeavesPage.clickSickLeave(); 
		Thread.sleep(2000); 
		employeeLeavesPage.selectFromDate(Date);
		employeeLeavesPage.selectEndDate(Date);
		employeeLeavesPage.enterLeavesReason(reason);
		employeeLeavesPage.clickApplyButton();
		Assert.assertTrue(employeeLeavesPage.isSuccessMessageDisplayedAfterApply());
		if(employeeLeavesPage.isSuccessMessageDisplayedAfterApply()) {
			employeeLeavesPage.clickOkButton();    
		}
		 
		//Applying Annual leave	
		employeeLeavesPage.clickApplyLeavesButton();
		employeeLeavesPage.clickLeaveTypeButton();
		Thread.sleep(2000);
		employeeLeavesPage.clickAnnualLeave();
		Thread.sleep(2000); 
		employeeLeavesPage.selectFromDate(randomDate);
		employeeLeavesPage.selectEndDate(randomDate);
		if (employeeLeavesPage.clickOkButton1()) {
		} else {
			driver.navigate().refresh(); // Refresh the page
			employeeLeavesPage.enterLeavesReason(reason);
			employeeLeavesPage.clickApplyButton();
			Assert.assertTrue(employeeLeavesPage.isSuccessMessageDisplayedAfterApply());
			if(employeeLeavesPage.isSuccessMessageDisplayedAfterApply()) {
				employeeLeavesPage.clickOkButton();
			}
		}

		//Applying Casual leave	
		employeeLeavesPage.clickApplyLeavesButton();
		employeeLeavesPage.clickLeaveTypeButton();   
		Thread.sleep(2000);
		employeeLeavesPage.clickCasualLeave();
		Thread.sleep(2000); 
		employeeLeavesPage.selectFromDate(randomDate1);
		employeeLeavesPage.selectEndDate(randomDate1);
		if (employeeLeavesPage.isAlertMessageAfterEnterDates()) {
			employeeLeavesPage.clickOkButton(); // Click OK on the popup
			driver.navigate().refresh(); // Refresh the page
		} else {
			employeeLeavesPage.enterLeavesReason(reason);
			employeeLeavesPage.clickApplyButton();
			Assert.assertTrue(employeeLeavesPage.isSuccessMessageDisplayedAfterApply());
			if(employeeLeavesPage.isSuccessMessageDisplayedAfterApply()) {
				employeeLeavesPage.clickOkButton();
			}
		}
		//Applying LOP leave	
		employeeLeavesPage.clickApplyLeavesButton();
		employeeLeavesPage.clickLeaveTypeButton();
		Thread.sleep(2000);
		employeeLeavesPage.clickLopLeave();
		Thread.sleep(2000); 
		employeeLeavesPage.selectFromDate(randomDate2);
		employeeLeavesPage.selectEndDate(randomDate2);
		if (employeeLeavesPage.isAlertMessageAfterEnterDates()) {
			employeeLeavesPage.clickOkButton(); // Click OK on the popup
			driver.navigate().refresh(); // Refresh the page
		} else {
			employeeLeavesPage.enterLeavesReason(reason);
			employeeLeavesPage.clickApplyButton();
			Assert.assertTrue(employeeLeavesPage.isSuccessMessageDisplayedAfterApply());
			if(employeeLeavesPage.isSuccessMessageDisplayedAfterApply()) {
				employeeLeavesPage.clickOkButton();
			}	
		}
		employeeHomePage.clickLogoutButton();
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminHomePage.clickOnLeavesTab();
	}


	@Test
	public void adminApproveLeavePageTest() throws InterruptedException {					
		adminLeavesPage=adminHomePage.clickOnLeavesTab();
		adminLeavesHistoryPage=adminLeavesPage.clickOnLeavesHistoryButton();
		adminLeavesHistoryPage.clickOnEmployee();
		adminLeavesHistoryPage.searchAndSelectEmployee(prop.getProperty("employeeId").trim()); 
		adminLeavesHistoryPage.selectLeaveStartDate(Date); 
		adminLeavesHistoryPage.selectLeaveEndDate(endDate);
		adminLeavesHistoryPage.clickOnSearch();
		adminLeavesHistoryPage.clickOnActions();
		adminLeavesHistoryPage.clickOnApprove();

	}

}




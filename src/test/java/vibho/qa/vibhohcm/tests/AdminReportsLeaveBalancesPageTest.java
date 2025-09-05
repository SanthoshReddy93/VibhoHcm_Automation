package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsLeaveBalancesPageTest extends BaseTest {
	LocalDate date = LocalDate.now(); 
	private String selectDate=date.format(DateTimeFormatter.ofPattern("d"));
	int rows=0;
	String empName=null;
	String employeeName=null;
	boolean value=true;
	private String column3=null;
	private String column4=null;
	private String column5=null;
	private String column6=null;
	private String column3Leaves=null;
	private String column4Leaves=null;
	private String column5Leaves=null;
	private String column6Leaves=null;
	private String leave3Balance=null;
	private String leave4Balance=null;
	private String leave5Balance=null;
	private String leave6Balance=null;
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsLeaveBalancesPage=adminReportsPage.clickOnLeaveBalancesTab();
	}
	
	@Test
	public void leaveBalancesReportTest() throws InterruptedException {
//		adminReportsLeaveBalancesPage.clickOnEmpCotainer();
		column3=adminReportsLeaveBalancesPage.getColumn3();
		column4=adminReportsLeaveBalancesPage.getColumn4();
		column5=adminReportsLeaveBalancesPage.getColumn5();
		column6=adminReportsLeaveBalancesPage.getColumn6();
		adminReportsLeaveBalancesPage.selectOneEmployeeRandomly();
		adminReportsLeaveBalancesPage.selectStatusAll();
		adminReportsLeaveBalancesPage.clickOnSubmit();
		employeeName=adminReportsLeaveBalancesPage.getEmployeeNameInTable();
		column3Leaves=adminReportsLeaveBalancesPage.getColumn3Leaves();
		column4Leaves=adminReportsLeaveBalancesPage.getColumn4Leaves();
		column5Leaves=adminReportsLeaveBalancesPage.getColumn5Leaves();
		column6Leaves=adminReportsLeaveBalancesPage.getColumn6Leaves();
		adminLeavesPage=adminHomePage.clickOnLeavesTab();
		adminLeavesPage.clickExpandableSearchButton();
		adminLeavesPage.enterSearchKeyInSearchBar(employeeName);
		leave4Balance=adminLeavesPage.getBalanceLeaves(column4, employeeName);
		System.out.println("Total "+column4+"="+leave4Balance);
		leave3Balance=adminLeavesPage.getBalanceLeaves(column3, employeeName);
		System.out.println("Total "+column3+"="+leave3Balance);
		leave5Balance=adminLeavesPage.getBalanceLeaves(column5, employeeName);
		System.out.println("Total "+column5+"="+leave5Balance);
		leave6Balance=adminLeavesPage.getBalanceLeaves(column6, employeeName);
		System.out.println("Total "+column6+"="+leave6Balance);
		if(leave4Balance.equalsIgnoreCase(column4Leaves)&
				leave3Balance.equalsIgnoreCase(column3Leaves)&
				leave5Balance.equalsIgnoreCase(column5Leaves)&
				leave6Balance.equalsIgnoreCase(column6Leaves)) {
			value=true;
		}else {
			value=false;
		}
	}

}

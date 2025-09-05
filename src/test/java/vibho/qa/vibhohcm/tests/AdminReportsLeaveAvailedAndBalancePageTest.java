package vibho.qa.vibhohcm.tests;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsLeaveAvailedAndBalancePageTest extends BaseTest {
	LocalDate date = LocalDate.now(); 
	private String selectDate=date.format(DateTimeFormatter.ofPattern("d"));
	int rows=0;
	String empName=null;
	String empFullName=null;
	String employeeName=null;
	String fromDate=null;
	String toDate=null;
	String days=null;
	//String leaveClosingBalanceDays=null;
	boolean value=true;
	String col3=null;
	String col4=null;
	String col5=null;
	String col6=null;
	String col7=null;
	String tableTotalLeaves=null;
	String tableUtalizedLeaves=null;
	String tableAvailableLeves=null;
	List<String> listCol=null;
	int size=0;

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsLeaveAvailedAndBalancePage=adminReportsPage.clickOnLeaveAvailedAndBalanceTab();
	}
	
	@Test
	public void leaveAvailedAndBalanceReport() throws InterruptedException, ParseException {
		col3=adminReportsLeaveAvailedAndBalancePage.getColumn3();
		col4=adminReportsLeaveAvailedAndBalancePage.getColumn4();
		col5=adminReportsLeaveAvailedAndBalancePage.getColumn5();
		col6=adminReportsLeaveAvailedAndBalancePage.getColumn6();
		col7=adminReportsLeaveAvailedAndBalancePage.getColumn7();
		listCol=Arrays.asList(col3,col4,col5,col5,col6,col7);
		adminReportsLeaveAvailedAndBalancePage.clickOnEmpCotainer();
		adminReportsLeaveAvailedAndBalancePage.selectOneEmployeeRandomly();
		

		for(String col:listCol) {
			adminReportsLeaveAvailedAndBalancePage.clickOnLeaveTypeContainer();
			adminReportsLeaveAvailedAndBalancePage.selectLeaveTypeByVisibleText(col);
			adminReportsLeaveAvailedAndBalancePage.selectStartDate(selectDate);
			adminReportsLeaveAvailedAndBalancePage.selectEndDate(selectDate);
			adminReportsLeaveAvailedAndBalancePage.clickOnSubmit();
			size=adminReportsLeaveAvailedAndBalancePage.getTableSize();
			System.out.println("table size="+size);
			if(size>1) {
				empName=adminReportsLeaveAvailedAndBalancePage.getEmployeeName();
				//empFullName=adminReportsLeaveAvailedAndBalancePage.getEmployeeFullName();
				tableTotalLeaves=adminReportsLeaveAvailedAndBalancePage.getTotalLeaves();
				tableUtalizedLeaves=adminReportsLeaveAvailedAndBalancePage.getUtalizedLeaves();
				tableAvailableLeves=adminReportsLeaveAvailedAndBalancePage.getAvailableLeaves();
				System.out.println("col = "+col);
				System.out.println("tableTotalLeaves"+tableTotalLeaves);
				System.out.println("tableUtalizedLeaves"+tableUtalizedLeaves);
				System.out.println("tableAvailableLeves"+tableAvailableLeves);
				adminLeavesPage=adminHomePage.clickOnLeavesTab();
				adminLeavesPage.clickExpandableSearchButton();
				adminLeavesPage.enterSearchKeyInSearchBar(empName);
				value=adminLeavesPage.getLeavetypeBalance(empName,col, tableTotalLeaves, tableUtalizedLeaves, tableAvailableLeves);
				System.out.println("value in side loop = "+value);
				if(value) {
				adminReportsPage = adminHomePage.clickOnReports();
				adminReportsLeaveAvailedAndBalancePage=adminReportsPage.clickOnLeaveAvailedAndBalanceTab();
				adminReportsLeaveAvailedAndBalancePage.clickOnEmpCotainer();
				adminReportsLeaveAvailedAndBalancePage.searchEmpName(empName);
				adminReportsLeaveAvailedAndBalancePage.clickOnSearchResult();
				//String empOP=empFullName.replace(" ", "");
				//adminReportsLeaveAvailedAndBalancePage.selectLeaveTypeByVisibleText(empFullName);
				}else break;
				//adminLeavesPage.clickOnBackButton();
			}
			
		}
		System.out.println("value out side loop = "+value);
		Assert.assertTrue(value);

	}

}

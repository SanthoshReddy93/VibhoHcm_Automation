package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsEPFSummaryPageTest  extends BaseTest {

	private String employeeName=null;
	private String PFInTable=null;
	private String PFAmouont=null;
	private String date="Aug-2024";
	private boolean value=true;

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsEPFSummaryPage=adminReportsPage.clickOnEPFSummaryTab();
	}

	@Test
	public void employeEPFSummaryTest() throws InterruptedException {
		adminReportsEPFSummaryPage.selectEmployee();
		adminReportsEPFSummaryPage.selectStatusAll();
		adminReportsEPFSummaryPage.selectDate(date);
		adminReportsEPFSummaryPage.clickOnSubmit();
		employeeName=adminReportsEPFSummaryPage.getEmployeeNameInTable();
		PFInTable=adminReportsEPFSummaryPage.getEmployeeBasic();
		if(!(PFInTable.equals("0"))) {
			adminPayrollPage=adminHomePage.clickOnPayrollTab();
			adminEmployeePayrollDetailsPage=adminPayrollPage.clickEmployeePayrollDetailsTab();
			adminEmployeePayrollDetailsPage.clickOnSearch();
			adminEmployeePayrollDetailsPage.sendEmployeeNameToSearch(employeeName);
			adminEmployeePayrollDetailsPage.clickOnView();
			PFAmouont=adminEmployeePayrollDetailsPage.getPFAmount();
			System.out.println("PFAmouont="+PFAmouont);
			if(PFInTable.equalsIgnoreCase(PFAmouont)) value=true;
			else value=false;
		}
		Assert.assertTrue(value);
	}
}
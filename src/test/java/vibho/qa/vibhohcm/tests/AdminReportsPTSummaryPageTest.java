package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsPTSummaryPageTest extends BaseTest {

	private String employeeName=null;
	private String taxAmountInTable=null;
	private String taxAmouont=null;
	private boolean value=true;
	private String column3=null;

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsPTSummaryPage=adminReportsPage.clickOnPTSummaryTab();
	}

	@Test
	public void employeeCTCDetailsTest() throws InterruptedException {
		column3=adminReportsPTSummaryPage.getColumn3();
		adminReportsPTSummaryPage.selectEmployee();
		adminReportsPTSummaryPage.selectStatusAll();
		adminReportsPTSummaryPage.clickOnSubmit();
		employeeName=adminReportsPTSummaryPage.getEmployeeNameInTable();
		taxAmountInTable=adminReportsPTSummaryPage.getEmployeeTaxAmount();
		if(!(taxAmountInTable.equals("0"))) {
			adminPayrollPage=adminHomePage.clickOnPayrollTab();
			adminEmployeePayrollDetailsPage=adminPayrollPage.clickEmployeePayrollDetailsTab();
			adminEmployeePayrollDetailsPage.clickOnSearch();
			adminEmployeePayrollDetailsPage.sendEmployeeNameToSearch(employeeName);
			adminEmployeePayrollDetailsPage.clickOnView();
			taxAmouont=adminEmployeePayrollDetailsPage.getTaxAmount();
			System.out.println("taxAmount"+column3+"="+taxAmouont);
			System.out.println("taxAmouont="+taxAmouont);
			if(taxAmountInTable.equalsIgnoreCase(taxAmouont)) value=true;
			else value=false;
		}
		Assert.assertTrue(value);
	}

}

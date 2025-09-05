package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsPTMonthlyStatementPageTest extends BaseTest {

	private String employeeName=null;
	private String month="Aug-2024";
	private String taxAmountInTable=null;
	private String taxAmouont=null;
	private boolean value=true;

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsPTMonthlyStatementPage=adminReportsPage.clickOnPTMonthlyStatementTab();
	}

	@Test
	public void employePTMonthlyStatementTest() throws InterruptedException {
		adminReportsPTMonthlyStatementPage.selectEmployee();
		adminReportsPTMonthlyStatementPage.selectDate(month);
		adminReportsPTMonthlyStatementPage.selectStatusAll();
		adminReportsPTMonthlyStatementPage.clickOnSubmit();
		employeeName=adminReportsPTMonthlyStatementPage.getEmployeeNameInTable();
		taxAmountInTable=adminReportsPTMonthlyStatementPage.getColumn3Amount();
		if(!(taxAmountInTable.equals("0"))) {
			adminPayrollPage=adminHomePage.clickOnPayrollTab();
			adminPayRunsPage=adminPayrollPage.clickPayRunsTab();
			adminPayRunsPage.clickOnPaymentStatusContainer();
			adminPayRunsPage.clickOnProcessed();
			taxAmouont=adminPayRunsPage.getPeriodDateTaxAmount(month, employeeName);
			
			System.out.println("taxAmouont="+taxAmouont);
			
			if(taxAmountInTable.equalsIgnoreCase(taxAmouont)) value=true;
			else value=false;
		}
		Assert.assertTrue(value);
	}

}


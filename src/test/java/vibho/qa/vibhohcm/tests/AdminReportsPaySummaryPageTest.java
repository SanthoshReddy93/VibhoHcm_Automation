package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsPaySummaryPageTest  extends BaseTest {

	private String employeeName=null;
	private String grossPayInTable=null;
	private String deductionAmountInTable=null;
	private String netPayInTable=null;
	private String grossPay=null;
	private String deductions=null;
	private String netPay=null;		
	private boolean value=true;

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsPaySummaryPage=adminReportsPage.clickOnPaySummaryTab();
	}

	@Test
	public void employeeCTCDetailsTest() throws InterruptedException {
		adminReportsPaySummaryPage.selectEmployee();
		adminReportsPaySummaryPage.selectStatusAll();
		adminReportsPaySummaryPage.clickOnSubmit();
		employeeName=adminReportsPaySummaryPage.getEmployeeNameInTable();
		grossPayInTable=adminReportsPaySummaryPage.getEmployeeGrossPay();
		deductionAmountInTable=adminReportsPaySummaryPage.getEmployeeDeductionAmount();
		netPayInTable=adminReportsPaySummaryPage.getEmployeeNetPay();
		if(!(grossPayInTable.equals("0"))) {
			adminPayrollPage=adminHomePage.clickOnPayrollTab();
			adminEmployeePayrollDetailsPage=adminPayrollPage.clickEmployeePayrollDetailsTab();
			adminEmployeePayrollDetailsPage.clickOnSearch();
			adminEmployeePayrollDetailsPage.sendEmployeeNameToSearch(employeeName);
			adminEmployeePayrollDetailsPage.clickOnView();
			deductions=adminEmployeePayrollDetailsPage.getDecuctionAmount();
			netPay=adminEmployeePayrollDetailsPage.getNetPay();
			grossPay=adminEmployeePayrollDetailsPage.getGrossTotal();
			System.out.println("deductionAmount="+deductions);
			System.out.println("netPay="+netPay);
			System.out.println("grossPay="+grossPay);
			if((grossPayInTable.equalsIgnoreCase(grossPay)) & (deductionAmountInTable.equalsIgnoreCase(deductions)) & (netPayInTable.equalsIgnoreCase(netPay))) value=true;
			else value=false;
		}
		Assert.assertTrue(value);
	}
}

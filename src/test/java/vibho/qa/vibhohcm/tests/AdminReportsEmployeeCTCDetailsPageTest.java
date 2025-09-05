package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsEmployeeCTCDetailsPageTest extends BaseTest {

	private String employeeName=null;
	private String basicInTable=null;
	private String basicAmouont=null;
	private boolean value=true;

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsEmployeeCTCDetailsPage=adminReportsPage.clickOnEmployeeCTCDatailsTab();
	}

	@Test
	public void employeeCTCDetailsTest() throws InterruptedException {
		adminReportsEmployeeCTCDetailsPage.selectEmployee();
		adminReportsEmployeeCTCDetailsPage.selectStatusAll();
		adminReportsEmployeeCTCDetailsPage.clickOnSubmit();
		employeeName=adminReportsEmployeeCTCDetailsPage.getEmployeeNameInTable();
		basicInTable=adminReportsEmployeeCTCDetailsPage.getEmployeeBasic();
		if(!(basicInTable.equals("0"))) {
			adminPayrollPage=adminHomePage.clickOnPayrollTab();
			adminEmployeePayrollDetailsPage=adminPayrollPage.clickEmployeePayrollDetailsTab();
			adminEmployeePayrollDetailsPage.clickOnSearch();
			adminEmployeePayrollDetailsPage.sendEmployeeNameToSearch(employeeName);
			adminEmployeePayrollDetailsPage.clickOnView();
			basicAmouont=adminEmployeePayrollDetailsPage.getBasicAmount();
			System.out.println("basicAmouont="+basicAmouont);
			if(basicInTable.equalsIgnoreCase(basicAmouont)) value=true;
			else value=false;
		}
		Assert.assertTrue(value);
	}

}

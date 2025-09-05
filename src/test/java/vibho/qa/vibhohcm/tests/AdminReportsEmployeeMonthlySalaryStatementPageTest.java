package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsEmployeeMonthlySalaryStatementPageTest extends BaseTest {

	private String employeeName=null;
	private boolean value=true;
	private String column3=null;
	private String column4=null;
	private String column5=null;
	private String column6=null;
	private String column3Amount=null;
	private String column4Amount=null;
	private String column5Amount=null;
	private String column6Amount=null;
	private String amount=null;
	private String date="Aug-2024";

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsEmployeeMonthlySalaryStatementPage=adminReportsPage.clickOnEmployeeMonthlySalaryStatementTab();
	}

	@Test
	public void EmployeeMonthlySalaryStatementTest() throws InterruptedException {
		column3=adminReportsEmployeeMonthlySalaryStatementPage.getColumn3();
		column4=adminReportsEmployeeMonthlySalaryStatementPage.getColumn4();
		column5=adminReportsEmployeeMonthlySalaryStatementPage.getColumn5();
		column6=adminReportsEmployeeMonthlySalaryStatementPage.getColumn6();
		adminReportsEmployeeMonthlySalaryStatementPage.selectEmployee();
		adminReportsEmployeeMonthlySalaryStatementPage.selectStatusAll();
		adminReportsEmployeeMonthlySalaryStatementPage.selectDate(date);
		adminReportsEmployeeMonthlySalaryStatementPage.clickOnSubmit();
		employeeName=adminReportsEmployeeMonthlySalaryStatementPage.getEmployeeNameInTable();
		column3Amount=adminReportsEmployeeMonthlySalaryStatementPage.getColumn3Amount();
		column4Amount=adminReportsEmployeeMonthlySalaryStatementPage.getColumn4Amount();
		column5Amount=adminReportsEmployeeMonthlySalaryStatementPage.getColumn5Amount();
		column6Amount=adminReportsEmployeeMonthlySalaryStatementPage.getColumn6Amount();
		adminPayrollPage=adminHomePage.clickOnPayrollTab();
		adminEmployeePayrollDetailsPage=adminPayrollPage.clickEmployeePayrollDetailsTab();
		adminEmployeePayrollDetailsPage.clickOnSearch();
		adminEmployeePayrollDetailsPage.sendEmployeeNameToSearch(employeeName);
		adminEmployeePayrollDetailsPage.clickOnView();
		amount=adminEmployeePayrollDetailsPage.getColumnText(column3);
		System.out.println("amount of "+column3+"="+amount);
		if(amount.equalsIgnoreCase(column3Amount)) {
			amount=adminEmployeePayrollDetailsPage.getColumnText(column4);
			System.out.println("amount of "+column4+"="+amount);
			if(amount.equalsIgnoreCase(column4Amount)) {
				amount=adminEmployeePayrollDetailsPage.getColumnText(column5);
				System.out.println("amount of "+column5+"="+amount);
				if(amount.equalsIgnoreCase(column5Amount)) {
					amount=adminEmployeePayrollDetailsPage.getColumnText(column6);
					System.out.println("amount of "+column6+"="+amount);
					if(amount.equalsIgnoreCase(column6Amount)) {
						value=true;
					}else value=false;
				}else value=false;
			}else value=false;
		}else value=false;
		Assert.assertTrue(value);
	}
}
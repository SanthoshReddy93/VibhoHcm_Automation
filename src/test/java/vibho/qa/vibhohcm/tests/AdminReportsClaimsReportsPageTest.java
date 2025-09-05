package vibho.qa.vibhohcm.tests;

import java.text.ParseException;
import java.util.Date;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.fasterxml.jackson.annotation.JacksonInject.Value;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsClaimsReportsPageTest extends BaseTest {
	
	String startDate="1-Jan-2024";
	String endDate="31-Dec-2024";
	String tableDate=null;
	String tableEmpName=null;
	String tableStatus=null;
	String claimsEmpName=null;
	boolean value=true;
	
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsClaimsReportsPage=adminReportsPage.clickOnClaimsReportsTab();
	}
	
	
	@Test
	public void claimsReportsTest() throws InterruptedException, ParseException {
		adminReportsClaimsReportsPage.clickOnSelectEmployee();
		adminReportsClaimsReportsPage.clickOnSelectStatus();
		adminReportsClaimsReportsPage.clickOnStartDate(startDate);
		adminReportsClaimsReportsPage.clickOnEndDate(endDate);
		adminReportsClaimsReportsPage.clickOnSubmit();
		adminReportsClaimsReportsPage.getRandomNum();
		tableEmpName=adminReportsClaimsReportsPage.getNameInTable();
		System.out.println("table_name= "+tableEmpName);
		tableStatus=adminReportsClaimsReportsPage.getStatusInTable();
		if(tableStatus.equals(null) | tableStatus.equals("")) {
			tableStatus="Paid";
		}
		System.out.println("table_Status= "+tableStatus);
		tableDate=adminReportsClaimsReportsPage.getDateInTable();
		System.out.println("table_Date= "+tableDate);
		adminClaimsPage = adminHomePage.clickOnClaimsTab();
		adminClaimsPage.selectDate(tableDate);
		adminClaimsPage.selectEmployeeVisible(tableEmpName);
		adminClaimsPage.clickOnSubmitButton();
		adminClaimsPage.clickOnStatusBasedOnStatus(tableStatus);
		claimsEmpName=adminClaimsPage.getemployeeName(tableStatus.toLowerCase(),tableEmpName);
		System.out.println("claimsEmpName="+claimsEmpName);
		if(claimsEmpName.equalsIgnoreCase(tableEmpName)) value=true;
		else value=false;
		Assert.assertTrue(value);
	}

}

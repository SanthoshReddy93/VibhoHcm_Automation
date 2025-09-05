package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.utils.ExcelUtil;

public class AdminEmployeePayrollDetailsPageTest extends BaseTest {
	String random=testUtil.generateRandomText(4);
	String randomno=testUtil.generateRandomNumberAsString(12);
	String basicVal=null;
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminPayrollPage=adminHomePage.clickOnPayrollTab();
		adminEmployeePayrollDetailsPage=adminPayrollPage.clickEmployeePayrollDetailsTab();
	}
	
	@DataProvider
	public Object[][] getLeavesTestData(){
		Object employeeData[][]=ExcelUtil.getTestData("leaves");
		return employeeData;
	}
//	@Test(priority=1)
//	public void addingPayrollDetailsFromExcelTest() throws NumberFormatException, InterruptedException {
//		adminEmployeePayrollDetailsPage.clickAddEmployeePayrollDetailsButton();
//		adminEmployeePayrollDetailsPage.selectEmployeeNameAndCodeByIndex(1);
//		adminEmployeePayrollDetailsPage.enterPANNumber("AutomationPAN");
//		adminEmployeePayrollDetailsPage.enterUANNumber("12122112");
//		adminEmployeePayrollDetailsPage.enterPFAccountNumber("UA212121");
//		adminEmployeePayrollDetailsPage.enterCTC("600000");
//		adminEmployeePayrollDetailsPage.enterOtherAllowances("1");
//		adminEmployeePayrollDetailsPage.enterCredits("1");
//		adminEmployeePayrollDetailsPage.enterBasic("1");
//		adminEmployeePayrollDetailsPage.enterHRA("1");
//		adminEmployeePayrollDetailsPage.enterMedicalAllowances("1");
//		adminEmployeePayrollDetailsPage.enterConveyance("1");
//		adminEmployeePayrollDetailsPage.enterOtherBenefits("1");
//		
//		adminEmployeePayrollDetailsPage.enterTDSS("1");
//		adminEmployeePayrollDetailsPage.enterPF("1");
//		adminEmployeePayrollDetailsPage.enterTDS("1");
//		adminEmployeePayrollDetailsPage.enterPT("1");
//		adminEmployeePayrollDetailsPage.enterEsi("1");
//		
//		int grossTotal=Integer.parseInt(adminEmployeePayrollDetailsPage.gettingGrossTotal());
//		int deductions=Integer.parseInt(adminEmployeePayrollDetailsPage.gettingDeductions());
//		int netPay=Integer.parseInt(adminEmployeePayrollDetailsPage.gettingNetPay());
//		Assert.assertEquals(grossTotal-deductions, netPay);
//		
//		adminEmployeePayrollDetailsPage.enterHourlyRate("100");
//		adminEmployeePayrollDetailsPage.clickSaveButtonInAddEmployeePayrollDetails();
//
//	}
	@Test
	public void payRunMethodsTest() throws InterruptedException {
		adminEmployeePayrollDetailsPage.clickAddEmployeePayrollDetailsButton();
		adminEmployeePayrollDetailsPage.selectEmployeeNameAndCodeByIndex(1);
		adminEmployeePayrollDetailsPage.enterPANNumber("pan123"+random);
		adminEmployeePayrollDetailsPage.enterUANNumber(randomno);
		adminEmployeePayrollDetailsPage.enterPFAccountNumber("pfNo123"+random);
		adminEmployeePayrollDetailsPage.enterCTC("600000");
		//adminEmployeePayrollDetailsPage.enterOtherAllowances("1");
		//adminEmployeePayrollDetailsPage.enterCredits("1");
		//adminEmployeePayrollDetailsPage.enterBasic("1");
		//adminEmployeePayrollDetailsPage.enterHRA("1");
		adminEmployeePayrollDetailsPage.enterMedicalAllowances("1");
		//adminEmployeePayrollDetailsPage.enterConveyance("1");
		//adminEmployeePayrollDetailsPage.enterOtherBenefits("1");
		
		//adminEmployeePayrollDetailsPage.enterTDSS("1");
		adminEmployeePayrollDetailsPage.enterPF("1");
		//adminEmployeePayrollDetailsPage.enterTDS("1");
		adminEmployeePayrollDetailsPage.enterPT("1");
		//adminEmployeePayrollDetailsPage.enterEsi("1");
		adminEmployeePayrollDetailsPage.gettingGrossTotal();
		basicVal=adminEmployeePayrollDetailsPage.getBasicVlue();
		System.out.println("basicVal = "+basicVal);
		adminEmployeePayrollDetailsPage.enterBasic(basicVal);
		adminEmployeePayrollDetailsPage.enterHourlyRate("200");
		adminEmployeePayrollDetailsPage.clickonSave();
		Assert.assertTrue(adminEmployeePayrollDetailsPage.isMessageDisplayedAfterPyRoll());
		adminEmployeePayrollDetailsPage.clickonOk();
	}
	

}

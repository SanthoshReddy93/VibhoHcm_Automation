package vibho.qa.vibhohcm.tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminPaySlipPageTest extends BaseTest {
	String name=testUtil.generateRandomText(5);
	private String payDate="28-Mar-2024";
	
	
	@BeforeClass
	public void runThisTest() throws InterruptedException {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminPayrollPage= adminHomePage.clickOnPayRoll();
		adminPaySlipPage=adminPayrollPage.clickPayslipTab();
		
	}
	
	@Test
	public void paySlipListTest() {
		adminPaySlipPage.selectMonth("Mar-2024");
		adminPaySlipPage.clickOnSubmit();
		
	}

}

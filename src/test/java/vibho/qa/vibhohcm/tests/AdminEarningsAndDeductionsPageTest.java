package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminEarningsAndDeductionsPageTest extends BaseTest {
	String name=testUtil.generateRandomText(5);
	private String padyDate="31-Jan-2024";
	
	
	@BeforeClass
	public void runThisTest() throws InterruptedException {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminPayrollPage= adminHomePage.clickOnPayRoll();
		adminEarningsAndDeductionsPage=adminPayrollPage.clickEarningsAndDeductionsTab();
		
	}
	
	@Test
	public void addEarningsAndDeductionsTest() throws InterruptedException {
		adminEarningsAndDeductionsPage.clickOnAddEarningsAndDeductions();
		adminEarningsAndDeductionsPage.enterEarningsAndDeductionsName("ED-"+name);
		adminEarningsAndDeductionsPage.enterEarningsAndDeductionsType();
		adminEarningsAndDeductionsPage.enterEarningsAndDeductionsFixedType();
		adminEarningsAndDeductionsPage.selectFixedpecentage();
		adminEarningsAndDeductionsPage.fixedAmount("10");
		adminEarningsAndDeductionsPage.clickOnSaveButton();
		Assert.assertTrue(adminEarningsAndDeductionsPage.sucessDisplayedMessageAfterAddingEarningsAndDeductions());
		adminEarningsAndDeductionsPage.clickOnOkButton();
	}

}

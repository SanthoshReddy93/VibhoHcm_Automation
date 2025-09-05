package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminMaintenancePageTest extends BaseTest {
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminAssetsPage=adminHomePage.clickAssetTab();
		adminMaintenancePage= adminAssetsPage.clickMaintenanceTab();
	}
	@Test(priority=1)
	public void addingMaintenanceTest(){
		adminMaintenancePage.clickAddMaintenanceButton();
		String selectedAssetNameAndId=adminMaintenancePage.selectAssetNameAndIdByRandomIndex();;
		String selectedSupplier=adminMaintenancePage.selectSupplierRandomlyByIndex();
		if(selectedSupplier.equals("Others")) {
			String newSupplier="Auto "+testUtil.generateRandomText(3)+" Supplier";
			adminMaintenancePage.addNewSupplier(newSupplier);
			adminMaintenancePage.selectSupplier(newSupplier);
		}
		System.out.println(selectedSupplier);
		String selectedType=adminMaintenancePage.selectTypeRandomlyByIndex();
		if(selectedType.equals("Others")) {
			String newType="Auto "+testUtil.generateRandomText(3)+" Type";
			adminMaintenancePage.addNewType(newType);
			adminMaintenancePage.selectType(newType);	
		}
		adminMaintenancePage.selectStartDate(testUtil.generateCurrentDate());
		adminMaintenancePage.selectEndDate(testUtil.generateRandomNextCalendarDate());
		adminMaintenancePage.enterComments("automation maintenance comments");
		adminMaintenancePage.clickSaveButton();
		Assert.assertTrue(adminMaintenancePage.isSuccessMessageDisplayedAfterSavingMaintenance());
		if(adminMaintenancePage.isSuccessMessageDisplayedAfterSavingMaintenance()) {
		adminMaintenancePage.clickOkButton();
		}
	}

}

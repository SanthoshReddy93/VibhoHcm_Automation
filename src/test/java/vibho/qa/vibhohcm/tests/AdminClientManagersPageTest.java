package vibho.qa.vibhohcm.tests;

import java.util.Random;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminClientManagersPageTest extends BaseTest {
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminConfigurationMenuPage= adminHomePage.clickOnConfigurationMenuTab();
		adminClientManagersPage= adminConfigurationMenuPage.clickOnClientManagers();
	}

	String clientManagerName="Automation "+testUtil.generateRandomText(10)+" client manager";

	@Test(priority=1)
	public void addClientManagerTest() {
		adminClientManagersPage.clickAddClientManagerButton();
		adminClientManagersPage.selectClientNameByIndex(1);
		adminClientManagersPage.enterClientManagerName(clientManagerName);
		adminClientManagersPage.clickSaveButton();
		Assert.assertTrue(adminClientManagersPage.isSuccessMessageDisplayedAfterSaving());
		if(adminClientManagersPage.isSuccessMessageDisplayedAfterSaving()) {
			adminClientManagersPage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void addingSameClientManagerTest() {
		adminClientManagersPage.clickAddClientManagerButton();
		adminClientManagersPage.selectClientNameByIndex(1);
		adminClientManagersPage.enterClientManagerName(clientManagerName);
		adminClientManagersPage.clickSaveButton();
		Assert.assertTrue(adminClientManagersPage.isErrorMessageAlreadyExistDisplayed());
		if(adminClientManagersPage.isErrorMessageAlreadyExistDisplayed()) {
			adminClientManagersPage.clickOkButton();
		} 
	}
	@Test(priority=3)
	public void searchingAddedClientManagerTest() {
		adminClientManagersPage.clickExpandableSearchButton();
		adminClientManagersPage.enterSearchKeyInSearchBar(clientManagerName);
		Assert.assertEquals(adminClientManagersPage.getTextOfTheSeachedClientManager(clientManagerName), clientManagerName);
	}
	@Test(priority=4)
	public void updatingAddedClientManagerTest() {
		adminClientManagersPage.clickEditButton(clientManagerName);
		adminClientManagersPage.enterClientManagerName("new "+clientManagerName);
		adminClientManagersPage.clickUpdateButton();
		Assert.assertTrue(adminClientManagersPage.isSuccessMessageDisplayedAfterUpdating());
		if(adminClientManagersPage.isSuccessMessageDisplayedAfterUpdating()) {
			adminClientManagersPage.clickOkButton();
		}
	}
	@Test(priority=5)
	public void searchingUpdatedClientManagerTest() {
		adminClientManagersPage.clickExpandableSearchButton();
		adminClientManagersPage.enterSearchKeyInSearchBar(clientManagerName);
		Assert.assertEquals(adminClientManagersPage.getTextOfTheSeachedClientManager("new "+clientManagerName), "new "+clientManagerName);
	}


}


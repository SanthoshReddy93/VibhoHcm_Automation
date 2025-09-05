package vibho.qa.vibhohcm.tests;

import java.util.Random;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminClientManagementPageTest extends BaseTest{
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminConfigurationMenuPage= adminHomePage.clickOnConfigurationMenuTab();
		adminClientManagementPage= adminConfigurationMenuPage.clickOnClientManagementTab();
	}

	String clientName="Automation " +testUtil.generateRandomText(10)+" client";

	@Test(priority=1)
	public void addClientTest() {
		adminClientManagementPage.clickAddClientButton();
		adminClientManagementPage.enterClientName(clientName);
		adminClientManagementPage.clickSaveButton();

		Assert.assertTrue(adminClientManagementPage.isSuccessMessageDisplayedAfterSaving());
		if(adminClientManagementPage.isSuccessMessageDisplayedAfterSaving()) {
			adminClientManagementPage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void addingSameClientTest() {

		adminClientManagementPage.clickAddClientButton();
		adminClientManagementPage.enterClientName(clientName);
		adminClientManagementPage.clickSaveButton();
		Assert.assertTrue(adminClientManagementPage.isErrorMessageAlreadyExistDisplayed());
		if(adminClientManagementPage.isErrorMessageAlreadyExistDisplayed()) {
			adminClientManagementPage.clickOkButton();
		}
	}
	@Test(priority=3)
	public void searchingAddedClientTest() {
		adminClientManagementPage.clickExpandableSearchButton();
		adminClientManagementPage.enterSearchKeyInSearchBar(clientName);
		Assert.assertEquals(adminClientManagementPage.getTextOfTheSeachedClient(clientName), clientName);
	}
	@Test(priority=4)
	public void updatingTheAddedClientTest() {
		adminClientManagementPage.clickEditButton(clientName);
		adminClientManagementPage.enterClientName("new "+clientName);
		adminClientManagementPage.clickUpdateButton();
		Assert.assertTrue(adminClientManagementPage.isSuccessMessageDisplayedAfterUpdating());
		if(adminClientManagementPage.isSuccessMessageDisplayedAfterUpdating()) {
			adminClientManagementPage.clickOkButton();
		}
	}
	@Test(priority=5)
	public void searchingAfterUpdatingClientTest() {
	adminClientManagementPage.clickExpandableSearchButton();
	adminClientManagementPage.enterSearchKeyInSearchBar(clientName);
	Assert.assertEquals(adminClientManagementPage.getTextOfTheSeachedClient("new "+clientName), "new "+clientName);


}


}

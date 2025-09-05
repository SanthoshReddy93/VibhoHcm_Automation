package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminWorkOrdersPageTest extends BaseTest {
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminPurchaseOrdersPage= adminHomePage.clickOnPurchaseOrdersTab();
		adminWorkOrdersPage= adminPurchaseOrdersPage.clickOnWorkOrdersTab();
	}
	String workOrdersPageName="Auto "+testUtil.generateRandomText(6)+" WOP";
	String clientName="Auto "+testUtil.generateRandomText(6)+" CN";
	String projectName="Auto "+testUtil.generateRandomText(6)+" PN";
	String clientDetails="Auto "+testUtil.generateRandomText(6)+" CD";
	String poDealAmount=testUtil.generateRandomNumberAsString(5);
	String po="Auto "+testUtil.generateRandomText(6)+"PO";
	String poHrs=testUtil.generateRandomNumberTill(8);
	String natureOfBusiness;
	String ecoSystemPractice;
	String year=testUtil.generateCurrentYear();
	String recognizedAmt=testUtil.generateRandomNumberAsString(5);
	String backlogAmt=testUtil.generateRandomNumberAsString(5);
	String empContribution=testUtil.generateRandomText(5)+"emp";
	String employeeNameAndId;
	String empPerHr=testUtil.generateRandomNumberTill(300);
	String employeeTitle="Auto "+testUtil.generateRandomText(5)+" ET";
	String kpis="Auto "+testUtil.generateRandomText(5)+" kpi";




	@Test(priority=1)
	public void addWorkOrdersPageTest() { 
		adminWorkOrdersPage.clickAddWorkOrderButton();
		adminWorkOrdersPage.enterClientName(clientName);
		adminWorkOrdersPage.enterProjectName(projectName);
		adminWorkOrdersPage.enterClientDetails(clientName);
		adminWorkOrdersPage.enterPODealAmount(poDealAmount);
		adminWorkOrdersPage.enterPO(po);
		adminWorkOrdersPage.selectWorkOrderStartDate(testUtil.generateRandomPreviousCalendarDate());
		adminWorkOrdersPage.selectWorkOrderEndDate(testUtil.generateRandomNextCalendarDate());
		adminWorkOrdersPage.enterPOHrs(poHrs);
		natureOfBusiness=adminWorkOrdersPage.selectNatureOfBusinessRandomlyByIndexAndGetText();
		ecoSystemPractice=adminWorkOrdersPage.selectEcoSystemPracticeRandomlyByIndexAndGetText();
		adminWorkOrdersPage.selectYear(year);
		adminWorkOrdersPage.enterRecognizedAmt(recognizedAmt);
		adminWorkOrdersPage.enterBacklogAmt(backlogAmt);
		adminWorkOrdersPage.enterEMPContribution(empContribution);
		adminWorkOrdersPage.choosingFile("document1.png");
		employeeNameAndId=adminWorkOrdersPage.selectEmployeeRandomlyByIndexAndGetText();
		adminWorkOrdersPage.enterEmployeePerHr(empPerHr);
		adminWorkOrdersPage.selectEmployeeStartDate(testUtil.generateRandomPreviousCalendarDate());
		adminWorkOrdersPage.selectEmployeeEndDate(testUtil.generateRandomNextCalendarDate());
		adminWorkOrdersPage.enterEmployeeTitle(employeeTitle);
		adminWorkOrdersPage.enterEmployeeKPIs(kpis);
		adminWorkOrdersPage.clickSaveButton();
		Assert.assertTrue(adminWorkOrdersPage.isSuccessMessageDisplayedAfterSaving());
		if(adminWorkOrdersPage.isSuccessMessageDisplayedAfterSaving()) {
			adminWorkOrdersPage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void searchAddedWorkOrdersPageTest() { 
		adminWorkOrdersPage.clickExpandableSearchButton();
		adminWorkOrdersPage.enterSearchKeyInSearchBar(clientName);
		System.out.println(adminWorkOrdersPage.getTextOfTheSeachedWorkOrderCreated(clientName,projectName));
		Assert.assertEquals(adminWorkOrdersPage.getTextOfTheSeachedWorkOrderCreated(clientName,projectName), projectName);
	}
	@Test(priority=3)
	public void updateAddedWorkOrdersPageTest() { 
		adminWorkOrdersPage.clickDropdownMenuAndEditButton(clientName, projectName);
		adminWorkOrdersPage.enterClientName("new "+clientName);
		adminWorkOrdersPage.enterProjectName("new "+projectName);
		adminWorkOrdersPage.clickUpdateButton();
		if(adminWorkOrdersPage.isSuccessMessageDisplayedAfterUpdating()){
			adminWorkOrdersPage.clickOkButton();
		}
	}
	
	@Test(priority=4)
	public void searchAfterUpdatingWorkOrdersPageTest() { 
		adminWorkOrdersPage.clickExpandableSearchButton();
		adminWorkOrdersPage.enterSearchKeyInSearchBar("new "+clientName);
		Assert.assertEquals(adminWorkOrdersPage.getTextOfTheSeachedWorkOrderCreated("new "+clientName,"new "+projectName), "new "+projectName);
	}

}

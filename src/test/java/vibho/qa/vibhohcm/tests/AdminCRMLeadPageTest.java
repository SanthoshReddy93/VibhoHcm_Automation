package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminCRMLeadPageTest extends BaseTest {
	String leadName="lead_"+testUtil.generateRandomText(4);
	String companyName=leadName+"company";
	String leadEmail=leadName+"@gmail.com";
	LocalDate date = LocalDate.now(); 
	private String ativityDate=date.format(DateTimeFormatter.ofPattern("d"));
	//private String endDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminCRMPage = adminHomePage.clickOnCRMTab();
	}
	
	@Test(priority = 1)
	public void createLead() throws InterruptedException {
		adminCRMPage.clickOnCreateNewLead();
		adminCRMPage.enterInputName(leadName);
		adminCRMPage.enterInputEmail(leadEmail);
		adminCRMPage.clickOnCreateLead();
		Assert.assertTrue(adminCRMPage.isSuccessMessageDisplayedAfterCreateLead());
		
	}
	@Test(priority = 2)
	public void updateLead() throws InterruptedException {
		//Thread.sleep(5000);
		//adminCRMPage.clickOnBase();
		adminCRMPage.clickOnSearchButton(leadName);
		adminCRMPage.clickOnBasicButton();
		adminCRMPage.clickOnEditButton();
		adminCRMPage.enterInputCompanyName(companyName);
		adminCRMPage.listOfStages();
		adminCRMPage.clickOnSaveChanges();
		Assert.assertTrue(adminCRMPage.isSuccessMessageDisplayedAfterUpdateLead());
	}
	@Test(priority = 3)
	public void addNote() throws InterruptedException {
		//Thread.sleep(1000);
		adminCRMPage.clickOnSearchButton(leadName);
		adminCRMPage.clickOnClientTitle();//lead_bShH
		adminCRMPage.clickOnAddNote();
		adminCRMPage.clickOnAddNoteText();
		adminCRMPage.clickOnSubmit();
		Assert.assertTrue(adminCRMPage.isSuccessMessageDisplayedAfterAddNote());
	}
	@Test(priority = 4)
	public void addActivity() throws InterruptedException {
		adminCRMPage.clickOnSearchButton("lead_XYOj");
		adminCRMPage.clickOnClientTitle();//lead_bShH
		adminCRMPage.clickOnAddActivity();
		adminCRMPage.clickOnAddActivityTitle();
//		System.out.println("activieydate="+ativityDate);
//		System.out.println("enddate="+endDate);
		adminCRMPage.selectDate(ativityDate);
		adminCRMPage.clickOnAddActivityText();
		adminCRMPage.clickOnSaveChanges();
		Assert.assertTrue(adminCRMPage.isSuccessMessageDisplayedAfterAddActivity());
	}

}

package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminJobsPageTest extends BaseTest {
	String Name=testUtil.generateRandomText(5);
	String PhoneNumber=testUtil.generateRandomNumberAsString(10);
	
	@BeforeClass
	public void runThisTest() throws InterruptedException {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminRecruitmentPage= adminHomePage.clickRecruitmentTab();
		adminJobsPage=adminRecruitmentPage.clickOnJobAplications();
	}
	@Test(priority = 1)
	public void addCandidate() throws InterruptedException {
		adminJobsPage.clickOnAddCandidate();
		adminJobsPage.enterCandidateFirstName("F-"+Name);
		adminJobsPage.enterCandidateLastName("L-"+Name);
		adminJobsPage.enterCandidateEmail(Name+"@gmail.com");
		adminJobsPage.enterCandidatePhoneNumber(PhoneNumber);
		adminJobsPage.selectCandidateMaritalStatus("single");
		adminJobsPage.selectCandidateGender("male");
		adminJobsPage.enterCandidateAddress("ADD-"+Name);
		adminJobsPage.enterCandidatepostCode("1654");
		adminJobsPage.enterCandidateCity("City-"+Name);
		adminJobsPage.enterCandidateState("State-"+Name);
		adminJobsPage.enterCandidateCountry("Country-"+Name);
		adminJobsPage.enterCandidateCurrentCTC("35000");
		adminJobsPage.enterCandidateNoticePeriod("30");
		adminJobsPage.clickOnNextButton();
		
		adminJobsPage.enterCandidateCompanyName("Company-"+Name);
		adminJobsPage.enterCandidateDesignation("designation-"+Name);
		adminJobsPage.clickOnNextButton();
		
		adminJobsPage.selectCandidateType();
		adminJobsPage.selectCandidateCourse();
		adminJobsPage.enterCandidateInsitutionName("Insitute-"+Name);
		adminJobsPage.enterCandidatespecialisation("computers");
		adminJobsPage.clickOnNextButton();
		
		adminJobsPage.enterCandidateSkills("skills-"+Name);
		adminJobsPage.clickOnNextButton();
		
		adminJobsPage.clickOnChooseFile("temdoc1.pdf");
		adminJobsPage.clickOnNextButton();
		adminJobsPage.clickOnSubmit();
		Assert.assertTrue(adminJobsPage.isSuccessMessageDisplayedAfterCreateCandidate());
	}
	
	@Test(priority = 2)
	public void cadidateStatusCahnged() throws InterruptedException {
		adminJobsPage.clickOnBack();
		adminJobsPage.clickOnSearch("F-"+Name);
		adminJobsPage.clickOnSourceAppliedChange();
	}

}

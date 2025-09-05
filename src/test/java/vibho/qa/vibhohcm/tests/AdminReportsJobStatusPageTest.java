package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsJobStatusPageTest extends BaseTest {

	String tableName=null;
	String tableStatus=null;		
	String jobName=null;
	String jobNameHeader=null;
	boolean value=true;
	int size=0;
	String applicationNo=null;
	String noOfRows=null;

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsJobStatusPage=adminReportsPage.clickOnJobStatusTab();
	}
	
	@Test
	public void jobStatusReportsTest() throws InterruptedException {
		adminReportsJobStatusPage.clickOnSelectCompany();
		adminReportsJobStatusPage.getTheListandSelectCompany();
		adminReportsJobStatusPage.clickOnSelectJobStatus();
		adminReportsJobStatusPage.clickOnSelectJobAllStatus();
		jobName=adminReportsJobStatusPage.getJobName();
		System.out.println("jobName="+jobName);
		adminReportsJobStatusPage.clickOnSubmit();
		if(!(adminReportsJobStatusPage.getRandomNum().equals("0"))){
		tableName=adminReportsJobStatusPage.getNameInTable();
		tableStatus=adminReportsJobStatusPage.getStatusInTable();
		System.out.println("tbalename="+tableName);
		System.out.println("tableStatus="+tableStatus);
		
		adminRecruitmentPage= adminHomePage.clickRecruitmentTab();
		adminRecruitmentPage.clickOnSearchButton();
		adminRecruitmentPage.sendName(jobName);
		size=adminRecruitmentPage.getSizeOfCards();
		if(size>1) {
			jobNameHeader=adminRecruitmentPage.getJobNameOnheader();
			adminRecruitmentPage.clickOnApplication();
			adminJobsPage.clickOnSearch(tableName);
			

		}else {
			adminRecruitmentPage.clickOnActiveInactiveButton();
			adminRecruitmentPage.clickOnInactiveButton();
			jobNameHeader=adminRecruitmentPage.getJobNameOnheader();
			adminRecruitmentPage.clickOnApplication();
			adminJobsPage.clickOnSearch(tableName);
			
		}
		}else {
			applicationNo=adminRecruitmentPage.getApplicationNo();
			if(applicationNo.equals("0")) value=true;
		
		}
		Assert.assertTrue(value);
	}

}

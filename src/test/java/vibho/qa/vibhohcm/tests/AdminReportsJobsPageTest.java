package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsJobsPageTest extends BaseTest {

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
		adminReportsJobsPage=adminReportsPage.clickOnJobsTab();
	}

	@Test
	public void jobReportsTest() throws InterruptedException {
		adminReportsJobsPage.clickOnSelectCompany();
		adminReportsJobsPage.getTheListandSelectCompany();
		jobName=adminReportsJobsPage.getJobName();
		System.out.println("jobName="+jobName);
		adminReportsJobsPage.clickOnSubmit();
		//		companyName=adminReportsCompanyPage.getCompanyName();
		noOfRows=adminReportsJobsPage.getTableInfo();
		System.out.println("noOfRows in table is:"+noOfRows);
		adminRecruitmentPage= adminHomePage.clickRecruitmentTab();
		adminRecruitmentPage.clickOnSearchButton();
		adminRecruitmentPage.sendName(jobName);
		size=adminRecruitmentPage.getSizeOfCards();
		if(size>1) {
			jobNameHeader=adminRecruitmentPage.getJobNameOnheader();
			applicationNo=adminRecruitmentPage.getApplicationNo();
			System.out.println("no of applications in recrotment is :"+applicationNo);
			System.out.println("jobNameHeader="+jobNameHeader);
			if(jobNameHeader.equalsIgnoreCase(jobName) & noOfRows.equalsIgnoreCase(applicationNo) ) {
				value=true;
			}
			else {
				value=false;
			}

		}else {
			adminRecruitmentPage.clickOnActiveInactiveButton();
			adminRecruitmentPage.clickOnInactiveButton();
			jobNameHeader=adminRecruitmentPage.getJobNameOnheader();
			applicationNo=adminRecruitmentPage.getApplicationNo();
			System.out.println("jobNameHeader="+jobNameHeader);
			System.out.println("no of applications in recrotment is :"+applicationNo);
			if(jobNameHeader.equalsIgnoreCase(jobName) & noOfRows.equalsIgnoreCase(applicationNo) ) {
				value=true;
			}
			else {
				value=false;
			}
		}

		Assert.assertTrue(value);
	}

}

package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsCompanyPageTest extends BaseTest {

	String companyName=null;
	String companyNameFotter=null;
	boolean value=true;

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsCompanyPage=adminReportsPage.clickOnCompanyTab();
	}

	@Test
	public void companyReportsTest() throws InterruptedException {
		adminReportsCompanyPage.clickOnSelectCompany();
		adminReportsCompanyPage.getTheListandSelectCompany();
		adminReportsCompanyPage.clickOnSubmit();
		companyName=adminReportsCompanyPage.getCompanyName();
		adminReportsCompanyPage.getTableInfo();
		adminRecruitmentPage= adminHomePage.clickRecruitmentTab();
		adminRecruitmentPage.clickOnSearchButton();
		adminRecruitmentPage.sendName(companyName);
		companyNameFotter=adminRecruitmentPage.getCompanyNameOfFotter();
		System.out.println("companyNameFotter="+companyNameFotter);
		if(companyNameFotter.equalsIgnoreCase(companyName)) {
			value=true;
		}
		else {
			value=false;
		}



		Assert.assertTrue(value);
	}

}

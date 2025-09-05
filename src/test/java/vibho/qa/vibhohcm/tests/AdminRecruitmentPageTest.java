package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminRecruitmentPageTest extends BaseTest {
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminRecruitmentPage= adminHomePage.clickRecruitmentTab();
	}
	//div[@class='hcm-rangeslider-component']/child::span/child::span/following-sibling::span/following-sibling::span/following-sibling::span/following-sibling::span/following-sibling::span
	@Test(priority=1)
	public void createJobTest(){
		adminRecruitmentPage.clickCreateJobButton();
		adminRecruitmentPage.enterJobTitle("Automation Job Title");
		adminRecruitmentPage.selectCompany("Vibho");
		adminRecruitmentPage.enterDepartments("department1,department2");
		adminRecruitmentPage.enterLocations("Hyd, pune");
		adminRecruitmentPage.enterJobDescription("this is the description from automation");
		adminRecruitmentPage.clickContinueButtonInJobDetails();
		adminRecruitmentPage.selectJobType("Freelance");
		adminRecruitmentPage.selectSeniorityLevel("Intermediate");
		adminRecruitmentPage.enterIndustryType("software, software1");
		adminRecruitmentPage.clickContinueButtonInJobType();
		adminRecruitmentPage.selectSalaryType("Monthly");
		adminRecruitmentPage.handleSalarySlider("600000","600000");
		adminRecruitmentPage.handleWorkExperienceSlider("23", "25");
		adminRecruitmentPage.clickContinueButtonInSalary();
		adminRecruitmentPage.enterSkills("skill 1,skill 2");
		adminRecruitmentPage.enterEducation("Btech, Degree");
		adminRecruitmentPage.enterNumberOfOpenings("10");
		adminRecruitmentPage.clickSaveButtonInSkills();
		Assert.assertEquals(adminRecruitmentPage.getSuccessMessageAfterCreatingJob(), "Job created successfully...");
		adminRecruitmentPage.clickOkButton();
		
	}

}

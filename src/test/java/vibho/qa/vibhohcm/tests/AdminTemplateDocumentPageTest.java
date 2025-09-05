package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminTemplateDocumentPageTest extends BaseTest {
	String docTitleName= "doc"+testUtil.generateRandomText(5);
	String templateName= "ggg";
	
	int rowN=4;
	int colN=5;
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminTemplatesPage = adminHomePage.clickOnTemplatesTab();
		adminTemplateDocumentsPage=adminTemplatesPage.clickOnTemplateDocumentTab();
				
	}
	
	@Test(priority = 1)
	public void addDocumentWithFileTest() {
		adminTemplateDocumentsPage.clickOnAddDocument();
		adminTemplateDocumentsPage.enterDocumentTitle(docTitleName);
		//adminTemplateDocumentsPage.clickOnselectTab();
		adminTemplateDocumentsPage.clickOnChooseFile("temdoc1.pdf");
		adminTemplateDocumentsPage.clickOnSaveAndNewDocument();
		Assert.assertTrue(adminTemplateDocumentsPage.clickOnOKButton());
	}
	@Test(priority = 2)
	public void addDocumentTest() {
		//adminTemplateDocumentsPage.clickOnAddDocument();
		adminTemplateDocumentsPage.enterDocumentTitle(docTitleName);
		adminTemplateDocumentsPage.clickOnselectTabOnVisibleText(templateName);
		adminTemplateDocumentsPage.clickonValueOfVariable("jku894");
		//adminTemplateDocumentsPage.clickOnselectTab();
		//adminTemplateDocumentsPage.clickOnChooseFile("temdoc1.pdf");
		adminTemplateDocumentsPage.clickOnSaveButton();
		Assert.assertTrue(adminTemplateDocumentsPage.clickOnOKButton());
	}
	@Test(priority = 3)
	public void editTemplateDocuments() throws Exception {
		adminTemplateDocumentsPage.clickOneditButton(rowN,colN);
		adminTemplateDocumentsPage.enterDocumentTitle(docTitleName);
		adminTemplateDocumentsPage.selectEmployeeRandomly();
		adminTemplateDocumentsPage.clickOnTemplatePriview();
		adminTemplateDocumentsPage.clickOnTemplatePriviewClose();
		adminTemplateDocumentsPage.clickOnTemplateUpdate();
		Assert.assertTrue(adminTemplateDocumentsPage.clickOnOKButton());
	}
	

}

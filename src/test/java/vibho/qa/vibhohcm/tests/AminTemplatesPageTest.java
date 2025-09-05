package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AminTemplatesPageTest extends BaseTest {
	String docTitleName= "doc"+testUtil.generateRandomText(5);
	String templatesName= testUtil.generateTemplateName();
	int rowN=4;
	int colN=5;
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminTemplatesPage = adminHomePage.clickOnTemplatesTab();
				
	}
	@Test(priority=0)
	public void checkMondatoryfieldsOnTemplates() {
		adminTemplatesPage.clickOnCreatingTamplate();
		adminTemplatesPage.doClickOnSave();
		adminTemplatesPage.checkMonidotaryfields();
		adminTemplatesPage.enterTemplatename(templatesName+"req");
		adminTemplatesPage.doClickOnSave();
		adminTemplatesPage.selectCustomize();
		adminTemplatesPage.doClickOnPriview();
		adminTemplatesPage.doClickOnClose();
		adminTemplatesPage.doClickOnSave();
		Assert.assertTrue(adminTemplatesPage.doClickOnButtonOnSvedTemplate());
	}
	
	@Test(priority = 1)
	public void creatingTamplateTest() {
		adminTemplatesPage.clickOnCreatingTamplate();
		adminTemplatesPage.enterTemplatename(templatesName);
		adminTemplatesPage.selectCustomize();
		adminTemplatesPage.doClickOnPriview();
		adminTemplatesPage.doClickOnClose();
		adminTemplatesPage.doClickOnSave();
		Assert.assertTrue(adminTemplatesPage.doClickOnButtonOnSvedTemplate());
	}
	
	@Test(priority = 2)
	public void searchOnCreatedTamplateTest() {
		Assert.assertTrue(adminTemplatesPage.searchCreatedTemplate(templatesName));
		
	}
	@Test(priority = 3)
	public void clickOnPriviewTamplateTest() throws InterruptedException{
		//adminTemplatesPage.searchCreatedTemplate(templatesName);
		adminTemplatesPage.doClickOnDropDownMenu();
		Assert.assertTrue(adminTemplatesPage.doClickOnPriviewMenu());
	}
	@Test(priority = 4)
	public void clickOnEditTamplateTest() throws InterruptedException {
		//adminTemplatesPage.searchCreatedTemplate(templatesName);
		adminTemplatesPage.doClickOnDropDownMenu();
		adminTemplatesPage.doClickOnEditMenu();
		adminTemplatesPage.editSelectedCustomize();
		adminTemplatesPage.doClickOnPriview();
		adminTemplatesPage.doClickOnClose();
		adminTemplatesPage.doClickOnSave();
		Assert.assertTrue(adminTemplatesPage.doClickOnButtonOnSvedTemplate());
	}
	@Test(priority = 5)
	public void clickOnDuplicateTamplateTest() throws InterruptedException  {
		adminTemplatesPage.searchCreatedTemplate(templatesName);
		adminTemplatesPage.doClickOnDropDownMenu();
		adminTemplatesPage.doClickOnduplicateMenu();
		adminTemplatesPage.enterTemplatename("dup"+templatesName);
		//adminTemplatesPage.doClickOnPriview();
		//adminTemplatesPage.doClickOnClose();
		adminTemplatesPage.doClickOnSave();
		adminTemplatesPage.doClickOnButtonOnSvedTemplate();
		Assert.assertTrue(adminTemplatesPage.searchCreatedTemplate("dup"+templatesName));
	}
	@Test(priority = 6)
	public void addExistingTemplateName() {
		adminTemplatesPage.clickOnCreatingTamplate();
		adminTemplatesPage.enterTemplatename(templatesName);
		adminTemplatesPage.selectCustomize();
		adminTemplatesPage.doClickOnPriview();
		adminTemplatesPage.doClickOnClose();
		adminTemplatesPage.doClickOnSave();
		adminTemplatesPage.isErrorMessageDisplayedAfterEnterSameTemplateName();
	}
	@Test(priority = 7)
	public void addDocumentWithFileTest() {
		adminTemplateDocumentsPage=adminTemplatesPage.clickOnTemplateDocumentTab();
		adminTemplateDocumentsPage.clickOnAddDocument();
		adminTemplateDocumentsPage.enterDocumentTitle(docTitleName);
		//adminTemplateDocumentsPage.clickOnselectTab();
		adminTemplateDocumentsPage.clickOnChooseFile("temdoc1.pdf");
		adminTemplateDocumentsPage.clickOnSaveAndNewDocument();
		Assert.assertTrue(adminTemplateDocumentsPage.clickOnOKButton());
	}
	@Test(priority = 8)
	public void addDocumentTest() {
		//adminTemplateDocumentsPage.clickOnAddDocument();
		adminTemplateDocumentsPage.enterDocumentTitle(docTitleName);
		adminTemplateDocumentsPage.clickOnselectTabOnVisibleText(templatesName);
		adminTemplateDocumentsPage.clickonValueOfVariable("jku894");
		//adminTemplateDocumentsPage.clickOnselectTab();
		//adminTemplateDocumentsPage.clickOnChooseFile("temdoc1.pdf");
		adminTemplateDocumentsPage.clickOnSaveButton();
		Assert.assertTrue(adminTemplateDocumentsPage.clickOnOKButton());
	}
	@Test(priority = 9)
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

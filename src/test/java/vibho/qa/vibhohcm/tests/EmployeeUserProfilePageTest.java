package vibho.qa.vibhohcm.tests;


import org.testng.annotations.Test;
import vibho.qa.vibhohcm.base.BaseTest;

public class EmployeeUserProfilePageTest extends BaseTest {
	String signatureText=testUtil.generateRandomText(5);
	@Test(priority=1)
	public void  EmployeeUserProfilePageTest()throws InterruptedException {
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeeHomePage.clickOnUserProfileTab();

		//@Test(priority=1)
		//public void uploadProfilePicTest() throws Exception{
		employeeUploadProfilePicPage=employeeHomePage.clickOnUploadProfilePicButton();
		employeeUploadProfilePicPage.choosingSignatureFileOfEmployee("santhosh.jpeg");
		employeeUploadProfilePicPage.clickSubmitButton();

		//}
		//@Test(priority=2) 
		//public void uploadSignatureTest() throws Exception{
		employeeHomePage.clickOnUserProfileTab();
		employeeUploadSignaturePage=employeeHomePage.clickOnUploadSignatureButton();
		employeeUploadSignaturePage.clickUpdateSignature();
		employeeUploadSignaturePage.enterSinatureText("signatureText");
		employeeUploadSignaturePage.clickSubmitSignatureButton();
	}
}


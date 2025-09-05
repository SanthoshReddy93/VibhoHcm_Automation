package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminTemplateDocumentsPage {

	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line

	private By addDocument= By.xpath("//span[text()='Add Document']");
	private By docTitle=By.id("doc_title");
	private By docInput=By.id("simage");
	private By chooseFileButton=By.xpath("//span[text()='Choose file']");
	private By selectTemplates=By.name("id");
	private By selectClickButton=By.id("select2-id-container");
	//private By selectTemplates=By.xpath("//div[@class='form-floating-field']/select");//("//div[@class='form-floating-field']/select[@class='select2 select2-hidden-accessible']");
	private By saveAndNewButton=By.xpath("//button[contains(text(),'Save & New')]");
	private By okButton=By.xpath("//button[text()='OK']");
	private By saveButton=By.xpath("//button[text()=' Save']");
	private By valuId=By.id("Asset_Serial_No");//id("Asset_Serial_No");
	private By tPriviewButton=By.xpath("//a[text()='Preview']");
	private By tUpdateButton=By.xpath("//button[text()='Update']");
	private By priviewCloseButton=By.xpath("//button[text()='Close']");
	private By classCloseButton=By.xpath("//span[text()='×']");//By.className("close");
	private By closeButton=By.xpath("//button[text()='Close']");
	private By selectEmployee=By.id("emp_id");


	//2. Create a page constructor
	public AdminTemplateDocumentsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create a page actions
	@Step("..... clcik on add document......")
	public void clickOnAddDocument() {
		eleUtil.doClick(addDocument);
	}
	@Step("...enter a document title")
	public void enterDocumentTitle(String docTitleName) {
		eleUtil.waitForElementVisible(docTitle, AppConstants.DEFAULT_LONG_TIME_OUT );
		eleUtil.doSendKeys(docTitle, docTitleName);
	}
	@Step("..click on choose file...")
	public void clickOnChooseFile(String fileName) {
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		eleUtil.waitForElementPresence(this.docInput, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementPresence(this.docInput, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/template documents/"+fileName);
	}
	
	@Step("..... clcik on save and new document......")
	public void clickOnSaveAndNewDocument() {
		eleUtil.doClick(saveAndNewButton);
	}
	@Step("..... clcik on OK button......")
	public boolean clickOnOKButton() {
		eleUtil.waitForElementVisible(okButton, AppConstants.DEFAULT_LONG_TIME_OUT );
		try{
			eleUtil.doClick(okButton);
			return true;
		}
		catch(NoSuchElementException e) {
			System.out.println(" ok button is not available");
			return false;
		}
	}
	
	
	@Step("..... clcik on save button......")
	public void clickOnSaveButton() {
		eleUtil.doClick(saveButton);
	}

	@Step("..... click on select Tab......")
	public void clickOnselectTab() {
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		//eleUtil.waitForElementVisible(this.selectTemplates, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.doClick(selectClickButton);
		eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(selectTemplates);
		eleUtil.doClick(selectClickButton);
	}
	@Step("..... click on select Tab by visible text......")
	public void clickOnselectTabOnVisibleText(String nameOfTemplates) {
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		//eleUtil.waitForElementVisible(this.selectTemplates, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.doClick(selectClickButton);
		eleUtil.selectDropDownByVisibleText(selectTemplates, nameOfTemplates);
		eleUtil.doClick(selectClickButton);
	}
	@Step("...enter value on select Tab...")
	public void clickonValueOfVariable(String val) {
		eleUtil.doSendKeys(valuId, val);
	}
	@Step("...click on edit button...")
	public void clickOneditButton(int rowNo,int col) {
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		int r=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
		int c=driver.findElements(By.xpath("//table[@id='datatable']//tr/td")).size();
		if(r>0) {
			System.out.println("size of tbaleis ="+r);
			System.out.println("size of tbaleis ="+c);
			driver.findElement(By.xpath("//table[@id='datatable']//tr["+rowNo+"]/td["+col+"]")).click();
		}
	}
	@Step("..... clcik on priview  template......")
	public void clickOnTemplatePriview() {
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		eleUtil.doClick(tPriviewButton);
	}
	@Step("..... clcik on priview close template......")
	public void clickOnTemplatePriviewClose() throws Exception {
		Thread.sleep(5000);
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		//eleUtil.doclickUsingJavaScript(closeButton);
		eleUtil.doClick(classCloseButton);
	}
	@Step("..... clcik on update  template......")
	public void clickOnTemplateUpdate() {
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		eleUtil.doClick(tUpdateButton);
	}
	@Step(".... select employee randomly...")
	public void selectEmployeeRandomly() {
		eleUtil.waitForElementPresence(this.selectEmployee, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(selectEmployee);
	}
}

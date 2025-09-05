package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;
//import vibho.qa.vibhohcm.testutils.TestUtil;

public class AdminTemplatesPage {
	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line
	//private TestUtil testUtil;
	//1. Private By Locators
	private By logoutLink = By.partialLinkText("Logout");
	private By templates = By.xpath("//a[contains(text(),'Templates')]");
	private By templateDocuments = By.xpath("//a[contains(text(),'Template Documents')]");
	private By templateName=By.id("template_name");
	private By selectTab= By.xpath("//span[@class='select2-selection select2-selection--single']");
	//By.id("select2-dropdown_id-container");
	private By selectsAsset=By.xpath("//li[contains(text(),'Asset Type')]//parent::ul[@class='select2-results__options']");
	private By editSelectedAsset=By.xpath("//li[contains(text(),'Asset Price')]//parent::ul[@class='select2-results__options']");
	private By prviewButton=By.xpath("//a[text()='Preview']");
	private By closeButton=By.xpath("//button[text()='Close']");
	private By closeMark=By.xpath("//button[@class='close']");
	private By saveButton=By.xpath("//button[@class='hcm-btn hcm-btn-primary hcm-btn-hasicon-right']/span[text()='Save']");
	private By okButton=By.xpath("//button[text()='OK']");
	private By searchButton = By.className("expandable-search-label");
	private By searchElement=By.id("search");
	private By serchedTamplate = By.xpath("//div[@class='hcm-job-position-card-header-info p-0']/h4");
	private By errorMSG=By.id("template_name-error");
	private By dropDownButton=By.xpath("//div[@class='dropdown edit__btn']/button");//By.id("dropdownMenuButton");;//xpath("//div[@class='hcm-job-position-card hcm-job-position-card_1  template_edit_btn']/descendant-or-self::button[@class='btn']");//id("dropdownMenuButton");//xpath("//div[@class='dropdown edit__btn']/button[@id='dropdownMenuButton']");
	private By menuPriviewButton=By.xpath("//a[text()='Preview']");
	private By editButton=By.xpath("//a[text()='Edit']");
	private By duplicateButton=By.xpath("//a[text()='Duplicate']");
	private By useButton=By.xpath("//a[text()='Use']");
	private By closePrivewButton=By.xpath("//button[text()='Close']");//xpath("//button[@class='btn btn-secondary']");
	private By templateNameError=By.id("template_name-error");
	private By reqField=By.id("myTextarea-error");


	private By createTemplate = By.xpath("//span[contains(text(),'Create Template')]");

	//2. Create a page constructor
	public AdminTemplatesPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line

	}


	//3. Create a page actions
	@Step("...check monidotary fiels...")
	public void checkMonidotaryfields() {
		
	}
	@Step("...check monidotary fiels...")
	public void checkRequiredfields() {
		
	}
	@Step("..... clcik on create a  template......")
	public boolean clickOnCreatingTamplate() {
		eleUtil.doClick(createTemplate);
		return true;

	}
	@Step("...enter a templete name ....")
	public void enterTemplatename(String templatesName) {
		eleUtil.waitForElementVisible(templateName, AppConstants.DEFAULT_LONG_TIME_OUT );
		eleUtil.doSendKeys(templateName, templatesName);
	}
	
	@Step("...select customiz....")
	public void selectCustomize() {
		eleUtil.scrollToViewElement(selectTab);
		eleUtil.doClick(selectTab);
		eleUtil.doActionsClick(selectsAsset);			
	}
	@Step("...click on priview")
	public void doClickOnPriview() {
		eleUtil.scrollToViewElement(prviewButton);
		eleUtil.doClick(prviewButton);
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		//eleUtil.doClick(this.closeButton);
	}
	@Step("... click on close....")
	public void doClickOnClose() {
		eleUtil.waitForElementVisible(closeMark, AppConstants.DEFAULT_LONG_TIME_OUT );
		eleUtil.doClick(closeMark);
	}
	@Step("... click on save....")
	public void doClickOnSave() {
		eleUtil.waitForElementVisible(saveButton, AppConstants.DEFAULT_LONG_TIME_OUT );
		eleUtil.scrollToViewElement(saveButton);
		eleUtil.doClick(saveButton);
	}
	@Step("...click on ok button")
	public boolean doClickOnButtonOnSvedTemplate() {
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
	@Step("..search the created Template")
	public boolean searchCreatedTemplate(String templateName) {
		eleUtil.waitForElementVisible(searchButton, AppConstants.DEFAULT_LONG_TIME_OUT );
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		eleUtil.doClick(searchButton);
		
		eleUtil.doSendKeys(searchElement, templateName);
		System.out.println("return val="+driver.findElement(By.xpath("//h4[contains(text(),'"+templateName+"')]")).isDisplayed());
		try {
			return driver.findElement(By.xpath("//h4[contains(text(),'"+templateName+"')]")).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("Template is not displayed after search");
			return false;
		}
			}
	
	@Step("...checking error message tamplate name is already exits...")
	public boolean isErrorMessageDisplayedAfterEnterSameTemplateName() {
		try {
			return eleUtil.getElement(this.errorMSG).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("error message is not displayed after trying to add  existing template name");
			return false;
		}
	
	}
	@Step("... click on dropdown menu button....")
	public void doClickOnDropDownMenu() throws InterruptedException {
		Thread.sleep(5000);
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		eleUtil.waitForElementVisible(dropDownButton, AppConstants.DEFAULT_LONG_TIME_OUT );
		driver.findElement(By.xpath("//div[@class='dropdown edit__btn']/button")).click();
		//eleUtil.doClick(this.dropDownButton);
	}

	@Step("... click on priview drop down  button....")
	public boolean doClickOnPriviewMenu() {
		driver.findElement(By.xpath("//a[text()='Preview']")).click();
		eleUtil.waitForElementVisible(closePrivewButton, AppConstants.DEFAULT_LONG_TIME_OUT );
		try {
			eleUtil.doClick(closePrivewButton);
			return true;
		}
		catch(NoSuchElementException e) {
			System.out.println("template priview is not available");
			return false;
		}

	}
	@Step("... click on edit drop down  button....")
	public void doClickOnEditMenu() {
		eleUtil.waitForElementVisible(editButton, AppConstants.DEFAULT_LONG_TIME_OUT );
		//eleUtil.doClick(this.editButton);
		//driver.findElement(By.xpath("//div[@class='dropdown edit__btn']/button")).click();
		driver.findElement(By.xpath("//div[@class='dropdown-menu show']//a[text()='Edit']")).click();
		}
	@Step("...edit the selected customiz....")
	public void editSelectedCustomize() {
		eleUtil.scrollToViewElement(selectTab);
		eleUtil.doClick(selectTab);
		eleUtil.doActionsClick(editSelectedAsset);			
	}
	@Step("... click on duplicate drop down  button....")
	public void doClickOnduplicateMenu(){
		//Thread.sleep(3000);
		//eleUtil.doClick(this.editButton);
		//driver.findElement(By.xpath("//div[@class='dropdown edit__btn']/button")).click();
		driver.findElement(By.xpath("//div[@class='dropdown-menu show']//a[text()='Duplicate']")).click();
		}
	

	// navagite to template document page
	@Step("...clicking on template document Tab in the template page ...")
	public AdminTemplateDocumentsPage clickOnTemplateDocumentTab() {
		eleUtil.waitForElementPresence(this.templateDocuments, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminTemplateDocumentsPage(driver);
	}
	

}

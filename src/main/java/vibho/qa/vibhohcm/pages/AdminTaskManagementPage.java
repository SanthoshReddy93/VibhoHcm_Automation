package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminTaskManagementPage {

	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line

	//1. Private By Locators
	//private By logoutLink = By.partialLinkText("Logout");
	private By addTask=By.xpath("//span[text()='Add Task']");
	private By taskName=By.id("item_name");
	private By saveButton=By.xpath("//button[contains(text(),' Save')]");
	private By msgId=By.id("swal2-content");
	private By okButton=By.xpath("//button[text()='OK']");
	private By searchButton=By.className("expandable-search-label");
	private By inputTaskName=By.id("search");		
	private By edittaskName=By.xpath("//table[@id='datatable']//tr/td[3]");
	private String searchedTaskName=null;
	private By editButton=By.xpath("//a[text()='Edit']");
	private By newTaskName=By.id("item_name");
	private By updateButton=By.xpath("//button[contains(text(),'Update')]");


	//2. Create a page constructor
	public AdminTaskManagementPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//3. Create a page actions
	@Step("..clilck on add task...")
	public void clickOnAddTask() {
		eleUtil.waitForElementPresence(this.addTask, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(addTask);
	}
	@Step("..enter a name of the task...")
	public void enterTaskName(String name) {
		eleUtil.waitForElementPresence(this.taskName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(taskName, name);
	}
	@Step("..clilck on save added task...")
	public void clickOnSaveTask() {
		eleUtil.waitForElementPresence(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
	}
	@Step("...click on ok button after status changed")
	public boolean clickOnOKButton() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.waitForElementPresence(this.msgId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doElementIsDisplayed(msgId);
		try {
			eleUtil.doClick(okButton);
			return true;
		}catch(NoSuchElementException e) {
			System.out.println(" ok button is not available");
			return false;
		}
		
	}
	@Step("...enter the task name to search...")
	public boolean searchTaskName(String name) {
		eleUtil.waitForElementVisible(searchButton, AppConstants.DEFAULT_LONG_TIME_OUT );
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		eleUtil.doClick(searchButton);
		
		eleUtil.doSendKeys(inputTaskName, name);
		searchedTaskName=driver.findElement(By.xpath("//table[@id='datatable']//tr/td[1]")).getText();
		String inputName=searchedTaskName.replace(" ", "");
		name=name.replace(" ", "");
		if(name.equals(inputName)) {
			return true;
		}else return false;
		
		
	}
	@Step("....edit the task name....")
	public void editTaskName() {
		//searchTaskName(searchedTaskName);
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doClick(edittaskName);
		eleUtil.doClick(editButton);
		
	}
	
	@Step("...enter a new task name...")
	public void enterNewTaskName(String name) {
		eleUtil.doSendKeys(newTaskName, name);
	}
	@Step("..click on update button...")
	public void clickOnUpdate() {
		eleUtil.doClick(updateButton);
	}

}

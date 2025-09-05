package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminNoticePeriodPage {

	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line

	//1. Private By Locators
	//private By logoutLink = By.partialLinkText("Logout");
	private By tableAction=By.xpath("//table[@id='datatable']//tr/td[3]");
	private By actionButton=By.id("dropdownMenuButton");
	private By editButton=By.xpath("//a[text()='Edit']");
	private By noticeperiod=By.id("notice_period_days");
	private By updateButton=By.xpath("//button[text()='Update']");
	private By updateMsg=By.id("swal2-title");
	private By okButton=By.xpath("//button[text()='OK']");

	//2. Create a page constructor
	public AdminNoticePeriodPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create a page actions
	@Step("..... click on actions......")
	public void clickOnActions() {
		eleUtil.waitForElementPresence(this.tableAction, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		//eleUtil.doActionsClick(actionButton);

	}
	@Step("...click on edit button...")
	public void clickOnEdit() {
		eleUtil.doClick(editButton);
	}
	@Step("..edit notice period...")
	public void editNoticePeriod(String noticeNum) {
		eleUtil.doSendKeys(noticeperiod, noticeNum);
		
	}
	@Step("...click on edit button...")
	public void clickOnUpdate() {
		eleUtil.doClick(updateButton);
	}
	
	@Step("...click on ok button after status changed")
	public boolean clickOnOKButton() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.waitForElementPresence(this.updateMsg, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doElementIsDisplayed(updateMsg);
		try {
			eleUtil.doClick(okButton);
			return true;
		}catch(NoSuchElementException e) {
			System.out.println(" ok button is not available");
			return false;
		}
	
	}
}

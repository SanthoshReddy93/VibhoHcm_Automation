package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeDashboardPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By checkInOut= By.xpath("//button[@class='hcm-checkin-btn']");  
     
  

	//2. Create a page constructor
	public EmployeeDashboardPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	@Step("...clicking check in  button...")
	public void clickCheckInOutButton() {
		eleUtil.waitForElementPresence(this.checkInOut, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.checkInOut); 
	}
	
}



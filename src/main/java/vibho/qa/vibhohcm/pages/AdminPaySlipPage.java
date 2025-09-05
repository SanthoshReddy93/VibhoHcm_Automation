package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminPaySlipPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	
	private By selectMenu = By.id("month");
	private By selectYear=By.xpath("//table[@class='dp_yearpicker dp_body']//tr[3]/td[2]");
	private By selctMonth=By.xpath("//table[@class='dp_monthpicker dp_body']//tr[1]/td[3]");
	private By submitButton=By.id("Submit");
	private By selectPayDate=By.id("pay_date");
	private By tableColumns=By.xpath("//table[@id='datatable']//tr");
	
	//2. Create a page constructor
	public AdminPaySlipPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	
	//3. Create page actions/Methods
	
	@Step("..... select  month and year ......")
	public void selectMonth(String date) {
		//eleUtil.waitForElementPresence(this.selectMenu, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectZebraCalenderDate(selectMenu,date);
		//eleUtil.doClick(selctMonth);
	}
	@Step("....click on submit button...")
	public void clickOnSubmit() {
		eleUtil.doClick(submitButton);
	}
	
	@Step("...get month..")
	public String gettingMonth() {
		String month=driver.findElement(By.id("month")).getAttribute("value");
		System.out.println("selected month="+month);
		return month;
	}
	@Step("...get the columns and check the data..")
	public int tableData() throws InterruptedException {
		Thread.sleep(3000);
		int size=eleUtil.getTotalElementsCount(tableColumns);
		System.out.println("size="+size);
		return size;
	}
}

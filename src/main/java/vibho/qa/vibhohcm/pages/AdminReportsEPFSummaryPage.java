package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsEPFSummaryPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By employeeSelection=By.className("selection");
	private By selectEmployee=By.id("emp_id");
	private By allEmployee=By.xpath("//li[text()='All']");
	private By statusSelection=By.xpath("(//span[@class='selection'])[2]");
	private By allStatus=By.xpath("//li[text()='All']");
	private By month=By.id("month");
	private By submit =By.xpath("(//button[text()='Submit'])[2]");
	private By employeeInTable=By.xpath("//table[@id='datatable']//tr[1]/td[2]");
	private By employeePFInTable=By.xpath("//table[@id='datatable']//tr[1]/td[5]");
	

	//2. Create a page constructor
	public AdminReportsEPFSummaryPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

//	@Step("...select the employee....")
//	public void selectEmployee() {
//		eleUtil.doClick(employeeSelection);
//		eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(selectEmployee);
//	}
	@Step("...select the employee....")
	public void selectEmployee() {
		eleUtil.doClick(employeeSelection);
		eleUtil.doClick(allEmployee);
	}

	@Step("...select the status all....")
	public void selectStatusAll() {
		eleUtil.doClick(statusSelection);
		eleUtil.doClick(allStatus);
	}
	@Step("....select month....")
	public void selectDate(String date) {
		eleUtil.selectZebraCalenderDate(month, date);
	}
	@Step("..click on submit...")
	public void clickOnSubmit() {
		eleUtil.doClick(submit);
	}
	@Step("..get employee name in table ")
	public String getEmployeeNameInTable() throws InterruptedException {
		Thread.sleep(5000);
		String employeeName=eleUtil.doElementGetText(employeeInTable);
		System.out.println("emaployee name in regularization:"+employeeName);
		String[] nameSplit=employeeName.split("\\(");
		String[] nameSplit1=nameSplit[1].split("\\)");
//		System.out.println("length of emp is:"+nameSplit1.length);
//		for(int i=(nameSplit1.length-1); i>=0; i--) 
//		    System.out.println("myArray["+i+"] : "+ nameSplit1[i]);

		return nameSplit1[0];
	}
	@Step("...get employee basic....")
	public String getEmployeeBasic() {
		String basic=eleUtil.doElementGetText(employeePFInTable);
		System.out.println("PF amount="+basic);
		return basic;
		
	}

}

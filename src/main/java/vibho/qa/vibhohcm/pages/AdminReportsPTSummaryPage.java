package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsPTSummaryPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By employeeSelection=By.className("selection");
	private By selectEmployee=By.id("emp_id");
	private By statusSelection=By.xpath("(//span[@class='selection'])[2]");
	private By allStatus=By.xpath("//li[text()='All']");
	private By submit =By.xpath("(//button[text()='Submit'])[2]");
	private By employeeInTable=By.xpath("//table[@id='datatable']//tr[1]/td[2]");
	private By taxAmount=By.xpath("//table[@id='datatable']//tr[1]/td[3]");
	private By column3=By.xpath("//table[@id='datatable']//tr/th[3]");
	

	//2. Create a page constructor
	public AdminReportsPTSummaryPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("...get column3 name....")
	public String getColumn3() throws InterruptedException {
		Thread.sleep(3000);
		String column3=eleUtil.doElementGetText(this.column3);
		System.out.println("Table column3="+column3);
		return column3;
		
	}
	@Step("...select the employee....")
	public void selectEmployee() {
		eleUtil.doClick(employeeSelection);
		eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(selectEmployee);
	}

	@Step("...select the status all....")
	public void selectStatusAll() {
		eleUtil.doClick(statusSelection);
		eleUtil.doClick(allStatus);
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
	@Step("...get employee tax Amount....")
	public String getEmployeeTaxAmount() {
		String taxAmount=eleUtil.doElementGetText(this.taxAmount);
		System.out.println("tax Amount amount="+taxAmount);
		return taxAmount;
		
	}
}



package vibho.qa.vibhohcm.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsLeaveAvailedAndBalancePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	
	private By empSelection=By.className("selection");
	private By empContainer=By.id("emp_id");
	private By leveTypeSelection=By.xpath("(//span[@class='selection'])[2]");
	private By leaveTypeId=By.id("leave_type_id");
	private By starDate =By.id("start_date");
	private By endDate=By.id("end_date");
	private By submitButton=By.xpath("(//button[text()='Submit'])[2]");
	private By empName=By.xpath("//table[@id='datatable']//tr/td[2]");
	private By column3=By.xpath("//table[@id='datatable']//tr/th[3]");
	private By column4=By.xpath("//table[@id='datatable']//tr/th[4]");
	private By column5=By.xpath("//table[@id='datatable']//tr/th[5]");
	private By column6=By.xpath("//table[@id='datatable']//tr/th[6]");
	private By column7=By.xpath("//table[@id='datatable']//tr/th[7]");
	private By totaleLeaves=By.xpath("//table[@id='datatable']/tbody/tr[1]/td[3]/table/tbody/tr[1]/td[1]");
	private By utalizedLeaves=By.xpath("//table[@id='datatable']/tbody/tr[1]/td[3]/table/tbody/tr[2]/td[1]");
	private By avvailabelLeaves=By.xpath("//table[@id='datatable']/tbody/tr[1]/td[3]/table/tbody/tr[3]/td[1]");
	private By searchEmpField=By.className("select2-search__field");
	private By searchResult=By.className("select2-results");
			
			
	//2. Create a page constructor
	public AdminReportsLeaveAvailedAndBalancePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	
	@Step("...get column3 name....")
	public String getColumn3() throws InterruptedException {
		Thread.sleep(3000);
		
		String column3=eleUtil.doElementGetText(this.column3);
		System.out.println("Table column3 name="+column3);
		return column3;
		
	}
	@Step("...get column4 name....")
	public String getColumn4() {
		
		String column4=eleUtil.doElementGetText(this.column4);
		System.out.println("Table column4 name="+column4);
		return column4;
		
	}
	@Step("...get column5 name....")
	public String getColumn5() {
		
		String column5=eleUtil.doElementGetText(this.column5);
		System.out.println("Table column5 name="+column5);
		return column5;
		
	}
	@Step("...get column6 name....")
	public String getColumn6() {
		
		String column6=eleUtil.doElementGetText(this.column6);
		System.out.println("Table column6 name ="+column6);
		return column6;
	}
	@Step("...get column7 name....")
	public String getColumn7() {
		
		String column7=eleUtil.doElementGetText(this.column7);
		System.out.println("Table column7 name ="+column7);
		return column7;
	}

	@Step("...click on employee container...")
	public void clickOnEmpCotainer() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(empSelection);
	}
	@Step("...select employee randlomly...")
	public void selectOneEmployeeRandomly() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(empContainer);
	}
	@Step("...select employee by visible text...")
	public void selectOneEmployeeByVisibleText(String ename) throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.selectDropDownByVisibleText(empContainer, ename);
	}
	@Step("....click on leave type container")
	public void clickOnLeaveTypeContainer() {
		eleUtil.doClick(leveTypeSelection);
	}
	@Step("...select the leave type....")
	public void selectLeaveTypeByVisibleText(String leaveType) {
		eleUtil.selectDropDownByVisibleText(leaveTypeId, leaveType);
	}
	
	@Step("...select start date ...")
	public void selectStartDate(String dateNum) {
		eleUtil.doClick(starDate);
		driver.findElement(By.xpath("//a[text()='"+dateNum+"']")).click();
	}
	@Step("...select end date ...")
	public void selectEndDate(String dateNum) {
		eleUtil.doClick(endDate);
		driver.findElement(By.xpath("//a[text()='"+dateNum+"']")).click();
	}
	@Step("...click on submit button ....")
	public void clickOnSubmit() {
		eleUtil.doClick(submitButton);
	}
	@Step("....get table size....")
	public int getTableSize() throws InterruptedException {
		Thread.sleep(3000);
		List<WebElement> elements=driver.findElements(By.xpath("//table[@id='datatable']//tr/td"));
		int rowSize=(elements.size()-1);
		return rowSize;
		
	}
	@Step("...search emp name....")
	public void searchEmpName(String name) throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doSendKeys(searchEmpField, name);
	}
	@Step("...search result ...")
	public void clickOnSearchResult() {
		eleUtil.doClick(searchResult);
	}
	
	@Step("...get employee name in table...")
	public String getEmployeeName() throws InterruptedException {
		Thread.sleep(5000);
		String employeeName=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[2]")).getText();
		System.out.println("emaployee name in regularization:"+employeeName);
		String[] nameSplit=employeeName.split("\\(");
		String[] nameSplit1=nameSplit[1].split("\\)");
		System.out.println("name="+nameSplit1[0]);
		return nameSplit1[0];
	}
	@Step("...get employee full name in table...")
	public String getEmployeeFullName() throws InterruptedException {
		Thread.sleep(5000);
		String employeeName=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[2]")).getText();
		System.out.println("emaployee name in regularization:"+employeeName);
		String empIP=employeeName.replace(" ", "");
		
		
//		String[] nameSplit=employeeName.split("\\(");
//		String[] nameSplit1=nameSplit[1].split("\\)");
//		System.out.println("name="+nameSplit1[0]);
		return employeeName;
	}
	@Step("..get totale leaves...")
	public String getTotalLeaves() throws InterruptedException {
		Thread.sleep(3000);
		String totalLeaves=eleUtil.doElementGetText(this.totaleLeaves);
		System.out.println("totalLeaves="+totalLeaves);
		return totalLeaves;
	}
	@Step("..get utalized leaves...")
	public String getUtalizedLeaves() {
		String utalizedLeaves=eleUtil.doElementGetText(this.utalizedLeaves);
		System.out.println("utalizedLeaves="+utalizedLeaves);
		return utalizedLeaves;
	}
	@Step("..get available leaves...")
	public String getAvailableLeaves() {
		String availableLeaves=eleUtil.doElementGetText(this.avvailabelLeaves);
		System.out.println("availableLeaves="+availableLeaves);
		return availableLeaves;
	}
	
	
//	@Step("...get From date in table...")
//	public String getFromDate() {
//		String fromDate=eleUtil.doElementGetText(this.fromDate);
//		System.out.println("fromDate="+fromDate);
//		return fromDate;
//	}
//	@Step("...get to date in table...")
//	public String getToDate() {
//		String toDate=eleUtil.doElementGetText(this.toDate);
//		System.out.println("toDate="+toDate);
//		return toDate;
//	}
//	@Step("...get employee leave closing balance days in table...")
//	public String getLeaveClosingBalanceDays() {
//		String empLeaveClsoingBalanceDays=eleUtil.doElementGetText(days);
//		System.out.println("empLeaveClsoingBalanceDays="+empLeaveClsoingBalanceDays);
//		return empLeaveClsoingBalanceDays;
//	}

}

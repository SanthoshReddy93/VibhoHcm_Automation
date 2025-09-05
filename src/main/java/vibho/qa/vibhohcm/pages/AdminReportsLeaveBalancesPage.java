package vibho.qa.vibhohcm.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsLeaveBalancesPage {

	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators

	private By empSelection=By.className("selection");
	private By empContainer=By.id("emp_id");
	private By statusSelection=By.xpath("(//span[@class='selection'])[2]");
	private By allStatus=By.xpath("//li[text()='All']");
	private By submit =By.xpath("(//button[text()='Submit'])[2]");
	private By columnSize=By.xpath("//table[@id='datatable']//tr/td");
	private By column3=By.xpath("//table[@id='datatable']//tr/th[3]");
	private By column4=By.xpath("//table[@id='datatable']//tr/th[4]");
	private By column5=By.xpath("//table[@id='datatable']//tr/th[5]");
	private By column6=By.xpath("//table[@id='datatable']//tr/th[6]");

	//2. Create a page constructor
	public AdminReportsLeaveBalancesPage(WebDriver driver) {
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

	//	@Step("...click on employee container...")
	//	public void clickOnEmpCotainer() throws InterruptedException {
	//		Thread.sleep(3000);
	//		eleUtil.doClick(empSelection);
	//	}
	@Step("...select employee randlomly...")
	public void selectOneEmployeeRandomly() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(empContainer);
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
	@Step("..get column size...")
	public int getColumnSize() {
		List<WebElement> elements=eleUtil.getElements(columnSize);
		int size=(elements.size());
		return size;
	}
	@Step("..get employee name in table ")
	public String getEmployeeNameInTable() throws InterruptedException {
		Thread.sleep(5000);
		String employeeName=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[2]")).getText();
		System.out.println("emaployee name in regularization:"+employeeName);
		String[] nameSplit=employeeName.split("\\(");
		String[] nameSplit1=nameSplit[1].split("\\)");
		System.out.println("name="+nameSplit1[0]);
		return nameSplit1[0];
		//return employeeName;
	}
	@Step("...get in Table column 3 amount gross pay....")
	public String getColumn3Leaves() {
		if(getColumnSize()>3) {
			String column3Leaves=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[3]")).getText();
			System.out.println("In table columnt 3 Leaves="+column3Leaves);
			return column3Leaves;
		}else
		return "0";

	}
	@Step("...get in Table column 4 amount gross pay....")
	public String getColumn4Leaves() {
		if(getColumnSize()>4) {
			String column4Leaves=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[4]")).getText();
			System.out.println("In table columnt 4 Leaves="+column4Leaves);
			return column4Leaves;
		}else
		return "0";
	}
	@Step("...get in Table column 5 amount gross pay....")
	public String getColumn5Leaves() {
		if(getColumnSize()>5) {
			String column5Leaves=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[5]")).getText();
			System.out.println("In table columnt 5 Leaves="+column5Leaves);
			return column5Leaves;
		}else
		return "0";
	}
	@Step("...get in Table column 6 amount gross pay....")
	public String getColumn6Leaves() {
		if(getColumnSize()>6) {
			String column6Leaves=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[6]")).getText();
			System.out.println("In table columnt 6 Leaves="+column6Leaves);
			return column6Leaves;
		}else
		return "0";
	}
}

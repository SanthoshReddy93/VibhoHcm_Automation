package vibho.qa.vibhohcm.pages;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsEmployeeMonthlySalaryStatementPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private String randomNumberLatest=null;
	private By employeeSelection=By.className("selection");
	private By selectEmployee=By.id("emp_id");
	private By allEmployee=By.xpath("//li[text()='All']");
	private By statusSelection=By.xpath("(//span[@class='selection'])[2]");
	private By allStatus=By.xpath("//li[text()='All']");
	private By month=By.id("month");
	private By submit =By.xpath("(//button[text()='Submit'])[2]");
	private By employeeInTable=By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[2]");
	private By column3Amount=By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[3]");
	private By column4Amount=By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[4]");
	private By column5Amount=By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[5]");
	private By column6Amount=By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[6]");
	private By roSize=By.xpath("//table[@id='datatable']//tr");
	private By column3=By.xpath("//table[@id='datatable']//tr/th[3]");
	private By column4=By.xpath("//table[@id='datatable']//tr/th[4]");
	private By column5=By.xpath("//table[@id='datatable']//tr/th[5]");
	private By column6=By.xpath("//table[@id='datatable']//tr/th[6]");
	
	

	//2. Create a page constructor
	public AdminReportsEmployeeMonthlySalaryStatementPage(WebDriver driver) {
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
	@Step("...get column4 name....")
	public String getColumn4() {
		String column4=eleUtil.doElementGetText(this.column4);
		System.out.println("Table column4="+column4);
		return column4;
		
	}
	@Step("...get column5 name....")
	public String getColumn5() {
		String column5=eleUtil.doElementGetText(this.column5);
		System.out.println("Table column5="+column5);
		return column5;
		
	}
	@Step("...get column6 name....")
	public String getColumn6() {
		String column6=eleUtil.doElementGetText(this.column6);
		System.out.println("Table column6="+column6);
		return column6;
		
	}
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
	@Step("...select the date ....")
	public void selectDate(String date) {
		eleUtil.selectZebraCalenderDate(month, date);
	}
	@Step("..click on submit...")
	public void clickOnSubmit() {
		eleUtil.doClick(submit);
	}
	@Step("...get random rowsize number....")
	public String getRandomColumnNumber() {
		List<WebElement> elements=eleUtil.getElements(roSize);
		int size=(elements.size())-1;
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		randomNumberLatest= Integer.toString(randomNumber);
		System.out.println("+randomNumberLatest = "+randomNumberLatest);
		return randomNumberLatest;
	}
	@Step("..get employee name in table ")
	public String getEmployeeNameInTable() throws InterruptedException {
		Thread.sleep(5000);
		randomNumberLatest=getRandomColumnNumber();
		String employeeName=driver.findElement(By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[2]")).getText();
		System.out.println("emaployee name in regularization:"+employeeName);
		String[] nameSplit=employeeName.split("\\(");
		String[] nameSplit1=nameSplit[1].split("\\)");
//		System.out.println("length of emp is:"+nameSplit1.length);
//		for(int i=(nameSplit1.length-1); i>=0; i--) 
//		    System.out.println("myArray["+i+"] : "+ nameSplit1[i]);
		System.out.println("+randomNumberLatest in column2"+randomNumberLatest);
		return nameSplit1[0];
	}
	@Step("...get in Table column 3 amount gross pay....")
	public String getColumn3Amount() {
		String column3Amount=driver.findElement(By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[3]")).getText();
		System.out.println("In table columnt 3 amount="+column3Amount);
		System.out.println("+randomNumberLatest in column3"+randomNumberLatest);
		return column3Amount;
		
	}
	@Step("...get in Table column 4 amount gross pay....")
	public String getColumn4Amount() {
		String column4Amount=driver.findElement(By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[4]")).getText();
		System.out.println("In table columnt 4 amount="+column4Amount);
		System.out.println("+randomNumberLatest in column4"+randomNumberLatest);
		return column4Amount;
		
	}
	@Step("...get in Table column 5 amount gross pay....")
	public String getColumn5Amount() {
		String column5Amount=driver.findElement(By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[5]")).getText();
		System.out.println("In table columnt 5 amount="+column5Amount);
		System.out.println("+randomNumberLatest in column5"+randomNumberLatest);
		return column5Amount;
		
	}
	@Step("...get in Table column 6 amount gross pay....")
	public String getColumn6Amount() {
		String column6Amount=driver.findElement(By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[6]")).getText();
		System.out.println("In table columnt 6 amount="+column6Amount);
		System.out.println("+randomNumberLatest in column6"+randomNumberLatest);
		return column6Amount;
		
	}

}




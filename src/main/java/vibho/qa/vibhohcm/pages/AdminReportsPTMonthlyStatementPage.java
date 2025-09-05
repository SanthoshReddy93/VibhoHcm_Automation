package vibho.qa.vibhohcm.pages;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsPTMonthlyStatementPage {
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
	private By roSize=By.xpath("//table[@id='datatable']//tr");
	
	
	//2. Create a page constructor
		public AdminReportsPTMonthlyStatementPage(WebDriver driver) {
			this.driver=driver;
			eleUtil=new ElementUtil(driver); //for Utils add this line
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
		System.out.println("emaployee name in table :"+employeeName);
		String[] nameSplit=employeeName.split("\\(");
		String[] nameSplit1=nameSplit[1].split("\\)");
//		System.out.println("length of emp is:"+nameSplit1.length);
//		for(int i=(nameSplit1.length-1); i>=0; i--) 
//		    System.out.println("myArray["+i+"] : "+ nameSplit1[i]);
		System.out.println("+randomNumberLatest in column2"+randomNumberLatest);
		System.out.println("emaployee name in table :"+nameSplit1[0]);
		return nameSplit1[0];
	}
	@Step("...get in Table column 3 amount gross pay....")
	public String getColumn3Amount() {
		String column3Amount=driver.findElement(By.xpath("//table[@id='datatable']//tr["+randomNumberLatest+"]/td[3]")).getText();
		System.out.println("In table columnt 3 amount="+column3Amount);
		System.out.println("+randomNumberLatest in column3"+randomNumberLatest);
		return column3Amount;
		
	}

}

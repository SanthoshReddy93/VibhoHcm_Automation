package vibho.qa.vibhohcm.pages;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsClaimsReportsPage {

	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators

	private By emplyeeContainer=By.className("selection");
	private By allEmployee=By.xpath("//li[text()='All']");
	private By selectStatus=By.xpath("(//span[@class='selection'])[2]");
	private By allStatus=By.xpath("//li[text()='All']");
	private By startDate=By.id("start_date");
	private By endDate=By.id("end_date");
	private By submit=By.xpath("(//button[text()='Submit'])[2]");
	private By tableInfo=By.id("datatable_info");
	private String randomNum=null;

	//2. Create a page constructor
	public AdminReportsClaimsReportsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("....click on employee contaire and select all ....")
	public void clickOnSelectEmployee() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(emplyeeContainer);
		eleUtil.doClick(allEmployee);
	}

	@Step("....click on select status contaire and select all ....")
	public void clickOnSelectStatus() throws InterruptedException {
		//Thread.sleep(3000);
		eleUtil.doClick(selectStatus);
		int size=7;
		Random random=new Random();
		int randomNum=random.nextInt(size)+1;
		if(randomNum==0) randomNum=randomNum+3;
		if(randomNum==1) randomNum=randomNum+2;
		if(randomNum==2) randomNum=randomNum+1;
		String randomeNumLetest=Integer.toString(randomNum);
		System.out.println("randomeNumLetest="+randomeNumLetest);
		driver.findElement(By.xpath("//span[@class='select2-results']/ul/li["+randomeNumLetest+"]")).click();

		//eleUtil.doClick(allStatus);
	}
	@Step("....click on stat date ....")
	public void clickOnStartDate(String selectStartDate) throws InterruptedException {
		eleUtil.waitForElementVisible(this.startDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(selectStartDate);
	}
	@Step("....click on stat date ....")
	public void clickOnEndDate(String selectEndDate) throws InterruptedException {
		eleUtil.waitForElementVisible(this.endDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(selectEndDate);
	}
	@Step("..click on submit ....")
	public void clickOnSubmit() {
		eleUtil.doClick(submit);
	}

	@Step("..get table info ....")
	public String getTableInfo() throws InterruptedException {
		Thread.sleep(5000);
		String tableInformtion=eleUtil.doElementGetText(tableInfo);
		System.out.println("companyName="+tableInformtion);
		String[] words=tableInformtion.split("\\s+");
		String noOfRows=words[4];
		if(noOfRows.equalsIgnoreCase("of")) {
			noOfRows="0";
		}
		for(String w:words){
		      System.out.println(w);
		    }
		return noOfRows;
	}

	@Step("... get random number .....")
	public String getRandomNum() throws NumberFormatException, InterruptedException {
		int size=Integer.valueOf(getTableInfo());
		if(size>10) {
			size=10;
			Random random = new Random();
			int randomNumber = random.nextInt(size) + 1;
			String randomNumberlatest= Integer.toString(randomNumber);
			randomNum=randomNumberlatest;
		}else {
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		String randomNumberlatest= Integer.toString(randomNumber);
		randomNum=randomNumberlatest;
		}
		return randomNum;
		
	}

	@Step("...get name in table...")
	public String getNameInTable() throws InterruptedException {
		Thread.sleep(5000);
		System.out.println("randomNum for name="+randomNum);
		String name=driver.findElement(By.xpath("//table[@id='datatable']//tr["+randomNum+"]/td[2]")).getText();
		return name;
	}
	@Step("...get status in table...")
	public String getStatusInTable() throws InterruptedException {
		Thread.sleep(5000);
		System.out.println("randomNum for status="+randomNum);
		String status=driver.findElement(By.xpath("//table[@id='datatable']//tr["+randomNum+"]/td[8]")).getText();
		return status;
	}
	@Step("...get date in table...")
	public String getDateInTable() throws InterruptedException, ParseException {
		Thread.sleep(5000);
		System.out.println("randomNum for date="+randomNum);
		String date=driver.findElement(By.xpath("//table[@id='datatable']//tr["+randomNum+"]/td[5]")).getText();
		System.out.println("date= "+date);
		Date date1=new SimpleDateFormat("yyyy-MM-dd").parse(date);
//		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-mm-dd");
//		Date date1 = simpleDateFormat.parse("yyyy-mm-dd");
		System.out.println(date1);
		DateFormat dateFormat = new SimpleDateFormat("MMM-yyyy");
		String date2=dateFormat.format(date1);
		
		return date2;
	}


}

package vibho.qa.vibhohcm.pages;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsJobStatusPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators


	private By companyId=By.className("selection");
	private By jobSelection=By.xpath("(//span[@class='selection'])[2]");
	private By selectStatus=By.xpath("(//span[@class='selection'])[3]");
	private By selectAllStatus=By.xpath("//li[text()='All']");
	private By companyList=By.xpath("//ul[@class='select2-results__options']/li");
	private By submit=By.xpath("(//button[text()='Submit'])[2]");
	private By tableInfo=By.id("datatable_info");



	//2. Create a page constructor
	public AdminReportsJobStatusPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}



	@Step("....click on select company....")
	public void clickOnSelectCompany() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(companyId);
	}

	@Step("...get the list of companyies and select company...")
	public void getTheListandSelectCompany() throws InterruptedException {
		Thread.sleep(3000);
		int size=eleUtil.getTotalElementsCount(companyList);//(//ul[@class='select2-results__options']/li)[3]
		System.out.println("size="+size);
		Random random=new Random();
		int randomNum=random.nextInt(size)+1;
		if(randomNum==0) randomNum=randomNum+3;
		if(randomNum==1) randomNum=randomNum+2;
		if(randomNum==2) randomNum=randomNum+1;
		String randomeNumLetest=Integer.toString(randomNum);
		System.out.println("randomeNumLetest="+randomeNumLetest);
		driver.findElement(By.xpath("(//ul[@class='select2-results__options']/li)["+randomeNumLetest+"]")).click();
		//driver.findElement(By.xpath("(//ul[@class='select2-results__options']/li)["+randomeNumLetest+"]")).click();
	}

	@Step("....click on select job....")
	public void clickOnSelectJob() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(jobSelection);
	}
	@Step("..get the jon name text....")
	public String getJobName() throws InterruptedException {
		Thread.sleep(3000);
		String jobName=eleUtil.doElementGetText(jobSelection);
		System.out.println("Jobname="+jobName);
		return jobName;
	}

	@Step("....click on select job....")
	public void clickOnSelectJobStatus() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(selectStatus);
	}
	@Step("....click on select job....")
	public void clickOnSelectJobAllStatus() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(selectAllStatus);
	}
	@Step("... click on submit...")
	public void clickOnSubmit() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(submit);
		Thread.sleep(3000);
	}
	@Step("..get the text....")
	public String getCompanyName() {
		String companyName=eleUtil.doElementGetText(companyId);
		System.out.println("companyName="+companyName);
		return companyName;
	}
	@Step("..get table info ....")
	public String getTableInfo() {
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
	public String getRandomNum() {
		int size=Integer.valueOf(getTableInfo());
		if(size>0) {
			Random random = new Random();
			int randomNumber = random.nextInt(size) + 1;
			String randomNumberlatest= Integer.toString(randomNumber);
			return randomNumberlatest;
			
		}
		else {
			return null;
		}
	}
	
	@Step("...get name in table...")
	public String getNameInTable() {
		String name=driver.findElement(By.xpath("//table[@id='datatable']//tr["+getRandomNum()+"]/td[2]")).getText();
		return name;
	}
	@Step("...get status in table...")
	public String getStatusInTable() {
		String status=driver.findElement(By.xpath("//table[@id='datatable']//tr["+getRandomNum()+"]/td[6]")).getText();
		return status;
	}
}

package vibho.qa.vibhohcm.pages;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsCompanyPage {
	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line
	//private AdminAttendancePage adminAttandancePage;
	
	private By companyId=By.className("selection");
	private By companyList=By.xpath("//ul[@class='select2-results__options']/li");
	private By submit=By.xpath("(//button[text()='Submit'])[2]");
	private By tableInfo=By.id("datatable_info");
	
	
	//2. Create a page constructor
		public AdminReportsCompanyPage(WebDriver driver) {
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
		
		@Step("... click on submit...")
		public void clickOnSubmit() {
			eleUtil.doClick(submit);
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
}

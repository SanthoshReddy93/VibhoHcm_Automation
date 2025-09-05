package vibho.qa.vibhohcm.pages;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminClaimsPage {

	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line

	//1. Private By Locators
	//private By logoutLink = By.partialLinkText("Logout");
	private By selectMenu = By.id("month");
	private By selectYear=By.xpath("//table[@class='dp_yearpicker dp_body']//tr[3]/td[2]");
	private By selectMonth=By.xpath("//table[@class='dp_monthpicker dp_body']//tr[3]/td[1]");
	private By month=By.id("month");
	private By clickEmployee=By.id("select2-emp_id-container");
	private By searchEmployee=By.xpath("(//input[@type='search'])[1]");
	private By submitButton=By.xpath("//button[text()='Submit']");
	private By selectAction=By.xpath("//table[@id='datatable']//tr[1]/td[10]");
	private By empNameloc=By.id("emp_id");
	private By clickonApprove=By.xpath("(//div[@class='dataTables_scrollBody']/descendant::button)[1]");
	private By clickonReject=By.xpath("//table[@id='datatable']//tr[1]/td[10]/button[2]");//By.xpath("//div[@class='dataTables_scrollBody']/descendant::button[2]");
	private By clickOnYesButton=By.xpath("//div[@class='swal2-actions']/button[contains(text(),'Yes')]");
	private By msg=By.id("swal2-content");
	private By approvedAndRejectcomments=By.id("accepted_rejected_comments");
	private By saveApproved=By.xpath("//button[contains(text(),'Save')]");
	private By clickOnOkAfterSave=By.xpath("//button[text()='OK']");
	private By clickOnApprovedTab=By.xpath("//ul[@id='myTab']/li/a[@rel='Approved']");
	private By clikcOnPay=By.xpath("//table[@id='datatable2']//tr[1]/td[7]");
	private By clickOnRejectTab=By.xpath("//ul[@id='myTab']/li/a[@rel='Rejected']");
	private By clickOnPaidTab=By.xpath("//ul[@id='myTab']/li/a[@rel='Paid']");
	private By clikcOnClear=By.xpath("//i[@class='fas fa-times mr-2']");//className("hcm-btn hcm-btn-danger waves-effect waves-light mr-2");
	private String employeName=null;
	private By clickOnCancelledTab=By.xpath("//ul[@id='myTab']/li/a[@rel='Cancelled']");
	private By clickPay=By.xpath("(//button[@type='submit'])[2]");
	//2. Create a page constructor
	public AdminClaimsPage(WebDriver driver) {  
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//3. Create a page actions
	@Step("..... based on month select all employee......")
	public void selectMonth() {
		//eleUtil.doClick(clikcOnClear);
		eleUtil.waitForElementPresence(this.selectMenu, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.doClick(selectYear);
		eleUtil.doClick(selectMonth); 
	}
	@Step("....select month....")
	public void selectDate1(String date) {
		eleUtil.selectZebraCalenderDate(month, date);
	} 

	@Step("... click on submit button....")
	public void clickOnSubmitButton() {
		eleUtil.doClick(submitButton);
	}
	@Step("... click on cancelled tab button....")
	public void clickOnCancelledTab() {
		eleUtil.doClick(clickOnCancelledTab);
	}
	@Step("... click on employee tab button....")
	public void clickOnEmployeeTab() {
		eleUtil.doClick(clickEmployee);
	}
	@Step("... search employee and select employee")
	public void searchANdSelectEmployee(String employee) {
		eleUtil.doSendKeys(By.xpath("(//input[@type='search'])[6]"), employee);
		WebElement empl=driver.findElement(By.xpath("(//input[@type='search'])[6]"));
		empl.sendKeys(Keys.ENTER);
	}
	@Step("...select employee....")
	public void selectEmployee(String employee) {
		WebElement dropdownElement = driver.findElement(By.id("emp_id"));
		Select select = new Select(dropdownElement);       
		List<WebElement> options = select.getOptions();
		for (WebElement option : options) {
			if (option.getText().contains(employee)) {
				option.click();  
				System.out.println("Selected: " + option.getText());
				break;  
			}
		}



	}
	@Step("...clear all method")
	public void ClickOnclearAll() {
		eleUtil.doClick(clikcOnClear);
	}
	@Step("... in pending action store data beforeclick on approve ....")
	public String dragTheData() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		String employeName=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[2]")).getText();
		System.out.println("employeNmae="+employeName);
		return employeName;		
	}

	@Step("... in pending action  select data and click on approve ....")
	public void clickOnApprove() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		int r=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
		int c=driver.findElements(By.xpath("//table[@id='datatable']//tr/td")).size();
		System.out.println("no of rows="+r);
		if(r>0) {
			System.out.println("no of rows="+r);
			employeName=dragTheData();
			driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
			//eleUtil.doClick(selectAction);
			eleUtil.scrollToViewElement(clickonApprove);
			eleUtil.waitForElementPresence(clickonApprove, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
			//eleUtil.doActionsClick(msg);

		}
	}
	@Step("... click on approve button....")
	public void clickOnApproveButton() {
		eleUtil.doClick(clickonApprove);
	}
	@Step("... click on pay....")
	public void clickOnPayButton() {
		eleUtil.doClick(clickPay);
	}
	@Step("... if pending action is there select data and click on Reject ....")
	public void clickOnReject() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		int r=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
		int c=driver.findElements(By.xpath("//table[@id='datatable']//tr/td")).size();
		System.out.println("no of rows="+r);
		if(r>0) {
			System.out.println("no of rows="+r);
			employeName=dragTheData();
			driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
			//eleUtil.doClick(selectAction);
			//eleUtil.doClick(clickonReject);
			eleUtil.scrollToViewElement(clickonReject);
			eleUtil.waitForElementPresence(clickonReject, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
			//eleUtil.doActionsClick(msg);
		}
	}

	@Step("... click on yes button...")
	public void ClickOnYesButton() throws Exception {
		System.out.println("msg");
		Thread.sleep(5000);
		System.out.println(driver.findElement(By.id("accepted_rejected_comments")).getText());
		eleUtil.doClick(clickOnYesButton);
		System.out.println("msg");
	}
	@Step("...enter a approved comments...")
	public void enterApprovedComments() {
		//		eleUtil.waitForElementPresence(this.approvedcomments, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		//		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doSendKeys(approvedAndRejectcomments, "approved your claims");
	}
	@Step("...enter a rejeted comments...")
	public void enterRejectedComments() {
		//		eleUtil.waitForElementPresence(this.approvedcomments, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		//		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doSendKeys(approvedAndRejectcomments, "Rejected your claims");
	}
	@Step("...click a save  after approved or Rejected comments...")
	public void clickOnSaveAfterApprovedOrRejected() {
		eleUtil.doClick(saveApproved);
	}
	@Step("...click a ok after save and  after approved comments...")
	public boolean clickOnOkSaveAfterApprovedOrRejected() { 
		eleUtil.waitForElementVisible(clickOnOkAfterSave, AppConstants.DEFAULT_LONG_TIME_OUT );
		try{
			eleUtil.doClick(clickOnOkAfterSave);
			return true;
		}
		catch(NoSuchElementException e) {
			System.out.println(" ok button is not available");
			return false;
		}
	}

	@Step("...after approve go to approved tab...")
	public void gotoApprovedTab() {
		eleUtil.selectDropDownByVisibleText(empNameloc,employeName);
		clickOnSubmitButton();
		//selectMonth();
		eleUtil.doClick(clickOnApprovedTab);
		int r=driver.findElements(By.xpath("//table[@id='datatable2']//tr")).size();
		System.out.println("no.of.row in approved tab =  "+r);
		if(r>0) {
			for(int i=1;i<=r;i++) {
				String approveEmpName=driver.findElement(By.xpath("//table[@id='datatable2']//tr["+i+"]/td[2]")).getText();
				approveEmpName=approveEmpName.replace(" ", "");
				employeName=employeName.replace(" ", "");
				System.out.println("approved tab empname="+approveEmpName);
				System.out.println("pending to approved empname="+employeName);
				if(employeName.equalsIgnoreCase(approveEmpName)) {
					eleUtil.doClick(clikcOnPay); break;
				}else {
					System.out.println("There is no approved employee");
				}
			}
		}

	}
	@Step("... click on approve tab....")
	public void clickOnApproveTab() {
		eleUtil.doClick(clickOnApprovedTab);
	}

	@Step("...after pay goto pay and check the data...")
	public boolean gotoPayTab() throws Exception {
		Thread.sleep(6000);
		eleUtil.doClick(clickOnPaidTab);
		Thread.sleep(5000);
		int r=driver.findElements(By.xpath("//table[@id='datatable2']//tr")).size();
		System.out.println("no.of.row in pay tab =  "+r);
		if(r>0) {
			for(int i=1;i<=r;i++) {
				Thread.sleep(5000);
				String paidEmpName=driver.findElement(By.xpath("//table[@id='datatable3']//tr["+i+"]/td[2]")).getText();
				paidEmpName=paidEmpName.replace(" ", "");
				employeName=employeName.replace(" ", "");
				System.out.println("paid tab empname="+paidEmpName);
				System.out.println("peding to approved to pay empname="+employeName);
				if(employeName.equalsIgnoreCase(paidEmpName)) {
					return true;
				}else {
					System.out.println("There is no paid employee");
					return false;
				}
			}
		}
		return false;

	}
	@Step("... click on pay tab....")
	public void clickOnPayTab() {
		eleUtil.doClick(clickOnPaidTab);
	}
	@Step("..after rejected goto rejected tab...")
	public boolean gotoRejectTab() throws InterruptedException {
		eleUtil.selectDropDownByVisibleText(empNameloc,employeName);
		//selectMonth();
		clickOnSubmitButton();
		eleUtil.doClick(clickOnRejectTab);
		int r=driver.findElements(By.xpath("//table[@id='datatable2']//tr")).size();
		System.out.println("no.of.row in rejected tab =  "+r);
		if(r>0) {
			for(int i=1;i<=r;i++) {
				Thread.sleep(5000);
				String rejectedEmpName=driver.findElement(By.xpath("//table[@id='datatable4']//tr["+i+"]/td[2]")).getText();
				rejectedEmpName=rejectedEmpName.replace(" ", "");
				employeName=employeName.replace(" ", "");
				System.out.println("rejectedEmpName tab empname="+rejectedEmpName);
				System.out.println("pending to rejected empname="+employeName);
				if(employeName.equalsIgnoreCase(rejectedEmpName)) {
					return true;
				}else {
					System.out.println("There is no rejected employee");
					return false;
				}
			}
		}
		return false;
	}
	@Step("... click on reject tab....")
	public void clickRejectTab() {
		eleUtil.doClick(clickOnRejectTab);
	}
	@Step("...select zebra date....")
	public void selectDate(String date) {
		eleUtil.waitForElementPresence(this.selectMenu, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectZebraCalenderDate(selectMenu, date);

	}
	@Step("...select employee by visible text....")
	public void selectEmployeeVisible(String eName) {
		//eleUtil.waitForElementPresence(this.selectMenu, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectDropDownByVisibleText(empNameloc,eName);

	}
	@Step("...click on tab based on string ....")
	public void clickOnStatusBasedOnStatus(String status) throws InterruptedException {
		//eleUtil.selectDropDownByVisibleText(empNameloc,eName);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//ul[@id='myTab']/li/a[@rel='"+status+"']")).click();

	}
	@Step("...get employee name depending on status....")
	public String getemployeeName(String status,String name) throws InterruptedException {
		Thread.sleep(5000);
		String empName=driver.findElement(By.xpath("//div[@id='"+status+"']//td[contains(text(),'"+name+"')]")).getText();
		return empName;
	}
	/*
	@Step("... checking employee claim amount displayed or not ...")
	public boolean isClaimAmountDisplayedOrNot3(String employeeClaimAmount) {
	    List<WebElement> rows = driver.findElements(By.xpath("//table[@id='datatable5']//tr"));
	    int rowCount = rows.size();
	    System.out.println("Number of rows in the cancelled tab = " + rowCount);

	    if (rowCount > 0) {
	        for (int i = 1; i <= rowCount; i++) {
	            String employeeClaimAmountFromTable = driver.findElement(By.xpath("//table[@id='datatable5']//tr[" + i + "]/td[7]")).getText().trim();
	            System.out.println("Cancelled Employee Amount: " + employeeClaimAmount);

	            if (employeeClaimAmountFromTable.equalsIgnoreCase(employeeClaimAmount.trim())) {
	                return true; // Found a match
	            }
	        }
	    }

	    System.out.println("There is no matching cancelled employee claim amount.");
	    return false; // No match found
	}*/

	//   paid tab

	@Step("Checking if employee claim amount is displayed or not")
    public boolean isClaimAmountDisplayedOrNot(String employeeClaimAmount) {
        try {
            List<WebElement> claimAmountElements = driver.findElements(By.xpath("//table[@id='datatable3']//tr/td[7]"));
            
            for (WebElement element : claimAmountElements) {
                String extractedAmount = element.getText().trim().replaceAll("[^0-9]", "");
                System.out.println("Extracted claim amount: " + extractedAmount);
                
                if (extractedAmount.equals(employeeClaimAmount.trim())) {
                    System.out.println("Matching claim amount found: " + employeeClaimAmount);
                    return true;
                }
            }
            
            System.out.println("No matching paid employee claim amount found.");
            return false;
        } catch (Exception e) {
            System.out.println("Error while checking claim amount: " + e.getMessage());
            return false;
        }
    }

	

	// rejected tab 


	@Step("Checking if employee claim amount is displayed or not")
    public boolean isClaimAmountDisplayedOrNot2(String employeeClaimAmount) {
        try {
            List<WebElement> claimAmountElements = driver.findElements(By.xpath("//table[@id='datatable4']//tr/td[7]"));
            
            for (WebElement element : claimAmountElements) {
                String extractedAmount = element.getText().trim().replaceAll("[^0-9]", "");
                System.out.println("Extracted claim amount: " + extractedAmount);
                
                if (extractedAmount.equals(employeeClaimAmount.trim())) {
                    System.out.println("Matching claim amount found: " + employeeClaimAmount);
                    return true;
                }
            }
            
            System.out.println("No matching Rejected employee claim amount found.");
            return false;
        } catch (Exception e) {
            System.out.println("Error while checking claim amount: " + e.getMessage());
            return false;
        }
    }

	
	// cancel tab
	
		@Step("Checking if employee claim amount is displayed or not")
	    public boolean isClaimAmountDisplayedOrNot3(String employeeClaimAmount) {
	        try {
	            List<WebElement> claimAmountElements = driver.findElements(By.xpath("//table[@id='datatable5']//tr/td[7]"));
	            
	            for (WebElement element : claimAmountElements) {
	                String extractedAmount = element.getText().trim().replaceAll("[^0-9]", "");
	                System.out.println("Extracted claim amount: " + extractedAmount);
	                
	                if (extractedAmount.equals(employeeClaimAmount.trim())) {
	                    System.out.println("Matching claim amount found: " + employeeClaimAmount);
	                    return true;
	                }
	            }
	            
	            System.out.println("No matching cancelled employee claim amount found.");
	            return false;
	        } catch (Exception e) {
	            System.out.println("Error while checking claim amount: " + e.getMessage());
	            return false;
	        }
	    }

	}







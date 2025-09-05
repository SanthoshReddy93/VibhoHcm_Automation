package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminAttendancePageTest extends BaseTest {
	
	String empName="Ajay D (DEV04)";
	LocalDate date = LocalDate.now(); 
	private String TodayDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	String startDate="11-Jul-2024";
	String endDate="11-Jul-2024";

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminAttendancePage = adminHomePage.clickOnAttendanceTab();
	}

	@Test(priority = 1)
	public void isTableDataDipalyingTest() {
		Assert.assertTrue(adminAttendancePage.isTableDataDispaying());
	}


	@Test(priority = 2)
	public void isEmployeeDisplayedAfterRandomSelectionTest() {
		Assert.assertTrue(adminAttendancePage.isEmployeeDispalyedAfterRandomSelection());

	}
//	@Test(priority = 4)
//	public void isEmployeeDisplayedAfterVisibleSelectionTest() {
//		Assert.assertTrue(adminAttendancePage.isEmployeeDisplayedAfterVisibleSelection(empName,startDate,endDate));
//
//	}
	@Test(priority = 3)
	public void checkEmployeeStatusAfterDisplayedTest() {
		Assert.assertTrue(adminAttendancePage.checkEmployeeStatusAfterDisplayed());

	}

	@Test(priority = 5)
	public void isSelectingDatesAttendanceDisplayTest() {
		Assert.assertTrue(adminAttendancePage.isSelectingDatesAttendanceDisplay(TodayDate,TodayDate));
	}
//	@Test(priority = 6)
//	public void isEmployeeNotDisplayedOnPresntIfNotPresentTest() {
//		Assert.assertTrue(adminAttendancePage.isEmployeeNotDisplayedOnPresntIfNotPresent(empName,startDate,endDate));
//	}


	//	@Test
	//	public void clickOnNoAttendanceTabTest() {
	//		adminAttendancePage.clickOnRegularzionTab();
	//	}

}

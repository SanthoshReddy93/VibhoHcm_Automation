package vibho.qa.vibhohcm.testutils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TestUtil {
	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
	public static String generateRandomText(int length) {
		Random random = new Random();
		StringBuilder randomText = new StringBuilder(length);

		for (int i = 0; i < length; i++) {
			int index = random.nextInt(CHARACTERS.length());
			randomText.append(CHARACTERS.charAt(index));
		}
		return randomText.toString();
	}
	public static String getRandomEmail() {
		String email="automation"+System.currentTimeMillis()+"@automation.com";
		return email;
	}

	public static String getRandomPhoneNumber() {
		Random random= new Random();
		String phoneNumber =""+System.currentTimeMillis();
		return phoneNumber;
	}

	private static final String NUMBERS = "0123456789";
	public static String generateRandomNumberAsString(int length) {
		Random random = new Random();
		StringBuilder randomText = new StringBuilder(length);

		for (int i = 0; i < length; i++) {
			int index = random.nextInt(NUMBERS.length());
			randomText.append(NUMBERS.charAt(index));
		}
		return randomText.toString();
	}
	public static final String generateRandomNameforTemplates() {
		String templatesName="Templates"+System.currentTimeMillis();
		return templatesName;
		
		
	}

	public static long generateRandomNumber(int length) {
		Random random = new Random();
		StringBuilder randomText = new StringBuilder(length);

		for (int i = 0; i < length; i++) {
			int index = random.nextInt(NUMBERS.length());
			randomText.append(NUMBERS.charAt(index));
		}

		// Convert the generated string to a long
		return Long.parseLong(randomText.toString());
	}

	public static String generateRandomNumberTill(int length) {
		Random random = new Random();
		int randomNumber = random.nextInt(length) + 1;
		return Integer.toString(randomNumber);
	}
	//calender dates
	public static LocalDate getRandomDateBetween(LocalDate startDate, LocalDate endDate) {
		long startEpochDay = startDate.toEpochDay();
		long endEpochDay = endDate.toEpochDay();
		long randomEpochDay = ThreadLocalRandom.current().nextLong(startEpochDay, endEpochDay + 1);
		return LocalDate.ofEpochDay(randomEpochDay);
	}

	public static String generateRandomPreviousCalendarDate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-MMM-yyyy");

		// Define the range for the random date generation
		LocalDate startDate = LocalDate.of(2023, 1, 1); // Start date
		LocalDate endDate = LocalDate.now(); // Current date

		// Generate a random date
		LocalDate randomDate = getRandomDateBetween(startDate, endDate);
		String formattedDate = randomDate.format(formatter);
		return formattedDate;

	}

	public static String generateRandomNextCalendarDate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-MMM-yyyy");

		// Define the range for the random date generation
		LocalDate startDate = LocalDate.now(); 
		LocalDate endDate = LocalDate.of(2026, 1, 1); 

		// Generate a random date
		LocalDate randomDate = getRandomDateBetween(startDate, endDate);
		String formattedDate = randomDate.format(formatter);
		return formattedDate;     
	}
	

	public static String generateCurrentDate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-MMM-yyyy");
		LocalDate currentDate = LocalDate.now();
		return currentDate.format(formatter);
	}
	public static String generateCurrentDateWithZeroInDate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
		LocalDate currentDate = LocalDate.now();
		return currentDate.format(formatter);
	}
	
	public static String generateCurrentYear() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy");
		LocalDate currentDate = LocalDate.now();
		return currentDate.format(formatter);
	}
	
	public static String generateCurrentMonth() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM");
		LocalDate currentDate = LocalDate.now();
		return currentDate.format(formatter);
	}
	
	public static String generateTemplateName(){
		String templatesName = "temp"+generateRandomText(5);
		return templatesName;
	}

	public static String gettingEmployeeCodeFromEmployeeName(String employeeName) {
		Pattern pattern = Pattern.compile("\\((.*?)\\)");
		Matcher matcher = pattern.matcher(employeeName);
		if (matcher.find()) {
			// Only call matcher.group(1) if a match is found
			return matcher.group(1);
		} else {
			// Handle the case where no match is found
			throw new IllegalStateException("No match found for employee code in: " + employeeName);
		}
	}
	
	//
//	public String getRandomPresentAddress() {
//		 String presentAddress="present"+generateRandomText(5);
//		return presentAddress;
//	}
	public static String getEmployeeDesignationRandomlyByIndexAndGetText() {
		String employeeDesignation=getEmployeeDesignationRandomlyByIndexAndGetText();
		return employeeDesignation;
	}
	public static String EmployeeEmploymentTypeRandomlyByIndexAndGetText() {
		String employmentType=EmployeeEmploymentTypeRandomlyByIndexAndGetText();
		return employmentType;
	}
	public static String selectLeadManagerRandomlyByIndexAndGetText() {
		String leadManager=selectLeadManagerRandomlyByIndexAndGetText();
		return leadManager;
	}
	public static String selectFinanceManagerRandomlyByIndexAndGetText() {
		String financeManager=selectFinanceManagerRandomlyByIndexAndGetText();
		return financeManager;
	}
	public static String enterQualification() {
		 String qualification=enterQualification();
		return qualification;
	}
	public static String enterInstitutionName() {
		 String institutionName=enterInstitutionName();
		return institutionName;
	}
	public static String enterSpecialisation() {
		String specialisation=enterSpecialisation();
		return specialisation;
	}
	
	
	
	public static String enterEmployeeBankIFSCCode() {
		String bankName=enterEmployeeBankName();
		return bankName;
	}
	public static String enterEmployeeBankName() {
		String accountNumber=enterEmployeeBankAccountNumber();
		return accountNumber;
	}
	public static String enterEmployeeBankAccountNumber() {
		String iFSCCode=enterEmployeeBankIFSCCode();
		return iFSCCode;
	}
	public static String selectIdentificationType() {
		String identificationType=selectIdentificationType();
		return identificationType;
	}
	public static String enterIdentificationNumber() {
		String identificationNumber=enterIdentificationNumber();
		return identificationNumber;
	}
	
   //



}

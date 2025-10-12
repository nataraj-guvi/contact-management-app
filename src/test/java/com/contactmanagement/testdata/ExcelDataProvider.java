package com.contactmanagement.testdata;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.aventstack.extentreports.Status;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ExcelDataProvider {
	public static final String TEST_DATA_FILE = "src/test/resources/testdata/TestData.xlsx";

	public static Object[][] getExcelData(Method method) {
		String testName = method.getName();
		String className = method.getDeclaringClass().getSimpleName();

		System.out.println(" Loading Excel data for: " + testName + " in class: " + className);

		Map<String, String> methodToSheetMap = createMethodToSheetMap();
		String sheetName = methodToSheetMap.getOrDefault(testName, testName);

		System.out.println(" Looking for sheet: " + sheetName);

		File excelFile = new File(TEST_DATA_FILE);
		if (!excelFile.exists()) {
			System.err.println(" Excel file not found at: " + excelFile.getAbsolutePath());
			return getFallbackData(testName);
		}

		try (FileInputStream fis = new FileInputStream(excelFile); Workbook workbook = new XSSFWorkbook(fis)) {

			Sheet sheet = workbook.getSheet(sheetName);
			if (sheet == null) {
				System.err.println(" Sheet '" + sheetName + "' not found. Available sheets:");
				for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
					System.err.println(" - " + workbook.getSheetName(i));
				}
				return getFallbackData(testName);
			}

			Object[][] data = readSheetData(sheet, testName);

			return data;

		} catch (Exception e) {
			System.err.println(" Error reading Excel file for test: " + testName);
			e.printStackTrace();
			return getFallbackData(testName);
		}
	}

	public static Object[][] readSheetData(Sheet sheet, String testName) {
		List<Object[]> data = new ArrayList<>();
		DataFormatter formatter = new DataFormatter();

		// Get header row
		Row headerRow = sheet.getRow(0);
		if (headerRow == null) {
			throw new RuntimeException("Header row not found in sheet");
		}

		System.out.println(" Reading data from sheet with " + (sheet.getLastRowNum()) + " rows");

		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			Row row = sheet.getRow(i);
			if (row != null && !isRowEmpty(row)) {
				List<Object> rowData = new ArrayList<>();

				for (int j = 0; j < headerRow.getLastCellNum(); j++) {
					Cell cell = row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
					String cellValue = formatter.formatCellValue(cell).trim();

					if (testName.equals("testSignupWithValidDetails")
							|| (testName.equals("testAddContactWithRequiredFields"))) {
						String uniqueId = UUID.randomUUID().toString().substring(0, 5);
						String lastName = "Raj" + uniqueId;
						String newEmail = "nataraj.guvi+test" + uniqueId + "@example.com";
						long timestamp = System.currentTimeMillis();
						String newPassword = "password" + uniqueId;
						String newphoneNumber = "987" + String.valueOf(timestamp).substring(6, 13);

						if (j == 1) {
							cellValue = lastName;
						}
						if (j == 2) {
							cellValue = newEmail;
						}

						if (j == 3) {
							cellValue = newPassword;
						}
						if (j == 5) {
							cellValue = newphoneNumber;
						}
					}
					rowData.add(cellValue.isEmpty() ? "" : cellValue);
				}

				System.out.println("Row " + i + ": " + rowData);
				data.add(rowData.toArray());
			}
		}

		if (data.isEmpty()) {
			throw new RuntimeException("No test data found in sheet for test: " + testName);
		}

		return data.toArray(new Object[0][]);
	}

	private static boolean isRowEmpty(Row row) {
		if (row == null)
			return true;

		for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
			Cell cell = row.getCell(cellNum);
			if (cell != null && cell.getCellType() != CellType.BLANK) {
				String cellValue = new DataFormatter().formatCellValue(cell).trim();
				if (!cellValue.isEmpty()) {
					return false;
				}
			}
		}
		return true;
	}

	private static Map<String, String> createMethodToSheetMap() {
		Map<String, String> map = new HashMap<>();

		// Login Test
		map.put("testValidLogin", "ValidLogin");
		map.put("testInvalidPassword", "InvalidPassword");
		map.put("testEmptyFields", "EmptyFields");
		map.put("testInvalidEmailFormat", "InvalidEmail");
		map.put("testPasswordFieldMasksInput", "PasswordMasking");

		// Signup Test
		map.put("testSignupWithValidDetails", "Signup");
		map.put("testWithAlreadyRegisteredEmail", "AlreadyRegisteredEmail");
		map.put("testWithBlankFields", "BlankFields");
		map.put("testWithInvalidEmailFormat", "SignupInvalidEmailFormat");
		map.put("testPhoneFieldNumericValidation", "PhoneValidation");
		map.put("testAddDuplicateContact", "DuplicateContact");

		// addcontact
		map.put("testAddContactWithRequiredFields", "AddContactData");
		map.put("testAddContactWithMissingRequiredFields", "InvalidContactData");
		map.put("testPhoneFieldNumericValidation", "PhoneNumberValidation");
		map.put("testAddDuplicateContact", "DuplicateContact");

		return map;
	}

	public void saveGeneratedDataToExcel(String firstName, String lastName, String email, String password) {

		String filePath = "src/test/resources/testdata/Data.xlsx";
		try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fis)) {
			Sheet sheet = workbook.getSheet("GeneratedUsers");
			if (sheet == null) {

				sheet = workbook.createSheet("GeneratedUsers");

				Row headerRow = sheet.createRow(0);
				headerRow.createCell(0).setCellValue("FirstName");
				headerRow.createCell(1).setCellValue("LastName");
				headerRow.createCell(2).setCellValue("Email");
				headerRow.createCell(3).setCellValue("Password");
				headerRow.createCell(4).setCellValue("Timestamp");
			}

			int lastRow = sheet.getLastRowNum();
			Row newRow = sheet.createRow(lastRow + 1);

			newRow.createCell(0).setCellValue(firstName);
			newRow.createCell(1).setCellValue(lastName);
			newRow.createCell(2).setCellValue(email);
			newRow.createCell(3).setCellValue(password);
			newRow.createCell(4).setCellValue(new java.util.Date().toString());

			FileOutputStream fos = new FileOutputStream(filePath);
			workbook.write(fos);
			workbook.close();
			fos.close();
			fis.close();

		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}

	private static Object[][] getFallbackData(String testName) {
		System.out.println(" Using fallback data for: " + testName);

		switch (testName) {
		case "testValidLogin":
			return new Object[][] { { "valid.email", "valid.password", "true" } };
		case "testInvalidPassword":
			return new Object[][] { { "valid.email", "wrong.password", "false" } };
		case "testInvalidEmailFormat":
			return new Object[][] { { "invalid.email", "valid.password", "false" } };
		case "testPasswordFieldMasksInput":
			return new Object[][] { { "valid.email", "valid.password", "true" } };
		default:
			return new Object[][] { { "default.email", "default.password", "false" } };
		}
	}
}
package com.contactmanagement.testdata;

import org.testng.annotations.DataProvider;
import java.lang.reflect.Method;


public class TestDataProvider extends ExcelDataProvider {
    
   //1.Login Data Provider 
    @DataProvider(name = "validLoginData")
    public static Object[][] getValidLoginData(Method method) {
        return ExcelDataProvider.getExcelData(method);
    }
    
    @DataProvider(name = "incorrectPasswordData")
    public static Object[][] getIncorrectPasswordData(Method method) {
        return ExcelDataProvider.getExcelData(method);
    }
    
    @DataProvider(name = "EmptyFields")
    public static Object[][] gettestEmptyFieldsData(Method method) {
        return ExcelDataProvider.getExcelData(method);
    }
    
    @DataProvider(name = "incorrectEmailData")
  public static Object[][] getIncorrectEmailData(Method method) {
  return ExcelDataProvider.getExcelData(method);
      }
    @DataProvider(name = "passwordFieldData")
    public static Object[][] getPasswordMaskingData(Method method) {
    	 return ExcelDataProvider.getExcelData(method);
        }

   
    //2.signup data provider
    @DataProvider(name = "signupdata")
    public static Object[][] getsignupdataData(Method method) {
        return getExcelData(method);
    }
    
    @DataProvider(name = "AlreadyRegisteredEmail")
    public static Object[][] getAlreadyRegisteredEmailData(Method method) {
        return getExcelData(method);
    }
    @DataProvider(name = "BlankFields")
    public static Object[][] getBlankFieldsData(Method method) {
        return getExcelData(method);
    }
    @DataProvider(name = "InvalidEmailFormat")
    public static Object[][] getInvalidEmailFormatData(Method method) {
        return getExcelData(method);
    }
    
    //2.Addcontact data provider
    @DataProvider(name = "AddContactData")
    public static Object[][] getValidContactData(Method method) {
        return getExcelData(method);
    }
    @DataProvider(name = "InvalidContactData")
    public static Object[][] getInvalidContactData(Method method) {
        return getExcelData(method);
    }
    @DataProvider(name = "PhoneNumberValidation")
    public static Object[][] getPhoneFieldsData(Method method) {
        return getExcelData(method);
    }
    @DataProvider(name = "duplicateContactData")
    public static Object[][] getduplicateContactDataData(Method method) {
        return getExcelData(method);
    }
    
}
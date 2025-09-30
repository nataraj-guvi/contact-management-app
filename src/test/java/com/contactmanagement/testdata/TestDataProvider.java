package com.contactmanagement.testdata;


import java.util.UUID;
import org.testng.annotations.DataProvider;


public class TestDataProvider {
	 private static String sharedEmail;
	 static {
		 String uniqueId = UUID.randomUUID().toString().substring(0, 8);//nataraj.guvi+test@gmail.com
	     sharedEmail = "nataraj.guvi+test" + uniqueId + "@gmail.com";
	 }
	 

	@DataProvider(name = "validLoginData")
	public static Object[][] getValidLoginData() {
		return new Object[][] { { "valid.email", "valid.password", true } };
	}

	@DataProvider(name = "incorrectPasswordData")
	public static Object[][] getIncorrectPasswordData() {
		return new Object[][] { { "valid.email", "wrong.password", false } };
	}

	@DataProvider(name = "incorrectEmailData")
	public static Object[][] getIncorrectEmailData() {
		return new Object[][] { { "invalid.email", "valid.password", false } };
	}

	@DataProvider(name = "passwordFieldData")
	public static Object[][] getpasswordFieldData() {
		return new Object[][] { { "valid.email", "valid.password", true } };
	}

	@DataProvider(name = "validSignUpData")
	public static Object[][] getValidSignUpData() {
		
			return new Object[][] { 
				{ "Tom", "Cruise", "tom.crusie@example.com", "Password1823" }
				};
	}

	
	 @DataProvider(name = "existingEmailData")
	    public static Object[][] provideExistingEmailData() {
	        return new Object[][] {
	            {"Tom", "Cruise", "tom.cruise@example.com", "Password1823"}
	        };
	    }
	    
	   
	    
	    @DataProvider(name = "passwordMismatchData")
	    public static Object[][] providePasswordMismatchData() {
	        return new Object[][] {
	            {"John", "Doe", "john.doe@example.com", "Password123", "DifferentPassword"},
	            {"Jane", "Smith", "jane.smith@test.com", "SecurePass456", "SecurePass123"}
	        };
	    }
	    
	    @DataProvider(name = "invalidEmailData")
	    public static Object[][] provideInvalidEmailData() {
	        return new Object[][] {
	            {"Tom", "Cruise", "name@name", "Password123"}};
	    }
	    
	    
	    //signuptest 
	@DataProvider(name = "validContactData")
	public static Object[][] getContactDataOnly() {
		
		return new Object[][] {
			{ "Tom", "Cruise", sharedEmail, "Password1823", "1999-08-15", "9234567890", "123 Main St",
				"Apt 4B", "New York", "NY", "10001", "USA" },
			
		
			};
	}
//signuptest 
	@DataProvider(name = "invalidContactData")
	public static Object[][] getContactData() {
		
		return new Object[][] { 
			{ "Tom", "Cruise", sharedEmail, "Password1823", "1999-08-15", "9234567890", "123 Main St",
					"Apt 4B", "New York", "NY", "10001", "USA" },
			{ "Tom", "Cruise","", "", "1999-08-15", "9234567890", "123 Main St",
						"Apt 4B", "New York", "NY", "10001", "USA" },
			{ "Tom", "Cruise","name@name", "", "1999-08-15", "9234567890", "123 Main St",
							"Apt 4B", "New York", "NY", "10001", "USA" }
//			{ "Tony", "Stark", addcontactmail, "Password1823", "1999-08-15", "9234567890", "123 Main St",
//								"Apt 4B", "New York", "NY", "10001", "USA" },
//			{ "", "",addcontactmail, "Password1823", "1999-08-15", "9234567890", "123 Main St",
//								"Apt 4B", "New York", "NY", "10001", "USA" },
//			{ "Tony", "Stark", addcontactmail, "Password1823", "1999-08-15", "abcdefg12", "123 Main St",
//									"Apt 4B", "New York", "NY", "10001", "USA" },
////			
			
		};
		}
	
	//addcontact
	 @DataProvider(name = "contactWithMissingRequiredFields")
	    public static Object[][] getContactWithMissingRequiredFields() {
		 
		 
	        String uniqueEmail = "test_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
	        return new Object[][] {
	            // Missing first name
	            { "", "Doe", "1990-01-01", uniqueEmail, "1234567890", 
	              "123 Main St", "", "New York", "NY", "10001", "USA" },
	            // Missing last name  
	            { "John", "", "1990-01-01", uniqueEmail, "1234567890",
	              "123 Main St", "", "New York", "NY", "10001", "USA" },
	            // Missing both first and last name
	            { "", "", "1990-01-01", uniqueEmail, "1234567890",
	              "123 Main St", "", "New York", "NY", "10001", "USA" }
	        };
	    }
	 
	  @DataProvider(name = "contactWithInvalidPhone")
	    public static Object[][] getContactWithInvalidPhone() {
	        String uniqueEmail = "test_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
	        return new Object[][] {
	            // Alphabetic characters
	            { "John", "Doe", "1990-01-01", uniqueEmail, "abc-def-ghij",
	              "123 Main St", "", "New York", "NY", "10001", "USA" },
	            // Special characters
	            { "John", "Doe", "1990-01-01", uniqueEmail, "123-456-789!",
	              "123 Main St", "", "New York", "NY", "10001", "USA" },
	            // Too short
	            { "John", "Doe", "1990-01-01", uniqueEmail, "123",
	              "123 Main St", "", "New York", "NY", "10001", "USA" },
	            // Too long
	            { "John", "Doe", "1990-01-01", uniqueEmail, "123456789012345678901",
	              "123 Main St", "", "New York", "NY", "10001", "USA" }
	        };}
	  @DataProvider(name = "duplicateContactData")
	    public static Object[][] getDuplicateContactData() {
	        String uniqueEmail = "duplicate_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
	        return new Object[][] {
	            { "Duplicate", "User", "1990-01-01", uniqueEmail, "555-123-4567",
	              "123 Main St", "Apt 1", "New York", "NY", "10001", "USA" }
	        };
	    }
	   @DataProvider(name = "validContactForFormReset")
	    public static Object[][] getValidContactForFormReset() {
	        String uniqueEmail = "nataraj_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
	        return new Object[][] {
	            { "Nat", "Raj", "1999-08-15", uniqueEmail, "555-987-6543",
	              "456 Oak Ave", "", "Los Angeles", "CA", "90210", "USA" }
	        };
	    }
	 
}


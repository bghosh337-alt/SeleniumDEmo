package Testngprogramme;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsonMethod {
	 @Test
	    public void createAccount() {
	        Reporter.log("Account is created successfully", true);
	    }

	    @Test(dependsOnMethods = "createAccount")
	    public void updateAccount() {
	        Reporter.log("Account is updated successfully", true);
	    }

	    @Test
	    public void deleteAccount() {
	        Reporter.log("Account is deleted successfully", true);
	    }
}

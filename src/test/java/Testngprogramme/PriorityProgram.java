package Testngprogramme;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class PriorityProgram {
	  @Test(priority = 1)
	    public void createAccount() {
	        Reporter.log("account is created successfully", true);
	    }

	    @Test(priority = 2)
	    public void updateAccount() {
	        Reporter.log("account is updated successfully", true);
	    }

	    @Test(priority = 3)
	    public void deleteAccount() {
	        Reporter.log("account is deleted successfully", true);
	    }

}

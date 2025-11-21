package Testngprogramme;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
	 @Test(enabled = false)
	    public void zepto() {
	        Reporter.log("hello zepto", true);
	    }

	    @Test
	    public void blinkit() {
	        Reporter.log("hello blinkit", true);
	    }

	    @Test
	    public void jiomart() {
	        Reporter.log("hello jiomart", true);
	    }

	    @Test
	    public void instamart() {
	        Reporter.log("hello instamart", true);
	    }
	
}

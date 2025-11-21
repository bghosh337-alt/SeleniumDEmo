package Testngprogramme;

import org.testng.annotations.Test;
import org.testng.Reporter;

public class Sample1 {

    @Test
    public void zepto() {
        Reporter.log("Hello Zepto", true);
    }

    @Test
    public void amazon() {
        Reporter.log("Hello Amazon", true);
    }

    @Test
    public void flipkart() {
        Reporter.log("Hello Flipkart", true);
    }

    @Test
    public void blinkit() {
        Reporter.log("Hello Blinkit", true);
    }

    @Test
    public void instamart() {
        Reporter.log("Hello Instamart", true);
    }
}

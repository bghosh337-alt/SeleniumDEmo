package campaign;

import org.testng.annotations.Test;
import org.testng.Reporter;

public class Sample1 {

    @Test(groups = "regression")
    public void zepto() {
        Reporter.log("Hello Zepto", true);
    }

    @Test(groups = "regression")
    public void amazon() {
        Reporter.log("Hello Amazon", true);
    }

    @Test(groups = "regression")
    public void flipkart() {
        Reporter.log("Hello Flipkart", true);
    }

    @Test(groups = "regression")
    public void blinkit() {
        Reporter.log("Hello Blinkit", true);
    }

    @Test(groups = "regression")
    public void instamart() {
        Reporter.log("Hello Instamart", true);
    }
}

package Testngprogramme;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderprogram {
	@Test(dataProvider = "logindetails")
    public void login(String un, String pwd) {
        WebDriver driver = new ChromeDriver();
        System.out.println(un + " === " + pwd);
        driver.quit(); // optional: closes the browser
    }

    @DataProvider
    public Object[][] logindetails() {

        Object[][] obj = new Object[3][2];

        obj[0][0] = "bhaskar";
        obj[0][1] = "b@123";

        obj[1][0] = "Asfiya";
        obj[1][1] = "A@123";

        obj[2][0] = "Rasbina";
        obj[2][1] = "R@123";

        return obj;
    }
}

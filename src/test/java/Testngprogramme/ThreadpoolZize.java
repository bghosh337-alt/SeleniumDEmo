package Testngprogramme;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;
@Test(invocationCount = 5)
public class ThreadpoolZize {
	 @Test(invocationCount = 10, threadPoolSize = 5)
	    public void Instagram() {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.instagram.com/");
	        String title = driver.getTitle();
	        Reporter.log(title, true);
	        driver.close();
	    }
}

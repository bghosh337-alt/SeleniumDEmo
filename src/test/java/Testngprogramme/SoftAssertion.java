package Testngprogramme;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	@Test
    public void sample() {

        String ExpectedResult = "insta";   // Wrong on purpose so you can see SoftAssert behavior

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/");

        String actualResult = driver.getTitle();
        System.out.println("Actual Title: " + actualResult);

        SoftAssert soft = new SoftAssert();
        soft.assertEquals(actualResult, ExpectedResult);

        System.out.println("Step 1 executed");  // This WILL execute even if assert fails

        soft.assertAll();   // Fails test at the end (collects all failures)

     
    }
}


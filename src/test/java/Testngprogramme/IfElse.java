package Testngprogramme;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class IfElse {
	 @Test
	    public void sample() {

	        String ExpectedResult = "Insta";

	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.instagram.com/");

	        String actualResult = driver.getTitle();
	        System.out.println( actualResult);

	        if (ExpectedResult.equals(actualResult)) {
	            System.out.println("testcase passed");
	        } else {
	            System.out.println("testcase failed");
	        }

	        driver.quit();
	    }
	}


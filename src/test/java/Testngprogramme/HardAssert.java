package Testngprogramme;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class HardAssert {

    @Test
    public void sample() {

        String ExpectedResult = "insta";  // Intentionally wrong, test will fail

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/");

        String actualResult = driver.getTitle();
        System.out.println("Actual title: " + actualResult);

        Assert.assertEquals(actualResult, ExpectedResult);
        System.out.println("step1");   // will not execute if assert fails

      
    }
}


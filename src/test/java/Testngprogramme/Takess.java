package Testngprogramme;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class Takess {
	@Test
    public void sample() throws IOException {

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.instagram.com/");

        // Create date and format it to avoid : or space in file name
        Date d=new Date();
        String newdate = d.toString().replace(" ", "").replace(":", "");
        System.out.println(newdate);

        // Taking screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File temp = ts.getScreenshotAs(OutputType.FILE);

        // Save screenshot into screenshot folder
        File perm = new File("./SCREENSHOT/insta_"+newdate+".png");
        FileHandler.copy(temp, perm);
       
        driver.close();
    }
}

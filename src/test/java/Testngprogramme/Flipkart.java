package Testngprogramme;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class Flipkart {
	@Test(dataProvider = "productdetails")
    public void instalogin(String product, String model) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.flipkart.com/");
	WebElement search = driver.findElement(By.name("q"));
	search.sendKeys(product);
	search.sendKeys(Keys.ENTER);
	
    System.out.println(model+" price :");		
	driver.quit();
	
	}
	
	@DataProvider
    public Object[][] productdetails() throws EncryptedDocumentException, IOException {
		 FileInputStream fis = new FileInputStream("./src\\test\\resources\\M38.xlsx");
	        Workbook wb = WorkbookFactory.create(fis);
	        Sheet sh = wb.getSheet("Sheet4");
	        int rowcount = sh.getLastRowNum();
	        
	        Object[][] obj = new Object[rowcount][2];

	        for (int i = 0; i < rowcount; i++) {
	            obj[i][0] = sh.getRow(i + 1).getCell(0).getStringCellValue();
	            obj[i][1] = sh.getRow(i + 1).getCell(1).getStringCellValue();
	           
	        }

	        return obj;
	        
	    }

}

	
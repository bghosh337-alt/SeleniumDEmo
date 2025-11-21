package Implementationofpropertyandexcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignWithStatus {

	
		public static void main(String[] args) throws IOException {
			// TODO Auto-generated method stub
			// Reading data from properties file
			FileInputStream fis = new FileInputStream("./src\\test\\resources\\cd.properties");
			Properties prop = new Properties();
			prop.load(fis);
			String BROWSER = prop.getProperty("browser");
			String URL = prop.getProperty("url");
			String USERNAME = prop.getProperty("username");
			String PASSWORD = prop.getProperty("password");
			FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\M38.xlsx");
			Workbook wb = WorkbookFactory.create(fis1);
			Sheet Sh = wb.getSheet("Sheet1");
			String CAMPAIGN_NAME = Sh.getRow(1).getCell(1).getStringCellValue();
			String TARGET_SIZE = Sh.getRow(1).getCell(2).getStringCellValue();
			 String STATUS=Sh.getRow(1).getCell(3).getStringCellValue();
			
			WebDriver driver = null;
			if (BROWSER.equals("edge")) {
				driver = new EdgeDriver();
			} else if (BROWSER.equals("chrome")) {
				ChromeOptions settings = new ChromeOptions();
				Map<String, Object> prefs = new HashMap<>();
				prefs.put("profile.password_manager_leak_detection", false);
				settings.setExperimentalOption("prefs", prefs);
				driver = new ChromeDriver(settings);
			} else if (BROWSER.equals("firefox")) {
				driver = new FirefoxDriver();
			}

			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(URL);
			driver.findElement(By.id("username")).sendKeys(USERNAME);
			driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
			driver.findElement(By.xpath("//button[text()='Sign In']")).click();
			driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
			driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGN_NAME);
			WebElement size = driver.findElement(By.name("targetSize"));
			size.clear();
			size.sendKeys(TARGET_SIZE);
			driver.findElement(By.name("campaignStatus")).sendKeys(STATUS);
			driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
			WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(toastmsg));
			String msg = toastmsg.getText();
			if (msg.contains(CAMPAIGN_NAME)) {
				System.out.println("campaign created");
			} else {
				System.out.println("campaign not created");
			}
			WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
			Actions act = new Actions(driver);
			act.moveToElement(icon).click().perform();
			driver.findElement(By.xpath("//div[text()='Logout ']")).click();
			driver.quit();
		}
}
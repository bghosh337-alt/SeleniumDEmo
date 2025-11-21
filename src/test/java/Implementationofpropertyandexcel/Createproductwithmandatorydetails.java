package Implementationofpropertyandexcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Createproductwithmandatorydetails {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\cd.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
		
		
		Random random = new Random();
		int randomCount = random.nextInt(1000);
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		/*driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");*/
		
		
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys("shoe" + randomCount);
		
		
		FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\M38.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet Sh = wb.getSheet("Sheet1");
		String PRODUCT = Sh.getRow(1).getCell(9).getStringCellValue();
		String QUANTITY = Sh.getRow(1).getCell(6).getStringCellValue();
		String PRICE = Sh.getRow(1).getCell(5).getStringCellValue();
		String VENDOR = Sh.getRow(1).getCell(8).getStringCellValue();
		
		
		WebElement dropdown1 = driver.findElement(By.name("productCategory"));
		Select sel = new Select(dropdown1);
		sel.selectByVisibleText(PRODUCT);
		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys(QUANTITY);
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys(PRICE);
		WebElement dropdown2 = driver.findElement(By.name("vendorId"));
		Select sel1 = new Select(dropdown2);
		sel1.selectByVisibleText(VENDOR);
		
		
		
		
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		if (msg.contains("shoe")) {
			System.out.println("product are created");
		} else {
			System.out.println("product not created");
		}
		WebElement icon = driver.findElement(By.xpath("//*[name()='svg' and @data-icon='user']"));
		Actions act = new Actions(driver);
		act.moveToElement(icon).click().perform();

		WebElement logout = driver.findElement(By.xpath("//div[@class='dropdown-item logout']"));
		act.moveToElement(logout).click().perform();
		driver.quit();
	}
}

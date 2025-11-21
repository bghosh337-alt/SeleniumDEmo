package ImplementationofUtility;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import pom.HomePage;
import pom.LoginPage;
import pom.ProductPage;

public class CreateProduct {
	public static void main(String[] args) throws IOException {
		PropertiesFileUtility plib = new PropertiesFileUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();
		WebDriverUtility wlib = new WebDriverUtility();
		
		
		// Reading data from properties file
		String BROWSER = plib.togetDataFromPropertiesfile("browser");
		String URL = plib.togetDataFromPropertiesfile("url");
		String USERNAME = plib.togetDataFromPropertiesfile("username");
		String PASSWORD = plib.togetDataFromPropertiesfile("password");
		
		
		// Reading data from Excel file
		String PRODUCT_NAME = elib.readDataFromExcelFile("Sheet1", 1, 7);
		String DROPDOWN1 = elib.readDataFromExcelFile("Sheet1", 1, 9);
		String QUANTITY = elib.readDataFromExcelFile("Sheet1", 1, 2);
		String PRICE = elib.readDataFromExcelFile("Sheet1", 1, 5);
		String DROPDOWN2 = elib.readDataFromExcelFile("Sheet1", 1, 8);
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

		wlib.toMaximise(driver);
		wlib.waitforPageToLoad(driver);
		driver.get(URL);
		
		// login
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLoginBtn().click();
		
		// product
		HomePage hp = new HomePage(driver);
		hp.getProduct().click();
		
		// enter all details
		ProductPage pp = new ProductPage(driver);
		pp.getAddproductbutton().click();
		
		pp.getProductName().sendKeys(PRODUCT_NAME + jlib.getRandomNumber());
		WebElement category=pp.getProductcategory();
		wlib.selectByVisibleText(DROPDOWN1, category);
		WebElement quantity = pp.getQuantity();
		quantity.clear();
		
		
		quantity.sendKeys(QUANTITY);
	WebElement price = pp.getPrice();
	price.clear();
		price.sendKeys(PRICE);
		
		WebElement vendor=pp.getVendorid();
	wlib.selectByVisibleText(DROPDOWN2, vendor);
	
		
		pp.getAddbutton().click();
		
		WebElement toastmsg = hp.getToastmsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		if (msg.contains(PRODUCT_NAME)) {
			System.out.println("product are created");
		} else {
			System.out.println("product not created");
		}
		WebElement icon = hp.getUserIcon();
		wlib.clickOnWebElement(driver, icon);
		hp.getLogout().click();
		driver.quit();
	}
}
package ImplementationofUtility;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import pom.HomePage;
import pom.LoginPage;
import pom.ProductPage;

public class Createproductwithmandatorydetails {

	public static void main(String[] args) throws IOException {

		WebDriverUtility wlib = new WebDriverUtility();
		JavaUtility jlib=new JavaUtility();
		ExcelUtility elib = new ExcelUtility();
		// Reading data from Excel file
				String PRODUCT_NAME = elib.readDataFromExcelFile("Sheet1", 1, 7);
				String DROPDOWN1 = elib.readDataFromExcelFile("Sheet1", 1, 9);
				String QUANTITY = elib.readDataFromExcelFile("Sheet1", 1, 2);
				String PRICE = elib.readDataFromExcelFile("Sheet1", 1, 5);
				String DROPDOWN2 = elib.readDataFromExcelFile("Sheet1", 1, 8);
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(settings);

		wlib.toMaximise(driver);
		wlib.waitforPageToLoad(driver);

		PropertiesFileUtility plib = new PropertiesFileUtility();

		String BROWSER = plib.togetDataFromPropertiesfile("browser");
		String URL = plib.togetDataFromPropertiesfile("url");
        String USERNAME = plib.togetDataFromPropertiesfile("username");
        String PASSWORD = plib.togetDataFromPropertiesfile("password");

		wlib.toMaximise(driver);
		wlib.waitforPageToLoad(driver);
		driver.get(URL);

		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLoginBtn().click();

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
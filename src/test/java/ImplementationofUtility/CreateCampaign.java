package ImplementationofUtility;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaign {
	public static void main(String[] args) throws IOException {
		PropertiesFileUtility plib = new PropertiesFileUtility();
		ExcelUtility elib = new ExcelUtility();
		WebDriverUtility wlib = new WebDriverUtility();
		JavaUtility jlib=new JavaUtility();
		
		// Reading data from properties file
		String BROWSER = plib.togetDataFromPropertiesfile("browser");
		String URL = plib.togetDataFromPropertiesfile("url");
		String USERNAME = plib.togetDataFromPropertiesfile("username");
		String PASSWORD = plib.togetDataFromPropertiesfile("password");
		// reading data from excel
		String CAMPAIGN_NAME = elib.readDataFromExcelFile("Sheet1", 1, 10);
		String TARGET_SIZE = elib.readDataFromExcelFile("Sheet1", 1, 2);
		String STATUS = elib.readDataFromExcelFile("Sheet1", 1, 3);
		
		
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
		// create campaign
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaign().click();
		
		// enter mandatory details
		CreateCampaignPage cmp = new CreateCampaignPage(driver);
		cmp.getCampaignname().sendKeys(CAMPAIGN_NAME);
		cmp.getCampaignstatus().sendKeys(STATUS);
		cmp.getTargetSizeTf().clear();
		cmp.getTargetSizeTf().sendKeys(TARGET_SIZE);
		cmp.getExpectedClosedate().sendKeys(jlib.getExpectedDate());
		
		cmp.getCreateCampaignSubmitBtn().click();
		
		// validation
		WebElement toastmsg = hp.getToastmsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		if (msg.contains(CAMPAIGN_NAME)) {
			System.out.println("campaign created");
		} else {
			System.out.println("campaign not created");
		}
		
		// logout
		WebElement icon = hp.getUserIcon();
		wlib.clickOnWebElement(driver, icon);
		hp.getLogout().click();
		driver.quit();
	}
}

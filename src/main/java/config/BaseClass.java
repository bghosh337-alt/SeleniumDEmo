package config;
import org.testng.annotations.AfterClass;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass {
	public WebDriver driver = null;
	public static WebDriver sdriver=null;
	
	public PropertiesFileUtility plib = new PropertiesFileUtility();
	public ExcelUtility elib = new ExcelUtility();
	public WebDriverUtility wlib = new WebDriverUtility();
	public JavaUtility jlib=new JavaUtility();

    @BeforeSuite(groups= {"smoke","regression"})
    public void beforesuite() {
        Reporter.log("establish of database connectivity", true);
    }

    @AfterSuite(groups= {"smoke","regression"})
    public void aftersuite() {
        Reporter.log("closing of database connectivity", true);
    }

    @BeforeTest(groups= {"smoke","regression"})
    public void beforetest() {
        Reporter.log("used for parallel test", true);
    }

    @AfterTest(groups= {"smoke","regression"})
    public void aftertest() {
        Reporter.log("used for parallel test", true);
    }
    
   //@Parameters("BROWSER")
    @BeforeClass(groups= {"smoke","regression"})
    public void beforeclass() throws IOException {
     String BROWSER = plib.togetDataFromPropertiesfile("browser");
    	//String BROWSER = System.getProperty("browser");
       //String BROWSER=browser;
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
		 sdriver = driver;
		wlib.toMaximise(driver);
		wlib.waitforPageToLoad(driver);
    }
        		

       

    @AfterClass(groups= {"smoke","regression"})
    public void afterclass() {
        driver.close();
    }
    @BeforeMethod(groups= {"smoke","regression"})
    public void beforemethod() throws IOException {
        String URL = plib.togetDataFromPropertiesfile("url");
        		
        String USERNAME = plib.togetDataFromPropertiesfile("username");
        String PASSWORD = plib.togetDataFromPropertiesfile("password");
        driver.get(URL);

        // login
        LoginPage lp = new LoginPage(driver);
        lp.getUN().sendKeys(USERNAME);
        lp.getPWD().sendKeys(PASSWORD);
        lp.getLoginBtn().click();
    }

    @AfterMethod(groups= {"smoke","regression"})
    public void aftermethod() {
        
    	
    	HomePage hp=new HomePage(driver);
    	WebElement icon=hp.getUserIcon();
    	wlib.clickOnWebElement(driver, icon);
    	hp.getLogout().click();
    }

}


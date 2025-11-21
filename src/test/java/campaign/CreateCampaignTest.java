package campaign;

import org.testng.annotations.Test;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import config.BaseClass;
import pom.CreateCampaignPage;
import pom.HomePage;
@Listeners(Listener.ListenerImplementation.class)

public class CreateCampaignTest extends BaseClass {

	@Test(groups = "smoke")
	public void CreateCampaignWithMandatoryDetailsTest() throws EncryptedDocumentException, IOException {
		
		String CAMPAIGN_NAME = elib.readDataFromExcelFile("Sheet1", 1, 10);
		String TARGET_SIZE = elib.readDataFromExcelFile("Sheet1", 1, 2);
		String STATUS = elib.readDataFromExcelFile("Sheet1", 1, 3);
	
		String cn=CAMPAIGN_NAME+jlib.randomAlphabet();
		
		
		
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaign().click();
		
		// enter mandatory details
		CreateCampaignPage cmp = new CreateCampaignPage(driver);
		cmp.getCampaignname().sendKeys(cn);
		cmp.getCampaignstatus().sendKeys(STATUS);
		cmp.getTargetSizeTf().clear();
		cmp.getTargetSizeTf().sendKeys(TARGET_SIZE);
		cmp.getExpectedClosedate().sendKeys(jlib.getExpectedDate());
		
		cmp.getCreateCampaignSubmitBtn().click();
		
		// validation
		WebElement toastmsg = hp.getToastmsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		
		//Assert.assertEquals(msg,"Campaign " +cn+" Successfully Added");
		
		Assert.assertEquals(msg,"Campaign " +cn+ " Successfully Added");
		
    }
	 @Test(groups = "smoke")
    public void CreateCampaignWithStatusTest() throws IOException, InterruptedException {
    	
    	
		// Reading data from properties file
		String BROWSER = plib.togetDataFromPropertiesfile("browser");
		String URL = plib.togetDataFromPropertiesfile("url");
		String USERNAME = plib.togetDataFromPropertiesfile("username");
		String PASSWORD = plib.togetDataFromPropertiesfile("password");
		// reading data from excel

		String CAMPAIGN_NAME = elib.readDataFromExcelFile("Sheet1", 1, 10);
		String TARGET_SIZE = elib.readDataFromExcelFile("Sheet1", 1, 2);
		String STATUS = elib.readDataFromExcelFile("Sheet1", 1, 3);
		String cn=CAMPAIGN_NAME+jlib.randomAlphabet();

		// create campaign
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaign().click();

		// enter mandatory details
		CreateCampaignPage cmp = new CreateCampaignPage(driver);
		cmp.getCampaignname().sendKeys(cn);//
		cmp.getTargetSizeTf().clear();
		cmp.getTargetSizeTf().sendKeys(TARGET_SIZE);
		Thread.sleep(2000);
		cmp.getCampaignstatus().sendKeys(STATUS); 
		cmp.getCreateCampaignSubmitBtn().click();

		// validation
		WebElement toastmsg = hp.getToastmsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		
		Assert.assertEquals(msg,"Campaign " +cn+ " Successfully Added");
		
    }
	 @Test(groups = "smoke")
    public void CreateCampaignWithExpectedDateTest() throws IOException {
    
		// Reading data from properties file
		String BROWSER = plib.togetDataFromPropertiesfile("browser");
		String URL = plib.togetDataFromPropertiesfile("url");
		String USERNAME = plib.togetDataFromPropertiesfile("username");
		String PASSWORD = plib.togetDataFromPropertiesfile("password");
		// reading data from excel
		String CAMPAIGN_NAME = elib.readDataFromExcelFile("Sheet1", 1, 10);
		String TARGET_SIZE = elib.readDataFromExcelFile("Sheet1", 1, 2);
		String cn=CAMPAIGN_NAME+jlib.randomAlphabet();
		// create campaign
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaign().click();
		// enter mandatory details
		CreateCampaignPage cmp = new CreateCampaignPage(driver);
		cmp.getCampaignname().sendKeys(cn);
		cmp.getTargetSizeTf().clear();
		cmp.getTargetSizeTf().sendKeys(TARGET_SIZE);
		cmp.getExpectedClosedate().sendKeys(jlib.getExpectedDate());
		cmp.getCreateCampaignSubmitBtn().click();
		// validation
		WebElement toastmsg = hp.getToastmsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		
		Assert.assertEquals(msg,"Campaign " +cn+ " Successfully Added");
		
    }
}

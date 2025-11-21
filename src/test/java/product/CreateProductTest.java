package product;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import config.BaseClass;
import pom.HomePage;
import pom.ProductPage;
@Listeners(Listener.ListenerImplementation.class)
public class CreateProductTest extends BaseClass {

    @Test
    public void CreateProductWithMandatoryDetailsTest() throws EncryptedDocumentException, IOException {
    	
		// Reading data from Excel file
		String PRODUCT_NAME = elib.readDataFromExcelFile("Sheet1", 1, 7);
		String DROPDOWN1 = elib.readDataFromExcelFile("Sheet1", 1, 9);
		String QUANTITY = elib.readDataFromExcelFile("Sheet1", 1, 2);
		String PRICE = elib.readDataFromExcelFile("Sheet1", 1, 5);
		String DROPDOWN2 = elib.readDataFromExcelFile("Sheet1", 1, 8);
		
		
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
		
    }
}

package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	WebDriver driver;

	public ProductPage(WebDriver driver) {

		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Add Product']")
    private WebElement Addproductbutton;
	
	@FindBy(name="productName")
    private WebElement productName;
	
	@FindBy(xpath = "//select[@name='productCategory']") 
    private WebElement productcategory;
	

	@FindBy(name="quantity")
    private WebElement quantity;
	
	@FindBy(name="price")
    private WebElement price;
	
	@FindBy(name="vendorId")
    private WebElement vendorid;
	
	@FindBy(xpath = "//button[@type='submit' and normalize-space(text())='Add']")
    private WebElement Addbutton;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getAddproductbutton() {
		return Addproductbutton;
	}

	public WebElement getProductName() {
		return productName;
	}

	public WebElement getProductcategory() {
		return productcategory;
	}

	public WebElement getQuantity() {
		return quantity;
	}

	public WebElement getPrice() {
		return price;
	}

	public WebElement getVendorid() {
		return vendorid;
	}

	public WebElement getAddbutton() {
		return Addbutton;
	}

	
		
}

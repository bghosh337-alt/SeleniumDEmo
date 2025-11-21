package genericUtility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

//Implenttaion -create product 
//impl-ulity-create product and expecteddate
//webdriverutility
public class WebDriverUtility {
	public void toMaximise(WebDriver driver) {
		driver.manage().window().maximize();
	}

	public void waitforPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public void waitForVisibilityOfElement(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void mouseOverAction(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}

	public void clickOnWebElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).click().perform();
	}

	public void doubleClickAction(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}

	public void contextClickAction(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}//
	// Select dropdown by index
    public void selectByIndex(int index, WebElement element) {
        Select sel = new Select(element);
        sel.selectByIndex(index);
    }

    // Select dropdown by value
    public void selectByValue(String value, WebElement element) {
        Select sel = new Select(element);
        sel.selectByValue(value);
    }

    // Select dropdown by visible text
    public void selectByVisibleText(String text, WebElement element) {
        Select sel = new Select(element);
        sel.selectByVisibleText(text);
    }

    // Switch to frame by index
    public void switchToFrame(WebDriver driver, int index) {
        driver.switchTo().frame(index);
    }

    // Switch to frame by name or id
    public void switchToFrame(WebDriver driver, String value) {
        driver.switchTo().frame(value);
    }

    // Switch to frame by WebElement
    public void switchToFrame(WebDriver driver, WebElement element) {
        driver.switchTo().frame(element);
    }

    // Handle alert – accept
    public void alertANDaccept(WebDriver driver) {
        driver.switchTo().alert().accept();
    }

    // Handle alert – dismiss
    public void alertANDdismiss(WebDriver driver) {
        driver.switchTo().alert().dismiss();
    }

    // Handle alert – send text
    public void alertANDsendKeys(WebDriver driver, String text) {
        driver.switchTo().alert().sendKeys(text);
    }

    // Handle alert – get text
    public String alertANDgetText(WebDriver driver) {
        String text = driver.switchTo().alert().getText();
        return text;
    }
    public void switchToWindow(WebDriver driver) {
    	String parent = driver.getWindowHandle();
    	Set<String> child = driver.getWindowHandles();
    	child.remove(parent);
    	for(String id:child) {
    		driver.switchTo().window(id);
    	}
    	
    }

	
}
	


package POM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementReferenceWithoutpom {

    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://49.249.28.218:8989/");

        WebElement UN = driver.findElement(By.id("username"));
        WebElement PWD = driver.findElement(By.id("inputPassword"));
        WebElement LOGIN = driver.findElement(By.xpath("//button[text()='Sign In']"));

        UN.sendKeys("rmg yantra");
        PWD.sendKeys("rmg@9999");
        LOGIN.click();

        driver.navigate().refresh();

        UN.sendKeys("rmg yantra");
        PWD.sendKeys("rmg@9999");
        LOGIN.click();
    }
}
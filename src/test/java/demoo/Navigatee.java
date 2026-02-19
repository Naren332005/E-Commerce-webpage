package demoo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Navigatee {
	@Test 
	public void navigate() throws InterruptedException {
			WebDriver driver = new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		   driver.get("https://www.google.com");
		   Thread.sleep(5000);
		   
		   WebElement clicks=driver.findElement(By.xpath("/html/body/div[2]/div[2]/a[1]"));
		   clicks.click();
		  // driver
		   driver.navigate().back();
	      
	      WebElement search=driver.findElement(By.xpath("//*[@id=\"APjFqb\"]"));
	      search.sendKeys("iphone");
	      Thread.sleep(6000);
	      driver.navigate().refresh();
	      driver.navigate().back();
	      
	}
}

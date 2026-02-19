package demoo;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class handlingalerts {
  @Test
	public void alert() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		String url="https://mail.rediff.com/cgi-bin/login.cgi";
		driver.get(url);
		Thread.sleep(4000);
        
		driver.findElement(By.name("proceed")).click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.alertIsPresent());
		
		Alert alert=driver.switchTo().alert();
		
		System.out.println("The alert text : "+ alert.getText());
		
		alert.accept();
		
		//alert.dismiss();
		
		driver.switchTo().defaultContent();
		    
   }
}

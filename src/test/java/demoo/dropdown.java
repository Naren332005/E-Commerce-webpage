package demoo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class dropdown {

	@Test
   public void droptest() {
	WebDriver driver = new EdgeDriver();
   driver.manage().window().maximize();
   
   driver.get("https://practice.expandtesting.com/dropdown");
   
   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
  
   
   WebElement simpledrop= wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown")));
    
   Select select = new Select(simpledrop);
   List <WebElement> options = select.getOptions();
   
   System.out.println("Total items : "+options.size());
   
   for(int i=0;i<options.size();i++) {
	   System.out.println((i+1 ) + "->" + options.get(i).getText().trim());
   }
  }
}


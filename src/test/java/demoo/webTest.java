package demoo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class webTest {
 
	 @Test
	public void Webapp() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		//driver.manage().window().maximize();
		///driver.get("https://www.flipkart.com");
		//Thread.sleep(4000);
		//String productTest=driver.findElement(By.name("q")).getAttribute("placeholder");
	


	
	
	
	
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com");
		String title=driver.getTitle();
		System.out.println("Page Title: " + title);
	
		
		String cuurentUrl= driver.getCurrentUrl();
		System.out.println("Current url: "+ cuurentUrl);
		
		driver.navigate().to("https://the-internet.herokuapp.com/checkboxes");
		
		System.out.println("After navigate().to()");
		System.out.println("Title :"+ driver.getTitle());
		System.out.println("URL :"+ driver.getCurrentUrl());
		
		
           
		driver.quit();
  }



}

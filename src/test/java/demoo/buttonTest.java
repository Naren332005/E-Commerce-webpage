package demoo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class buttonTest {
	@Test
	public void getButtonTest() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		String url="https://the-internet.herokuapp.com/login";
		driver.get(url);
		Thread.sleep(4000);
		
		
		WebElement Buttontest= driver.findElement(By.xpath("//*[@id=\"content\"]/div/h4"));  //Getting text present in the page
		String text=Buttontest.getText();
		System.out.println("text is available"+text);
		
		WebElement username=driver.findElement(By.xpath("//*[@id=\"username\"]"));  //giving username
	    username.sendKeys("tomsmith");
	    
	    WebElement password=driver.findElement(By.id("password"));  //giving password
		password.sendKeys("SuperSecretPassword!");
		
		WebElement Loginbutton = driver.findElement(By.xpath("//*[@id=\"login\"]/button")); //loging in
		Loginbutton.click();
		
		
		WebElement flash=driver.findElement(By.id("flash"));    //checks successful or not
		System.out.println("Flash message -> :" + flash.getText());
		
		
		String urll="https://the-internet.herokuapp.com/context_menu";
		driver.get(urll);
		Thread.sleep(4000);
		
		WebElement Contextbox=driver.findElement(By.xpath("//*[@id=\"hot-spot\"]"));
		new Actions(driver).contextClick(Contextbox).perform();
		 
		
		
	
		
	   
		
		
		
		
	
    }

}

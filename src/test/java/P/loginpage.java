package P;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class loginpage {
  private WebDriver driver;
	
 @BeforeMethod
  public void beforeMethod() {
	  
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
  }
  @Test
  public void testing_cases() {
	  driver.get("https://the-internet.herokuapp.com/login");
	  // hard assertion
     String heading=driver.findElement(By.tagName("h2")).getText();
     Assert.assertEquals(heading, "Login Page","Hard assert failed");
	  //login
     WebElement user=driver.findElement(By.id("username"));
     user.sendKeys("tomsmith");
     WebElement pass= driver.findElement(By.id("password"));
     pass.sendKeys("SuperSecretPassword!");
     driver.findElement(By.cssSelector("button[type='submit']")).click();
     
     
     //soft assertion
     
     SoftAssert soft = new SoftAssert();
     soft.assertTrue(driver.getCurrentUrl().contains("/secure"),"Verify that url not present");
     
     String flash=driver.findElement(By.id("flash")).getText();
     soft.assertTrue(flash.contains("You logged into a secure area!"),"Verified not found");
     
    WebElement logout= driver.findElement(By.xpath("//*[@id=\"content\"]/div/a"));
    soft.assertTrue(logout.isDisplayed(),"Verified not disabled");
    
    System.out.println("succesfully tested");
     
    soft.assertAll();     
  }
  
 
  @Test
 public void wronguser() {
	  driver.get("https://the-internet.herokuapp.com/login"); 
	  WebElement user1=driver.findElement(By.id("username"));
	     user1.sendKeys("tomsh");
	     WebElement pass1= driver.findElement(By.id("password"));
	     pass1.sendKeys("SuperSecretPassword!");
	     driver.findElement(By.cssSelector("button[type='submit']")).click();
	     SoftAssert soft = new SoftAssert();
	     soft.assertFalse(driver.getCurrentUrl().contains("/secure"));
	     soft.assertAll();
	  
  }
  

  @AfterMethod
  public void afterMethod() {
  
  if( driver != null) {
	  driver.quit();
  }
  }

}

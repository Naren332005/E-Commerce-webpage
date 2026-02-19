package demoo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.List;


public class keyboard_mouse_actionsTest {
	
	private WebDriver driver;
    private WebDriverWait wait;
	@Test
  public void demo_keyboard_mouse_actionsTest() {
		
		 Actions actions=new Actions(driver);
		 driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
		 
		 WebElement addBt=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Add Element']")));
		 
		actions.doubleClick(addBt).perform();
		
		List<WebElement> deleteBt= driver.findElements(By.cssSelector("button.added-manually"));
		Assert.assertTrue(deleteBt.size() >= 2,"Double click failed");
		
		driver.get("https://the-internet.herokuapp.com/hovers");
		WebElement firstImage=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".figure:nth-of-type(1)")));
	   
		actions.moveToElement(firstImage).perform();
		WebElement user1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".figure:nth-of-type(1) .figcaption a")));
		Assert.assertTrue(user1.isDisplayed(),"hover failed");
		
		
  }
	
	@Test
	
	
	public void Key_Test_SHIFT() {
		
		Actions actions=new Actions(driver);
		driver.get("https://the-internet.herokuapp.com/key_presses");
		 WebElement input = wait.until(ExpectedConditions.elementToBeClickable(By.id("target")));
		 actions.click(input).sendKeys(org.openqa.selenium.Keys.SHIFT).perform();
		 WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result")));
	        Assert.assertTrue(result.getText().contains("SHIFT"),
	                "Keyboard action failed: Expected result to contain SHIFT, but got: " + result.getText());
		
		
		
	}
	
	
  @BeforeMethod
  public void beforeMethod() {
	  driver =new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  
	  wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	 
  }

  @AfterMethod
  public void afterMethod() {
	  if(driver != null) {
		  driver.quit();
	  }
  }

}

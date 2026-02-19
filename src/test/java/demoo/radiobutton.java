package demoo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class radiobutton {
  @Test
	public void button() throws InterruptedException {
	  WebDriver driver = new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
	   driver.get("https://www.chabadpotomac.com/templates/articlecco_cdo/aid/1083290/jewish/Membership-5786.htm");
	   Thread.sleep(5000);
	   
	List< WebElement> button= driver.findElements(By.name("x_amount"));
	   System.out.println("TOtal radios present : "+button.size());
	   
	   System.out.println(button.get(0).getAttribute("Checked"));
	   
	   System.out.println(button.get(1).getAttribute("Checked"));
	   
	   button.get(0).click();
	   
	   System.out.println("After selecting option 2");
       System.out.println(button.get(0).getAttribute("Checked"));
	   
	   System.out.println(button.get(1).getAttribute("Checked"));
	   
  }
}

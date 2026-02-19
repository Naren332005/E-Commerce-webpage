package demoo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class workwithlinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver = new EdgeDriver();
     driver.get("https://www.ajio.com");
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
     
     
     List<WebElement> totallinks=driver.findElements(By.tagName("a"));
     System.out.println("total number of links-> "+totallinks.size());
	 
     
     driver.close();
	}

}

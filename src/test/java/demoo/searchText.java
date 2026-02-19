package demoo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class searchText {
	@Test
	
	public void SearchElement() throws InterruptedException {

	
    WebDriver driver = new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com");
    Thread.sleep(4000);
	WebElement searchBox=driver.findElement(By.name("q"));
    String defaultTex=searchBox.getAttribute("placeholder");
    System.out.println("The default text: "+ defaultTex);
    
    
    searchBox.clear();
    searchBox.sendKeys("Mobiles");
    searchBox.submit();
    WebElement result=driver.findElement(By.xpath("//body/div[@id='container']/div/div[@class='LwDgZ8 eq0K9s tBcEQe']/div[@class='QSCKDh eRsYMo']/div[@class='QSCKDh dLgFEE']/div[2]/div[1]/div[1]/div[1]/a[1]/div[2]/div[1]"));
    String actualresult=result.getText();
    System.out.println("The first product"+ actualresult);
	}

}

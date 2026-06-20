package Basepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Basecls {
	
	 public static WebDriver driver;
	 
	 @BeforeTest

	    public void setup() {

	        driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.get("https://www.oyak.in/shop");
	        
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	    }
	 
//	 @AfterTest
	 
//	public void tearDown() {

	//       driver.quit();
	  //  }

}

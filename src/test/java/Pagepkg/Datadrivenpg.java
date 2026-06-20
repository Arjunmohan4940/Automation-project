package Pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Datadrivenpg {
	WebDriver driver;
	   
	    By signin =By.xpath("//a[contains(text(),'Sign in')]");
	    
	    By email = By.xpath("//input[@placeholder='Email']");

	    By password =By.xpath("//input[@placeholder='Password']");

	    By loginBtn =By.xpath("//button[contains(text(),'Log in')]");
	    
	    public Datadrivenpg(WebDriver driver) {

	        this.driver = driver;
	    }
	    
	    public void login(String mail, String paswd)
	    {
	    	driver.findElement(signin).click();
	    	
	    	driver.findElement(email);
	    	driver.findElement(email).sendKeys(mail);
	    	
	    	driver.findElement(password);
	    	driver.findElement(password).sendKeys(paswd);
	    	
	    	driver.findElement(loginBtn).click();
	    	
	    }
	    
	    
	
	    

}

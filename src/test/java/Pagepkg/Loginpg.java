package Pagepkg;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class Loginpg {
	 WebDriver driver;

	    public Loginpg(WebDriver driver) {

	        this.driver = driver;
	    }
	   
	    By signin =By.xpath("//a[contains(text(),'Sign in')]");
	    
	    By email = By.xpath("//input[@placeholder='Email']");

	    By password =By.xpath("//input[@placeholder='Password']");

	    By loginBtn =By.xpath("//button[contains(text(),'Log in')]");
	    
	    
	    public void clickSignin()
	    {
	    	 driver.findElement(signin).click();
	    }

	    
	    public void enterEmail(String mail) {

	        driver.findElement(email).sendKeys(mail);
	    }

	    public void enterPassword(String pwd) {

	        driver.findElement(password).sendKeys(pwd);
	    }

	    public void clickLogin() {

	        driver.findElement(loginBtn).click();
	    }
	    
	    public void login(String mail,String pwd) {

	        enterEmail(mail);
	        enterPassword(pwd);
	        clickLogin();
	    }


		
			
		}


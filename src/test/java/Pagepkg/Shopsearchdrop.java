package Pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Shopsearchdrop {
	
	 WebDriver driver;

	
	    By searchBox = By.xpath("//input[@placeholder='Search...']");
	    
	    By searchButton = By.xpath("//i[@class='oi oi-search']");

	    By sortDropdown = By.xpath("//*[contains(text(),'Featured')]");
	    
	    By lowToHigh = By.xpath("//*[contains(text(),'Price - Low to High')]");

	    public Shopsearchdrop(WebDriver driver) {
	        this.driver = driver;
	    }
	    
	    public void searchProduct(String productName) {
	        WebElement search = driver.findElement(searchBox);
	        search.clear();
	        search.sendKeys(productName);
	    }
	    
	    public void clickSearchButton() {
	        driver.findElement(searchButton).click();
	    }
	    
	    public void selectSortOption() throws InterruptedException {

	        driver.findElement(sortDropdown).click();

	        Thread.sleep(2000);

	        driver.findElement(lowToHigh).click();
	    }
	    
	    

}

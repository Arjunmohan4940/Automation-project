package Pagepkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Cartadd {
	
	 WebDriver driver;
	    WebDriverWait wait;

	    public Cartadd(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }
	    
	    // First product
	    By firstProduct = By.xpath("(//div[contains(@class,'product')])[1]");

	   

	    // Add to cart button
	    By addToCartBtn = By.xpath("//*[@id=\"add_to_cart\"]/span");

	    // Cart icon
	    By cartIcon = By.xpath("//i[contains(@class,'fa-shopping-cart')]");

	    // Quantity increase button
	    By plusButton = By.xpath("//*[@id=\"cart_products\"]/tbody/tr/td[3]/div[1]/a[2]/i");
	    
	    public void selectProduct() {
	        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
	    }
	    

	    public void addToCart() {
	        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
	    }

	    public void openCart() {
	        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
	    }

	    public void increaseQuantityByTwo() {

	        wait.until(ExpectedConditions.elementToBeClickable(plusButton)).click();

	        wait.until(ExpectedConditions.elementToBeClickable(plusButton)).click();
	    }
	    
	    

}

package Pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Shporadio {
	
	  WebDriver driver;

	    By jeansRadio = By.xpath("//*[@id=\"products_grid_before\"]/div/div[1]/div/ul/li[2]/div");

	    By jeansSizeDropdown = By.xpath("//*[@id=\"o_products_attributes_2\"]/select");
	    

	    public Shporadio(WebDriver driver)
	    {
	        this.driver = driver;
	    }
	    
	    public void selectJeansCategory() {
	        WebElement jeans = driver.findElement(jeansRadio);

	        if (!jeans.isSelected()) {
	            jeans.click();
	        }
	    }
	    
	    public void selectJeansSize(String size) {
	        Select select = new Select(driver.findElement(jeansSizeDropdown));
	        select.selectByVisibleText(size);
	    }
	    
	    
	    
	    


	

}

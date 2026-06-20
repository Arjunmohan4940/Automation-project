package Pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Shopbuy {
	
	WebDriver driver;

    public Shopbuy(WebDriver driver) {
        this.driver = driver;
    }
    
    
    // Cargo Pants Product
    By cargoPant = By.xpath("//a[contains(text(),'Cotton cargo pocket pants Green')]");

    // Buy Now Button
    By buyNow = By.xpath("//*[@id=\"add_to_cart_wrap\"]/a[2]/span");
    
    // Address Form
    By txtname = By.xpath("//input[@name='name']");
    By txtemail = By.xpath("//input[@name='email']");
    By txtphone = By.xpath("//input[@name='phone']");
    By address = By.xpath("//input[@name='street']");
    By street = By.xpath("//input[@name='street2']");
    By city = By.xpath("//input[@name='city']");
    By pincode = By.xpath("//input[@name='zip']");
    
 // Country Dropdown
    By country = By.xpath("//select[@name='country_id']");

    // Next Button
    By nextBtn = By.xpath("//*[@id=\"wrap\"]/div/div[2]/div[2]/div/form/div[2]/a[2]/span");
    
    public void selectCargoPant() {

        driver.findElement(cargoPant).click();
    }

    public void clickBuyNow() {

        driver.findElement(buyNow).click();
    }
    
    public void fillAddress() {

        driver.findElement(txtname).sendKeys("Arjun");

        driver.findElement(txtemail)
                .sendKeys("arjun@gmail.com");

        driver.findElement(txtphone)
                .sendKeys("9876543210");

        driver.findElement(address)
                .sendKeys("ABC House");

        driver.findElement(street)
                .sendKeys("MG Road");

        driver.findElement(city)
                .sendKeys("Kochi");

        driver.findElement(pincode)
                .sendKeys("682001");
    }

    public void selectCountry() {

        WebElement countryDrop = driver.findElement(country);

        Select select = new Select(countryDrop);

        select.selectByVisibleText("India");
    }
    
    public void clickNext() {

        driver.findElement(nextBtn).click();
    }
    
    
    


}

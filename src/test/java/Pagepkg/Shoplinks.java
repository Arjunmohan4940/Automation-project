package Pagepkg;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Shoplinks {
	
	  WebDriver driver;

	    public Shoplinks(WebDriver driver) {
	        this.driver = driver;
	    }
	    
	    public List<WebElement> getAllLinks() {

	        return driver.findElements(By.tagName("a"));
	    }
	    
	    public int getTotalLinks() {

	        return getAllLinks().size();
	    }
	    
	    public List<String> getBrokenLinks() {

	        List<String> brokenLinks = new ArrayList<>();

	        List<WebElement> links = getAllLinks();

	        for(WebElement link : links) {

	            String url = link.getAttribute("href");

                if(url == null ||
                  url.isEmpty() ||
                   url.startsWith("javascript") ||
                   url.startsWith("#")) {
                       continue;
                      }
	            try {

	                HttpURLConnection connection =
	                        (HttpURLConnection)new URL(url).openConnection();

	                connection.setRequestMethod("HEAD");
	                connection.connect();

	                int responseCode = connection.getResponseCode();

	                if(responseCode >= 400) {

	                    brokenLinks.add(url +
	                            " ---> Broken Link ("
	                            + responseCode + ")");
	                }
	                

	            }
	            catch(Exception e) {

	                brokenLinks.add(url +
	                        " ---> Exception Occurred");
	            }
	        }

	        return brokenLinks;
	    }

}

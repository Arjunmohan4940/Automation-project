package Testpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Basepkg.Basecls;
import Pagepkg.Shopsearchdrop;

public class Searchdroptst extends Basecls {
	
	Shopsearchdrop sp;
	
	 @BeforeMethod
	    public void setUp() {
	        setup();
	        sp = new Shopsearchdrop(driver);
	    }
	 
	 @Test
	    public void searchAndSortTest() throws InterruptedException {

	        // Search Shirts
	        sp.searchProduct("shirts");

	        Thread.sleep(2000);
	        
	        sp.clickSearchButton();

	        Thread.sleep(3000);

	        // Select Sort By -> Price - Low to High
	        sp.selectSortOption();

	        Thread.sleep(3000);
	    }
	 
	 // @AfterMethod
	   // public void tearDown() {
	     //   driver.close();
	   // }

}

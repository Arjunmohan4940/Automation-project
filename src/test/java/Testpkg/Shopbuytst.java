package Testpkg;

import org.testng.annotations.Test;

import Basepkg.Basecls;
import Pagepkg.Shopbuy;

public class Shopbuytst extends Basecls {
	
	 @Test
	    public void buyCargoPant() throws InterruptedException
	    {
		 Shopbuy sb=new Shopbuy(driver);
		 
		 
		 sb.selectCargoPant();

	        Thread.sleep(2000);

	        sb.clickBuyNow();

	        Thread.sleep(2000);

	        sb.fillAddress();

	        sb.selectCountry();

	        Thread.sleep(2000);

	        sb.clickNext();
		
	        
	    }

}

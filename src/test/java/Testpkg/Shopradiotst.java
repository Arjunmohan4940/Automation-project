package Testpkg;

import org.testng.annotations.Test;

import Basepkg.Basecls;
import Pagepkg.Shporadio;

public class Shopradiotst extends Basecls {
	
	 @Test
	    public void jeansFilterTest() throws InterruptedException {

	        Shporadio sp = new  Shporadio (driver);

	        Thread.sleep(2000);

	        sp.selectJeansCategory();

	        Thread.sleep(2000);

	        sp.selectJeansSize("30");

	        Thread.sleep(3000);
	    }
	
	

}

package Testpkg;

import org.testng.annotations.Test;

import Basepkg.Basecls;
import Pagepkg.Cartadd;

public class Carttst  extends Basecls{
	
	 @Test
	    public void addProductAndIncreaseQty() throws InterruptedException
	    {

	        Cartadd cp = new Cartadd(driver);

	        cp.selectProduct();

	        Thread.sleep(2000);

	        cp.addToCart();

	        Thread.sleep(2000);

	        cp.openCart();

	        Thread.sleep(2000);

	        cp.increaseQuantityByTwo();

	        Thread.sleep(3000);
	    }

}

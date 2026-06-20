package Testpkg;

import java.util.List;

import org.testng.annotations.Test;

import Basepkg.Basecls;
import Pagepkg.Shoplinks;

public class Linktest extends Basecls{
	
	 @Test
	    public void verifyLinks() {

	        Shoplinks shop = new Shoplinks(driver);

	        int totalLinks = shop.getTotalLinks();

	        System.out.println("Total Links = " + totalLinks);

	        List<String> brokenLinks = shop.getBrokenLinks();

	        System.out.println("\nBroken Links Count = "
	                + brokenLinks.size());

	        for(String link : brokenLinks) {

	            System.out.println(link);
	        }
	    }

}

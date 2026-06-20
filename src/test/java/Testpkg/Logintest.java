package Testpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Basepkg.Basecls;
import Pagepkg.Loginpg;

public class Logintest  extends Basecls{
	

    Loginpg lp;

    @BeforeMethod
    public void start() {

        setup();

        lp = new Loginpg(driver);
    }
    
    @Test
    public void verifyLogin() {
    	lp.clickSignin();
        lp.login("test@gmail.com","Test@123");
    }
    
  //  @AfterMethod
   // public void closeBrowser() {

     //  driver.close();
  // }


}

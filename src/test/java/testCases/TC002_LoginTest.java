package testCases;

import java.io.FileReader;
import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups={"Sanity","Master"})
	public void verify_login() {
		
		logger.info("***** Starting TC002_LoginTest *****");
		
		try {
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(p.getProperty("email"));
			lp.setPassword(p.getProperty("password"));
			lp.clickLogin();
			
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.isMyAccountPageExists();
			
			
			
			Assert.assertTrue(targetPage);
		}catch (Exception e) {
			Assert.fail();
		}
		logger.info("***** Finished TC002_LoginTest *****");
		
	}
	
	@Test
	public void dummyMethod() {	
		System.out.println("Line 1 - my name is somesh sunar");
		System.out.println("Line 2 - my mother's name is Laxmi Devi");
		System.out.println("Line 3 - my father's name is Nand Bahadur");
		
		System.out.println("My Girlfriend name is Aakriti Chhetri");
		System.out.println("I am getting married to Aakriti Chhetri");
		System.out.println("Aakriti Loves me a lot");
	}

}

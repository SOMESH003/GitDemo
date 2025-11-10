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
	
	@Test
	public void giveName() {
		System.out.println("Me: Somesh Sunar");
		System.out.println("Wife: Aakriti Chhetri");
		System.out.println("Son: Aaksh");
		System.out.println("Daughter: Kriti");
		System.out.println("Father: Nand Bahadur");
		System.out.println("Mother: Laxmi Devi");
		
	}
	
	@Test
	public void menifestation() {
		System.out.println("I am got a very good job in 2025");
		System.out.println("Job has very good work life balance");
		System.out.println("I am getting very good salary. I am getting 1 lakh per month in 2025");
		System.out.println("I have bought a house in 2026");
		System.out.println("I and Aakriti Chhetri have got married and we are very happy with each other.");
	}

}

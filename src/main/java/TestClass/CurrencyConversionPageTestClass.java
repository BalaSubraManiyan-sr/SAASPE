package TestClass;

import org.testng.annotations.Test;

import PageClass.CurrencyConversionPageClass;
import PageClass.LoginPageClass;
import Utils.appUtils;

public class CurrencyConversionPageTestClass 
extends appUtils {
   
	LoginPageClass lpc; 
	CurrencyConversionPageClass ccp;
	  
	@Test
	public void changePreferredCurrency() throws InterruptedException {
		 
		lpc = new LoginPageClass(driver);
		ccp = new CurrencyConversionPageClass(driver);
		
		lpc.userMail("sreenivasan.m@mind-graph.com"); //user+super-admin11@saaspe.com//navya.mallela@mind-graph.com // neliariane@yopmail.com
		lpc.userPassword("P@ssword-1"); //Password@123 P@ssword-1
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		
		ccp.prefernceLink();
		ccp.preferredCurrency("EUR");
		ccp.clickSave();
	}
}


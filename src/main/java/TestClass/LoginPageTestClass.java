package TestClass;

import org.testng.annotations.Test;

import PageClass.LoginPageClass;
//import PageClass.LoginPageClass;
import Utils.appUtils;

public class LoginPageTestClass extends appUtils { 
  
	LoginPageClass lpc;
	     
	@Test
	public void userLogin() {
		
		lpc = new LoginPageClass(driver);
		
		lpc.userMail("rishi.p@mind-graph.com"); //user+contributor13@saaspe.com //rishi.p@mind-graph.com		
		lpc.userPassword("P@ssword-1");
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
	}

} 

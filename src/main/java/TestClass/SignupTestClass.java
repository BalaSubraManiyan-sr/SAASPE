package TestClass;

import org.testng.annotations.Test;

import PageClass.SignupPageClass;
import Utils.appUtils;

public class SignupTestClass extends appUtils {
  
	SignupPageClass spc;
	  
	@Test
	public void userSignUp() throws InterruptedException {
		   
		spc = new SignupPageClass(driver);
		
		spc.signUpLink();
		spc.firstName("Vegef");
		spc.lastName("ociu");
		spc.mailAddress("xisac18384@lewenbo.com");
		spc.mobileNumber("77040746732");
		spc.userDesignation("PMO");
		spc.password("P@ssword-1");
		spc.checkBox();
		spc.submitButton();
		
	}
}


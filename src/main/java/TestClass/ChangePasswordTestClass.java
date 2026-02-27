package TestClass;

import org.testng.annotations.Test;

import PageClass.ChangePasswordPageClass;
import Utils.appUtils;

public class ChangePasswordTestClass extends appUtils {
 
	ChangePasswordPageClass cp;
	  
	@Test
	public void changePassword() {
		     
		cp = new ChangePasswordPageClass(driver);
		
		cp.mailId("rishi.p@mind-graph.com"); //rishi.p@mind-graph.com //user+contributor13@saaspe.com
		cp.password("Password@123"); //P@ssword-1Password@123
		cp.loginButton();
		cp.otp();
		cp.submitButton();
		cp.changePassword();
		cp.oldPassword("Password@123");
		cp.newPassword("P@ssword-1");
		cp.confirmPassowrd("P@ssword-1");
		cp.passSubmitButton();
	}
}

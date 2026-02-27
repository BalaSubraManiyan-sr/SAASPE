package TestClass;

import org.testng.annotations.Test;

import PageClass.LoginPageClass;
import PageClass.UserRolePageClass;
import Utils.appUtils;
 
public class UserRoleTestClass extends appUtils{
	  
	LoginPageClass lpc; 
	
	UserRolePageClass urpc;
	   
	@Test
	public void roleCreation() throws InterruptedException {
		
		lpc = new LoginPageClass(driver);
		urpc = new UserRolePageClass(driver);
		
		lpc.userMail("sreenivasan.m@mind-graph.com"); //user+super-admin11@saaspe.com // neliariane@yopmail.com
		lpc.userPassword("P@ssword-1");
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		
		urpc.userManagement();
		urpc.firstName("Gasa");
		urpc.lastName("Bonew");
		urpc.userMail("pimoja4401@rehezb.com");
		urpc.userRole();
		urpc.clickSubmit();
		
		
	}

}

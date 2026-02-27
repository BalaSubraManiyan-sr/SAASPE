package TestClass;

import org.testng.annotations.Test;

import PageClass.LoginPageClass;
import PageClass.WorkflowPageClass;
import Utils.appUtils;
 
public class WorkflowTestClass extends appUtils{
	   
	LoginPageClass lpc;
	WorkflowPageClass wfpc;
	 
	@Test
	public void userLastLogin() throws InterruptedException {
		   
	lpc = new LoginPageClass(driver);
	wfpc = new WorkflowPageClass(driver);
	
	lpc.userMail("emmaolyvia@yopmail.com"); // nagarjuna.s@mind-graph.com // emmaolyvia@yopmail.com
	lpc.userPassword("P@ssword-1");
	lpc.loginButton();
	lpc.enterOtp();
	lpc.otpButton();
	
	wfpc.workflow();
	wfpc.selectApplication();
	wfpc.dateRange();
	wfpc.enterSubject("Last login details");
	wfpc.enterMessage("User last login details");
	wfpc.clickSubmit();

}
	}


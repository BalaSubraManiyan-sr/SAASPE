package TestClass;

import java.awt.AWTException;

import org.testng.annotations.Test;

import PageClass.LoginPageClass;
import PageClass.MultipleUserPageClass;
import Utils.appUtils;

public class MultipleUserTestClass extends appUtils{
	
	LoginPageClass lpc; 
	MultipleUserPageClass MUPC;
	 
	@Test
	public void Login() throws InterruptedException, AWTException {
		lpc = new LoginPageClass(driver);
		MUPC = new MultipleUserPageClass(driver);
		
		lpc.userMail("rishi.p@mind-graph.com"); //rishi.p@mind-graph.com
		lpc.userPassword("P@ssword-1"); //Password@123
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		
		MUPC.UserLink();
		MUPC.AddButton();
		MUPC.MultipleButton();
		MUPC.DownloadExcel();
		MUPC.UploadButton();
		MUPC.uploadExcel("C:\\Users\\Mind-Graph\\Downloads\\user-onboarding.xlsx");
		MUPC.clickSubmitButton();

		


		
		
	}

	

}

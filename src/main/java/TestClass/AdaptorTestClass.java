package TestClass;

import org.testng.annotations.Test;

import PageClass.AdaptorPageClass;
import PageClass.LoginPageClass;
import Utils.appUtils;

public class AdaptorTestClass extends appUtils {
	
	LoginPageClass lpc; 
	AdaptorPageClass APC;
	
	@Test
	public void Login() throws InterruptedException {
		lpc = new LoginPageClass(driver);
		APC =new AdaptorPageClass(driver);
		
		lpc.userMail("rishi.p@mind-graph.com"); //rishi.p@mind-graph.com
		lpc.userPassword("P@ssword-1"); //Password@123
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		
		APC.ApplicationLink();
		APC.Salesforce();
        APC.ConnectWithSalesforce();
		APC.clientId = System.getenv("CLIENT_ID");
		APC.clientSecret = System.getenv("CLIENT_SECRET");
        APC.OrganizationDomainName("page-drive-6008");
        APC.SubmitButton();
        APC.AuthorizeButton();

	}
}



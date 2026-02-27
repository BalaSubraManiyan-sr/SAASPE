package TestClass;

import org.testng.annotations.Test;

import PageClass.ClmContractOnboardingPageClass;
import PageClass.LoginPageClass;
import Utils.appUtils;
 
public class ClmContractOnboardingTestClass extends appUtils{

	LoginPageClass lpc; 
	ClmContractOnboardingPageClass ccopc;
	 
	  
	@Test
	public void contractOnboarding() throws InterruptedException {
		 
		lpc = new LoginPageClass(driver);
		ccopc = new ClmContractOnboardingPageClass(driver);
		
		lpc.userMail("pushparaj.g@mind-graph.com"); //user+contributor13@saaspe.com //rishi.p@mind-graph.com
		lpc.userPassword("P@ssword-1"); //Password@123
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		
		ccopc.clmPage();
		ccopc.selectTemplate("Zoho CRM Template"); //325
		ccopc.contractName("Zoho_Contract");
		ccopc.startDate("10/05/2023");
		ccopc.endDate("09/05/2024");
		ccopc.renewalRemainder("30");
		ccopc.documentNextButton();
		//ccopc.reviewerName("Bala");
		//ccopc.reviewerEmail("balasubramaniyan.sr@mind-graph.com");
		ccopc.signerNextButton();
		ccopc.watcherName("Bala");
		ccopc.watcherMail("balasubramaniyan.sr@mind-graph.com"); //purushotham.b@mind-graph.com
		ccopc.submitButton();
	
	}
}


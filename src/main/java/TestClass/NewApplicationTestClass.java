package TestClass;

import java.awt.AWTException;

import org.testng.annotations.Test;

import PageClass.LoginPageClass;
import PageClass.NewApplicationPageClass;
import Utils.appUtils;
   
public class NewApplicationTestClass extends appUtils {
 
	LoginPageClass lpc;
	NewApplicationPageClass na;
	   
	@Test
	public void newApplication() throws InterruptedException, AWTException {
		 
		lpc = new LoginPageClass(driver);
		na = new NewApplicationPageClass(driver);
		
		lpc.userMail("pushparaj.g@mind-graph.com"); //user+contributor13@saaspe.com // rishi.p@mind-graph.com // zasawuze@lyft.live
		lpc.userPassword("P@ssword-1"); //Password@123
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		 
		na.addApplication();
		na.selectApplication("GitHub"); //WSO2
		na.providerName("Git");
		na.selectCategory("Project Management");
		na.firstOwnerMail("pradeep@yopmail.com"); //pradeep@yopmail.com kulyby@ema-sofia.eu //nick1984@gmail.com //rynoca@lyricspad.net
		na.reasonForOnboarding();
		na.project("banking"); //Data mining //Fuxote,Image encryption
		na.selectCurrency("PHP");
		na.productName("Standard");
		na.productType("License");
		na.unitPrice("300");
		na.quantity("10");
		na.appNextButton();
		na.chooseFile();
		na.docuNextButton();
		na.similarAppPage();
		na.submitButton();
		
	}
}

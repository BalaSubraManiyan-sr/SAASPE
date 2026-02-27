package TestClass;
 
import org.testng.annotations.Test;

import PageClass.BudgetCreationPageClass;
import PageClass.LoginPageClass;
import Utils.appUtils;
 
public class BudgetCreationTestClass extends appUtils{
	 
	LoginPageClass lpc; 
	   
	BudgetCreationPageClass bcpc;
	 
	@Test 
	public void budgetCreation() throws InterruptedException {
		
		lpc = new LoginPageClass(driver);
		bcpc = new BudgetCreationPageClass(driver);
		
		lpc.userMail("sreenivasan.m@mind-graph.com");   //neliariane@yopmail.com //user+super-admin11@saaspe.com
		lpc.userPassword("P@ssword-1"); //Password@123 P@ssword-1
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		  
		bcpc.multicloud();
		bcpc.budgetName("Azure Budget_700");
		bcpc.resetPeriod();
		bcpc.budgetStartDate("01/03/2024");
		bcpc.budgetEndDate("20/04/2025");
		bcpc.budgetAmount("6000");
		bcpc.alertType();
		bcpc.threshold("60");
		bcpc.emailAddress("saiswaroop.p@mind-graph.com");//saiswaroop.p@mind-graph.com//balasubramaniyan.sr@mind-graph.com
		bcpc.clickSubmit();
	}

}


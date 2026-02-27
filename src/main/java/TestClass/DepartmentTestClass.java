package TestClass;

import org.testng.annotations.Test;

import PageClass.DepartmentPageClass;
import PageClass.LoginPageClass;
import Utils.appUtils;

public class DepartmentTestClass extends appUtils { 
   
	LoginPageClass lpc; 
	DepartmentPageClass dpc;
	    
	@Test
	public void singleDepartment() {
		 
		lpc = new LoginPageClass(driver);
		dpc = new DepartmentPageClass(driver);
		
		lpc.userMail("pushparaj.g@mind-graph.com"); //rishi.p@mind-graph.com //user+contributor13@saaspe.com
		lpc.userPassword("P@ssword-1"); //P@ssword-1
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		
		dpc.departmentAdd();
		dpc.departmentName("Tech Support");
		dpc.departmentBudget("8000");
		dpc.departmentCurrency("MYR");
		dpc.ownerMail("kemiye4688@shanreto.com");
		dpc.ownerName("Kemiya");
		dpc.deptSubmit();
	}
}

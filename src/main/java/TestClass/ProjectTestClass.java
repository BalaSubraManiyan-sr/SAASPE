package TestClass;

import org.testng.annotations.Test;

import PageClass.LoginPageClass;
import PageClass.ProjectPageClass;
import Utils.appUtils;
  
public class ProjectTestClass extends appUtils {
	 
	LoginPageClass lpc;
	ProjectPageClass ppc;
	   
	@Test
	public void singleProject() throws InterruptedException {
		  
		lpc = new LoginPageClass(driver);
		ppc = new ProjectPageClass(driver);
		
		lpc.userMail("pushparaj.g@mind-graph.com"); // user+contributor13@saaspe.com  rishi.p@mind-graph.com // zasawuze@lyft.live
		lpc.userPassword("P@ssword-1");
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		
		ppc.projectTab();
		ppc.projectCode("PC_0024");
		ppc.projectDescription("New_project requirement");
		ppc.projectName("Network Infrastructure Upgrade");
		ppc.projectManager("kumar.talent5@gmail.com"); //ciwenijy@brand-app.biz //ryxamujo@tutuapp.bid //kumar.talent5@gmail.com
		ppc.secondaryManager("");
		ppc.pCurrency("INR");
		ppc.pBudget("8000");
		ppc.startDate("01/12/2023");
		ppc.endDate("02/12/2024");
		ppc.selectApplication("SAP");
		ppc.applicationType();
		ppc.pSubmit();
		
	}
	

}

package TestClass;

import org.testng.annotations.Test;

import PageClass.LoginPageClass;
import PageClass.ProjectPageClass;
import PageClass.UserOnboardingPageClass;
import Utils.appUtils;

@SuppressWarnings("unused")
public class UserOnboardingTestClass extends appUtils {
	   
	LoginPageClass lpc;
	UserOnboardingPageClass uopc;
	    
	@Test
	public void singleUser() throws InterruptedException {
		 
		lpc = new LoginPageClass(driver);
		uopc = new UserOnboardingPageClass(driver);
		
		lpc.userMail("pushparaj.g@mind-graph.com"); // rishi.p@mind-graph.com // zasawuze@lyft.live
		lpc.userPassword("P@ssword-1");
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		
		uopc.userAdd();
		uopc.firstName("Jegyi");
		uopc.lastName("Leweno");
		uopc.mailAddress("sorep27683@rehezb.com");
		uopc.department("Quality Assurance");
		uopc.reportingManager("Kumar");
		uopc.joiningDate("20/04/2023");
		uopc.employmentType("Permanent");
		uopc.designation("QA Engineer");
		uopc.gender("Male");
		uopc.phoneNumber("7501633790");
		uopc.userSubmit();
	}

}


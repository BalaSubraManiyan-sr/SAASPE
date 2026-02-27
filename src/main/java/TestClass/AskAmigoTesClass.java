
package TestClass;

import org.testng.annotations.Test;

import PageClass.AskAmigoPageClass;
import PageClass.LoginPageClass;
import Utils.appUtils;

public class AskAmigoTesClass extends appUtils{

		LoginPageClass lpc; 
		
		AskAmigoPageClass AAPC;
		
		@Test
		public void Login() throws InterruptedException {
			
			lpc = new LoginPageClass(driver);
			AAPC =new AskAmigoPageClass(driver);
			
			lpc.userMail("rishi.p@mind-graph.com"); //rishi.p@mind-graph.com
			lpc.userPassword("P@ssword-1"); //Password@123
			lpc.loginButton();
			lpc.enterOtp();
			lpc.otpButton();
			
			AAPC.AskAmigo();
			AAPC.NewConversation();
			AAPC.Title("Test");
			AAPC.Create();
			AAPC.Question1("what is the rating of salesforce sales cloud");
			AAPC.Submit1();
			AAPC.Question2("what is salesforce sales cloud");
			AAPC.Submit2();
			AAPC.Question3("how many active applications are there?");
			AAPC.Submit3();
			AAPC.Back();
			AAPC.Delete();
			AAPC.Deletebutton();
		
		}

	}



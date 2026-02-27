package TestClass;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import PageClass.InvoicePageClass;
import PageClass.LoginPageClass;
import Utils.appUtils;

@SuppressWarnings("unused")
public class InvoicePageTestClass extends appUtils {
	 
	LoginPageClass lpc; 
	
	InvoicePageClass ipc;
	  
	@Test
	public void invoiceTest() throws AWTException, InterruptedException {
		
		lpc = new LoginPageClass(driver);
		ipc = new InvoicePageClass(driver);
		
		 
		lpc.userMail("sreenivasan.m@mind-graph.com"); //user+super-admin11@saaspe.com // disit59329@unbiex.com  // neliariane@yopmail.com
		lpc.userPassword("P@ssword-1"); //P@ssword-1 Password@123
		lpc.loginButton();
		lpc.enterOtp();
		lpc.otpButton();
		ipc.invoiceButton();
		ipc.invoiceAdd();
		ipc.invoiceNumber("IN_300");
		ipc.subId();
		
		
		ipc.invoiceCurrency("AUD");
		ipc.invoiceAmount("7000.50");
		ipc.startDate("01/06/2024");
		ipc.endDate("31/07/2025");
		ipc.dueDate("10/07/2025");
		ipc.uploadInvoice();
		ipc.clickSubmit();
	}
	
	
	

} 


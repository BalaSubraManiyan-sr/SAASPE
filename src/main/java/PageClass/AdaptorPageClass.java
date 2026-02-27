package PageClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdaptorPageClass {
	
	WebDriver driver;  
	 
	//Application Link
	By AL = By.xpath("(//span[text()='Applications'])[1]");
	
	//SalesForce
    By S = By.xpath("(//span[@class='ant-table-cell-content'])[5]");
    
	//ConnectWithSalesForce
	By CWS = By.xpath("(//button[@type='button'])[2]");
	
	//ClinetId
	By CI = By.name("client_id");  
	
	//ClientSecret
	By CS = By.name("client_secret");
	
	//OrganizationDomainName
	By ODN = By.name("organization_name");
	
	//SubmitButton
	By SB = By.xpath("(//button[@type='button'])[4]");
	
	//AuthorizeButton
	By AB = By.xpath("(//button[@type='button'])[3]");
	
	//Method for Adaptor
	public AdaptorPageClass(WebDriver driver) {
		this.driver = driver;
	}
	
	public void ApplicationLink() throws InterruptedException {
		driver.findElement(AL).click();
		Thread.sleep(3000);
	}
	
	public void Salesforce() throws InterruptedException {
		driver.findElement(S).click();
		Thread.sleep(2000);
	}
	
	public void ConnectWithSalesforce() {
		driver.findElement(CWS).click();
	}
	
	public void ClientId(String ClientId) throws InterruptedException {
		driver.findElement(CI).sendKeys(ClientId);
		Thread.sleep(3000);
	}
	
	public void ClientSecret(String ClientSecret) throws InterruptedException {
		driver.findElement(CS).sendKeys(ClientSecret);
		Thread.sleep(3000);
	}
	
	public void OrganizationDomainName(String OrganizationDomainName) throws InterruptedException {
		driver.findElement(ODN).sendKeys(OrganizationDomainName);
		Thread.sleep(3000);
	}
	
	public void SubmitButton() {
		driver.findElement(SB).click();
	}
	
	public void AuthorizeButton() {
		driver.findElement(AB).click();
	}
	
	


}

package PageClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AskAmigoPageClass {

		WebDriver driver;
		
		//AskAmigoButton
		By AAB = By.xpath("(//button[@type='button'])[1]");
		
		//NewConversation
		By NC = By.xpath("(//button[@type='button'])[2]");
		
		//Title
		By TIT = By.name("title");
		
		//Create
		By Cre = By.xpath("//button[@type='submit']");
		
		//Question1 
		By Q1 = By.xpath("//input[@class='ant-input ant-input-lg']");
		//SubmitButton
		By SB1 = By.xpath("(//button[@type='button'])[2]");
		
		//Question2
		By Q2 = By.xpath("//input[@class='ant-input ant-input-lg']");
		//SubmitButton
		By SB2 = By.xpath("(//button[@type='button'])[2]");
		
		//Question3
		By Q3 = By.xpath("//input[@class='ant-input ant-input-lg']");
		//SubmitButton
		By SB3 = By.xpath("(//button[@type='button'])[2]");
				
		//BackButton	
		By BB = By.xpath(("//button[@class='ant-btn ant-btn-round ant-btn-default']"));
		
		//DeleteButton
		By DB = By.xpath("(//button[@type='button'])[3]");
		
		//Delete
		By DE = By.xpath("//button[@class='ant-btn ant-btn-primary']");
		
		// Methods for the AskAmigo
		public AskAmigoPageClass(WebDriver driver) {
			this.driver = driver;
		}
		
		public void AskAmigo() throws InterruptedException {
			Thread.sleep(2000);
			//AskAmigo
			driver.findElement(AAB).click();
			Thread.sleep(2000);	
		}
		
		public void NewConversation() throws InterruptedException {
			
			//NewConversation
			driver.findElement(NC).click();
			Thread.sleep(2000);
		}
		
		public void Title(String Title ) throws InterruptedException {
			
			//Title
			driver.findElement(TIT).sendKeys(Title);
			Thread.sleep(3000);
		}
		
		public void Create() throws InterruptedException
		{
			//Create
			driver.findElement(Cre).click();
			Thread.sleep(3000);
		}
		
		public void Question1(String Qns1) {
			
			//Question1
			driver.findElement(Q1).sendKeys(Qns1);
		}
		
		public void Submit1() throws InterruptedException {
			
			//Submit
			driver.findElement(SB1).click();
			Thread.sleep(12000);
		}		
		
		public void Question2(String Qns2){

			//Question2
			driver.findElement(Q2).sendKeys(Qns2);
		}
		
		public void Submit2() throws InterruptedException {
			
			//Submit
			driver.findElement(SB2).click();
			Thread.sleep(13000);
		}
		
		public void Question3(String Qns3) throws InterruptedException {
			
			//Question3
			driver.findElement(Q3).sendKeys(Qns3);
		}

		public void Submit3() throws InterruptedException {
			
			//Submit
			driver.findElement(SB3).click();
			Thread.sleep(13000);
		}
		
		public void Back() throws InterruptedException
		{
			//BackButton
			driver.findElement(BB).click();
			Thread.sleep(2000);
		}
		
		public void Delete() throws InterruptedException {
			//DeleteButon
			driver.findElement(DB).click();
			Thread.sleep(2000);
		}
		
		public void Deletebutton() {
			
			//Delete
			driver.findElement(DE).click();
		}
		
	
	}



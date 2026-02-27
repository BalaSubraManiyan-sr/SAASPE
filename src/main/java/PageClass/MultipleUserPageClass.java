package PageClass;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class MultipleUserPageClass {
	
	WebDriver driver;
	 
	//User Link
	By UL = By.xpath("(//span[@class='ant-menu-title-content'])[3]");
	
	//Add Button
	By AB = By.xpath("(//button[@type='button'])[1]");
	
	//Multiple Button
	By MB = By.xpath("//input[@value='multiple']");
	
	//Download Excel
	By DE = By.xpath("//div[contains(text(),'Download Excel')]");
	
	//Upload Excel
	By UE = By.xpath("//span[@class='ant-typography ant-upload-text']"); 
	
	By fileInput = By.xpath("//input[@type='file']");
	
	By submitButton = By.xpath("//button[@type='submit']");
	
	
	//Method for MultipeUserOnboarding
	public MultipleUserPageClass(WebDriver driver) {
		this.driver = driver;
	}
	
	public void UserLink() throws InterruptedException {
		driver.findElement(UL).click();
		Thread.sleep(2000);
	}
	
	public void AddButton() throws InterruptedException {
		driver.findElement(AB).click();
		Thread.sleep(2000);
	}
	
	public void MultipleButton() throws InterruptedException {
		driver.findElement(MB).click();
		Thread.sleep(2000);
	}
	
	public void DownloadExcel() {
		driver.findElement(DE).click();
	}
	
	public void UploadButton() {
		driver.findElement(UE).click();
	}
	
	 public void uploadExcel(String filePath) throws AWTException, InterruptedException {
	        driver.findElement(UE).click();
	        driver.findElement(fileInput).sendKeys("C:\\Users\\Mind-Graph\\Downloads\\user-onboarding.xlsx");
	        
	        // Optional: You can wait for the upload to complete using WebDriverWait
	       // WebDriverWait wait = new WebDriverWait(driver, 30);
	        //wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class='ant-modal-body']")));
	    }
	 public void clickSubmitButton() {
	        driver.findElement(submitButton).click();
	    }
 
}

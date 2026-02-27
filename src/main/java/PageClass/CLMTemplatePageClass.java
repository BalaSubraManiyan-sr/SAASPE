package PageClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
 
public class CLMTemplatePageClass {
    private WebDriver driver;
  
    // Constructor
    public CLMTemplatePageClass(WebDriver driver) {
        this.driver = driver;
    }
  
    // Login Method
    public void login() {
        driver.get("https://dev-app.saaspe.com/auth/login");
        driver.findElement(By.name("emailAddress")).sendKeys("rishi.p@mind-graph.com");
        driver.findElement(By.name("password")).sendKeys("P@ssword-1");
        driver.findElement(By.cssSelector(".ant-btn")).click();
    }
 
    // Verify OTP Method
    public void verifyOTP() throws Throwable {
        Thread.sleep(5000);
        for (int i = 1; i <= 6; i++) {
            driver.findElement(By.xpath("//input[" + i + "]")).sendKeys(String.valueOf(i));
        }
        driver.findElement(By.cssSelector(".ant-btn")).click();
    }
 
    // Navigate to CLM Method
    public void navigateToCLM() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.xpath("//span[normalize-space()='CLM']")).click();
    }
 
    // Navigate to Templates Method
    public void navigateToTemplates() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.xpath("//span[text()='Templates']")).click();
    }
 
    // Add Template Method
    public void addTemplate() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.cssSelector(".ant-btn-primary")).click();
        driver.findElement(By.xpath("//span[text()='Custom Options']")).click();
    }
 
    // Fill Template Form Method
    public void fillTemplateForm() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@name='recipientLock']")).click();
        driver.findElement(By.xpath("//input[@name='messageLock']")).click();
        driver.findElement(By.xpath("//span[normalize-space()='Save']")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("templateName")).sendKeys("Vision_Globe_Template_123");
        driver.findElement(By.name("templateDescription")).sendKeys("Vision_Globe_Template_123");
        driver.findElement(By.name("emailSubject")).sendKeys("Agreement Copy");
        driver.findElement(By.name("emailMessage")).sendKeys("Agreement Copy");
        driver.findElement(By.cssSelector(".ant-btn-primary")).click();
    }
 
    // Upload File Method
    public void uploadFile() throws Throwable {
        Thread.sleep(5000);
        driver.findElement(By.cssSelector(".ant-upload-drag-container")).click();
        Robot rb = new Robot();
        rb.delay(2000);
        StringSelection ss = new StringSelection("C:\\Users\\psais\\Downloads\\SampleContract-Shuttle (1)");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
        rb.keyPress(KeyEvent.VK_CONTROL);
        rb.keyPress(KeyEvent.VK_V);
        rb.delay(2000);
        rb.keyRelease(KeyEvent.VK_CONTROL);
        rb.keyRelease(KeyEvent.VK_V);
        rb.delay(2000);
        rb.keyPress(KeyEvent.VK_ENTER);
        rb.keyRelease(KeyEvent.VK_ENTER);
    }
 
    // Add Signer Method
    public void addSigner() throws InterruptedException {
        driver.findElement(By.xpath("//span[normalize-space()='Next']")).click();
        WebElement nameInput = driver.findElement(By.xpath("//input[@name='signers[0].name']"));
        nameInput.sendKeys("Swaroop");
        WebElement emailInput = driver.findElement(By.xpath("//input[@name='signers[0].email']"));
        emailInput.sendKeys("saiswaroop.p@mind-graph.com");
        Thread.sleep(10000);
    }
 
    // Submit Template Method
    public void submitTemplate() {
        driver.findElement(By.xpath("//span[normalize-space()='Next']")).click();
        driver.findElement(By.xpath("//span[normalize-space()='Submit']")).click();
    }
}

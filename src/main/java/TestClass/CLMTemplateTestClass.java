package TestClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageClass.CLMTemplatePageClass;

public class CLMTemplateTestClass {

    private WebDriver driver;

    private CLMTemplatePageClass clmTemplatePage;
 
    @BeforeClass 

    public void setUp() {

        // Initialize WebDriver

        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        driver = new ChromeDriver();

        driver.manage().window().maximize(); 
 
        // Initialize Page Object

        clmTemplatePage = new CLMTemplatePageClass(driver);

    }
 
    @Test

    public void testCLMTemplateCreation() throws Throwable {

        // Test steps using methods from CLMTemplatePage

        clmTemplatePage.login();

        clmTemplatePage.verifyOTP();

        clmTemplatePage.navigateToCLM();

        clmTemplatePage.navigateToTemplates();

        clmTemplatePage.addTemplate();

        clmTemplatePage.fillTemplateForm();

        clmTemplatePage.uploadFile();

        clmTemplatePage.addSigner();

        clmTemplatePage.submitTemplate();

    }
 
    @AfterClass

    public void tearDown() {

        // Quit WebDriver

        if (driver != null) {

            driver.quit();

        }

    }

}


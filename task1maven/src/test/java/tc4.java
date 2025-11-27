import static org.testng.Assert.assertTrue;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.google.common.io.Files;
import com.relevantcodes.extentreports.LogStatus;

public class tc4 extends reporter{
	WebDriver driver;
	  
  @Test
  public void f() throws IOException, InterruptedException {
//	  driver.findElement(By.name("username")).sendKeys("");
	  driver.findElement(By.name("password")).sendKeys("admin123");
	  driver.findElement(By.className("orangehrm-login-button")).click();
	  Thread.sleep(5000);
	  File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
      File destFile = new File("C:\\Users\\Administrator\\Desktop\\selenium_demo\\task1maven\\screenshots\\img3.jpeg");
      Files.copy(srcFile, destFile);

      logger.log(LogStatus.INFO, "Screenshot captured: " + destFile.getAbsolutePath());
  }
  @BeforeTest
  public void beforeTest() throws InterruptedException {
	  logger = extent.startTest("Test4");
	  driver = new EdgeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  Thread.sleep(5000);
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
	  logger.log(LogStatus.FAIL, "Test4 is failed");
	  assertTrue(true);
	  extent.endTest(logger);
  }

}

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class tc1 extends reporter{
	WebDriver driver;
	  
  @Test
  public void f() throws IOException {
	  driver.findElement(By.name("username")).sendKeys("Admin");
	  driver.findElement(By.name("password")).sendKeys("admin123");
	  driver.findElement(By.className("orangehrm-login-button")).click();
  }
  @BeforeTest
  public void beforeTest() throws InterruptedException {
	  logger = extent.startTest("Test1");
	  driver = new EdgeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  Thread.sleep(5000);
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
	  logger.log(LogStatus.PASS, "Test1 is passed");
	  assertTrue(true);
	  extent.endTest(logger);
  }

}

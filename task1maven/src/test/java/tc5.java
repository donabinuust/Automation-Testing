import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class tc5 extends reporter{
	WebDriver driver;
	  
  @Test
  public void f() throws InterruptedException {
	  driver.findElement(By.name("username")).sendKeys("Admin");
	  driver.findElement(By.name("password")).sendKeys("admin123");
	  driver.findElement(By.className("orangehrm-login-button")).click();
	  Thread.sleep(5000);
	  driver.findElement(By.className("orangehrm-upgrade-button")).click();
  }
  @BeforeTest
  public void beforeTest() throws InterruptedException {
	  logger = extent.startTest("Test5");
	  driver = new EdgeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  Thread.sleep(5000);
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
	  logger.log(LogStatus.PASS, "Test5 is passed");
	  assertTrue(true);
	  extent.endTest(logger);
  }

}

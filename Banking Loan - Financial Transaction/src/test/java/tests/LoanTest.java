package tests;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class LoanTest extends BaseTest {
	 @Test(priority = 3)
	    public void applyHomeLoanLowSalary() {
	        login();
	        driver.findElement(By.xpath("//*[@id=\"leftPanel\"]/ul/li[7]/a")).click();
	        driver.findElement(By.id("amount")).sendKeys("50000");
	        driver.findElement(By.id("downPayment")).sendKeys("1000");
	        new Select(driver.findElement(By.id("fromAccountId"))).selectByIndex(0);
	        driver.findElement(By.xpath("//*[@id=\"requestLoanForm\"]/form/table/tbody/tr[4]/td[2]/input")).click();
	       Assert.assertTrue(driver.getPageSource().contains("We cannot grant a loan"));
	    }

	    @Test(priority = 4)
	    public void applyPersonalLoanValid() {
	        login();	
	        driver.findElement(By.xpath("//*[@id=\"leftPanel\"]/ul/li[7]/a")).click();
	        driver.findElement(By.id("amount")).sendKeys("1000");
	        driver.findElement(By.id("downPayment")).sendKeys("50");
	        new Select(driver.findElement(By.id("fromAccountId"))).selectByIndex(0);
	        driver.findElement(By.xpath("//*[@id=\"requestLoanForm\"]/form/table/tbody/tr[4]/td[2]/input")).click();

	    
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement loanStatus = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(By.id("loanStatus")));

	        // ✅ Difference #2: Captured text + debug print
	        String statusText = loanStatus.getText();
	        System.out.println("Loan status: " + statusText);

	        // ✅ Difference #3: Better assertion message
	        Assert.assertTrue(statusText.contains("Approved"), 
	            "Expected 'Approved' but found: " + statusText);
	    }

	    private void login() {
	        driver.findElement(By.name("username")).sendKeys("Dharmireddi");
	        driver.findElement(By.name("password")).sendKeys("Hemasree");
	        driver.findElement(By.xpath("//input[@value='Log In']")).click();
	    }
}

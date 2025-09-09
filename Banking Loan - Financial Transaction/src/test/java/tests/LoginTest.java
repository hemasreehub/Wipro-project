package tests;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class LoginTest extends BaseTest
{
	 @Test(priority = 1)
	    public void validLogin() {
	        driver.findElement(By.name("username")).sendKeys("Dharmireddi");
	        driver.findElement(By.name("password")).sendKeys("Hemasree");
	        driver.findElement(By.xpath("//input[@value='Log In']")).click();
	        Assert.assertTrue(driver.getTitle().contains("ParaBank"));
	    }

	    @Test(priority = 2)
	    public void invalidLogin() {
	        driver.findElement(By.name("username")).sendKeys("wrongUser");
	        driver.findElement(By.name("password")).sendKeys("wrongPass");
	        driver.findElement(By.xpath("//input[@value='Log In']")).click();
	    Assert.assertTrue(driver.findElement(By.xpath("//*[@id=\\\"rightPanel\\\"]/h1")).getText() .contains("Error!"), "Error message not displayed!");
	    }

}

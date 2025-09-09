package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.ExcelReader;

public class CustomerProfileTest extends BaseTest{
	 @Test(dataProvider = "profileData")
	    public void loginWithCustomerProfiles(String username, String password) {
	        driver.findElement(By.name("username")).sendKeys(username);
	        driver.findElement(By.name("password")).sendKeys(password);
	        driver.findElement(By.xpath("//input[@value='Log In']")).click();

	        boolean success = driver.getTitle().contains("ParaBank");
	        boolean failure = driver.getPageSource().contains("error");

	        Assert.assertTrue(success || failure, "Login result not detected");
	        driver.navigate().back(); // Reset for next iteration
	    }

	    @DataProvider(name = "profileData")
	    public Object[][] getData() throws Exception {
	        String path = "src/main/resources/CustomerProfiles.xlsx";
	        return ExcelReader.getCustomerData(path, "Sheet1");
	}

}

package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class FundTransferTest extends BaseTest {
	@Test(priority = 5)
    public void transferFunds() {
        login();
        driver.findElement(By.xpath("//*[@id=\"leftPanel\"]/ul/li[3]/a")).click();
        driver.findElement(By.id("amount")).sendKeys("100");
        Select fromAccount = new Select(driver.findElement(By.id("fromAccountId")));
        Select toAccount = new Select(driver.findElement(By.id("toAccountId")));
        if (toAccount.getOptions().size() > 1) {
            fromAccount.selectByIndex(0); // First account
            toAccount.selectByIndex(0);   // Second account
        }
        driver.findElement(By.xpath("//*[@id=\"transferForm\"]/div[2]/input")).click();
        Assert.assertTrue(driver.getPageSource().contains("Transfer Complete!"));
    }

    private void login() {
        driver.findElement(By.name("username")).sendKeys("Dharmireddi");
        driver.findElement(By.name("password")).sendKeys("Hemasree");
        driver.findElement(By.xpath("//input[@value='Log In']")).click();
    }
}

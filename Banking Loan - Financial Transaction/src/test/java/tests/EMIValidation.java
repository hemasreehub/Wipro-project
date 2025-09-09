package tests;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;

public class EMIValidation extends BaseTest {

    @DataProvider(name = "loanData")
    public Object[][] getLoanData() {
        return new Object[][] {
            {12000, 2000, 12, 0.08},
            {50000, 5000, 24, 0.10},
            {100000, 20000, 36, 0.07}
        };
    }

    @Test(dataProvider = "loanData", priority = 6)
    public void validateEMIAmount(int amount, int downPayment, int months, double rate) {
        login();

        double expectedEMI = calculateExpectedEMI(amount - downPayment, months, rate);

        System.out.println("---- Loan Calculation ----");
        System.out.println("Amount       : " + amount);
        System.out.println("Down Payment : " + downPayment);
        System.out.println("Months       : " + months);
        System.out.println("Rate         : " + (rate * 100) + "%");
        System.out.println("Expected EMI : " + String.format("%.2f", expectedEMI));
        System.out.println("--------------------------");
    }

    private double calculateExpectedEMI(double principal, int months, double annualRate) {
        double monthlyRate = annualRate / 12;
        return (principal * monthlyRate * Math.pow(1 + monthlyRate, months)) /
               (Math.pow(1 + monthlyRate, months) - 1);
    }

    private void login() {
        driver.findElement(By.name("username")).sendKeys("Dharmireddi");
        driver.findElement(By.name("password")).sendKeys("Hemasree");
        driver.findElement(By.xpath("//input[@value='Log In']")).click();
    }
}

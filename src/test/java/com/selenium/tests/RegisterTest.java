package com.selenium.tests;

import com.selenium.BaseTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterTest extends BaseTest {
    
    private static final String FIRSTNAME = "Walid";
    private static final String LASTNAME = "Dhouib";
    private static final String EMAIL = "walid.dhouib+test@gmail.com";
    private static final String PASSWORD = "12345678";

    @Test
    public void registerNewAccount() {
        driver.get(BASE_URL);
        
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//a[@class='ico-register']")));
        
        driver.findElement(By.xpath("//a[@class='ico-register']")).click();
        
        wait.until(ExpectedConditions.urlContains("/register"));
        
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.id("FirstName")));
        
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("FirstName")));
        
        driver.findElement(By.id("FirstName")).sendKeys(FIRSTNAME);
        driver.findElement(By.id("LastName")).sendKeys(LASTNAME);
        driver.findElement(By.id("Email")).sendKeys(EMAIL);
        driver.findElement(By.id("Password")).sendKeys(PASSWORD);
        driver.findElement(By.id("ConfirmPassword")).sendKeys(PASSWORD);
        
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("register-button")));
        
        driver.findElement(By.id("register-button")).click();
    }
}


package com.selenium.tests;

import com.selenium.BaseTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginTest extends BaseTest {
    
    private static final String EMAIL = "dhouib.walid@gmail.com";
    private static final String PASSWORD = "123456";

    @Test
    public void loginTest() {
        driver.get(BASE_URL);
        
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//a[@class='ico-login']")));
        
        driver.findElement(By.xpath("//a[@class='ico-login']")).click();
        
        wait.until(ExpectedConditions.urlContains("/login"));
        
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.id("Email")));
        
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("Email")));
        
        driver.findElement(By.id("Email")).sendKeys(EMAIL);
        driver.findElement(By.id("Password")).sendKeys(PASSWORD);
        
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@class='button-1 login-button']")));
        
        driver.findElement(By.xpath("//button[@class='button-1 login-button']")).click();
    }
}


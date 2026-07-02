package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys("Ravya");
        driver.findElement(By.id("userEmail")).sendKeys("ravya@example.com");
        driver.findElement(By.id("currentAddress")).sendKeys("Bengaluru, India");
        driver.findElement(By.id("permanentAddress")).sendKeys("Bengaluru, India");

        // Click the Submit button
        driver.findElement(By.id("submit")).click();

        System.out.println("Form submitted");

        driver.quit();
    }
}
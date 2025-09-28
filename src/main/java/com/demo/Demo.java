package com.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo {
    public static void main(String[] args) {

        // 1️⃣ Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();

        // 2️⃣ Chrome options to fix Chrome 140 CDP issues
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*"); // Required for Chrome 140+
        options.addArguments("--start-maximized");         // Optional: start maximized
        options.addArguments("--incognito");               // Optional: incognito mode

        // 3️⃣ Create WebDriver instance
        WebDriver driver = new ChromeDriver(options);

        try {
            // 4️⃣ Open URL
            driver.get("https://www.google.com");

            // Optional: print page title
            System.out.println("Page title is: " + driver.getTitle());

            // Wait 5 seconds so you can see browser before it closes
            Thread.sleep(5000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 5️⃣ Quit browser
            driver.quit();
        }
    }
}

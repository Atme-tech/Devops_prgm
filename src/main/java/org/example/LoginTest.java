package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LoginTest {

    public static void main(String[] args) {

        // Selenium Manager auto-handles EdgeDriver
        WebDriver driver = new EdgeDriver();

        driver.get("https://example.com");

        System.out.println("Page Title: " + driver.getTitle());

        driver.quit();
    }
}

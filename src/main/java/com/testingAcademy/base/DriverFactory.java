package com.testingAcademy.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class DriverFactory {

    public static WebDriver initDriver(String browser) {
        WebDriver driver ;

        if(browser.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        } else {
            throw new RuntimeException("Browser not supported: " + browser);
        }
        driver.manage().window().maximize();
        return driver;
    }
}

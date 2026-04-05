package com.testingAcademy.base;

import com.testingAcademy.utils.WaitUtils;
import org.openqa.selenium.WebDriver;

public class BasePage {


    protected WebDriver driver;
    protected WaitUtils wait;

    public BasePage(WebDriver driver) {
        this.driver=driver;
        this.wait=new WaitUtils(driver);
    }
}

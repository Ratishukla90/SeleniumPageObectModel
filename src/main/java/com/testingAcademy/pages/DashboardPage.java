package com.testingAcademy.pages;

import com.testingAcademy.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

   
    public DashboardPage(WebDriver driver) {
        super(driver);

    }

    private By dashboardText = By.xpath("//*[contains(text(),'Dashboard')]");

    public boolean isDashboardVisible() {

        return wait.waitForVisibility(dashboardText).isDisplayed();
    }
}


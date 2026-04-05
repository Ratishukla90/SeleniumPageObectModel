package com.testingAcademy.pages;

import com.testingAcademy.base.BasePage;
import com.testingAcademy.utils.WaitUtils;
import net.bytebuddy.implementation.bind.annotation.Super;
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


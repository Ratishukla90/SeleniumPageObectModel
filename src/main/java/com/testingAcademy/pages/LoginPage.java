package com.testingAcademy.pages;

import com.testingAcademy.base.BasePage;
import com.testingAcademy.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {



        public LoginPage(WebDriver driver) {
            super(driver);
        }

        private By email = By.name("username");
        private By password = By.name("password");
        private By signInBtn = By.xpath("//span[@data-qa='ezazsuguuy']");
        private By errorMsg = By.xpath("//*[contains(text(),'did not match')]");

        public void login(String user, String pass) {
            driver.findElement(email).sendKeys(user);
            driver.findElement(password).sendKeys(pass);
            driver.findElement(signInBtn).click();
        }

        public String getErrorMessage() {
            return wait.waitForVisibility(errorMsg).getText();
        }
    }


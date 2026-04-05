package com.testingAcademy.pages;
import com.testingAcademy.base.BasePage;
import com.testingAcademy.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.Set;


    public class FreeTrialPage extends BasePage {


        public FreeTrialPage(WebDriver driver) {
           super(driver);
        }

        private By freeTrialBtn = By.xpath("//span[contains(text(),'Start a FREE TRIAL')]");
        private By name = By.name("name");
        private By email = By.name("email");
        private By password = By.name("password");
        private By submitBtn = By.xpath("//button[contains(.,'Create')]");

        public void clickFreeTrial() {
            wait.scrollToElement(freeTrialBtn);
            WebElement element = wait.waitForClickable(freeTrialBtn);
            element.click();
        }

        public void switchToNewTab() {
            Set<String> windows = driver.getWindowHandles();
            String  parent=driver.getWindowHandle();
            for (String w : windows) {
                if(!w.equals(parent)) {
                    driver.switchTo().window(w);
                    break;
                }
                driver.switchTo().window(w);
            }

            wait.waitForPageLoad();
        }

        public void fillForm(String uname, String mail, String pass) {
          //  wait.waitForVisibility(name).sendKeys(uname);
            wait.waitForVisibility(email).sendKeys(mail);
         //   wait.waitForVisibility(password).sendKeys(pass);
        }

        public void submit() {
            driver.findElement(submitBtn).click();
        }
    }


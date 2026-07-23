package pageObjects;

import factory.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.io.FileHandler;
import utilities.ScreenshotUtil;

public class LoginPage {
    public LoginPage() {
        PageFactory.initElements(BaseClass.driver, this);
    }

    public void performInvalidLogin(String email) throws Exception {
        WebDriverWait wait = new WebDriverWait(BaseClass.driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) BaseClass.driver;

        // Click login icon
        WebElement loginIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@id='des_lIcon']")));
        js.executeScript("arguments[0].click();", loginIcon);

        //  Click Google login
        WebElement googleBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Google']")));
        googleBtn.click();

        //  Switch to child window
        String parentWindow = BaseClass.driver.getWindowHandle();
        for (String handle : BaseClass.driver.getWindowHandles()) {
            if (!handle.equals(parentWindow)) {
                BaseClass.driver.switchTo().window(handle);
                break;
            }
        }

        //  Enter email
        WebElement emailField = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@aria-label='Email or phone']")));
        emailField.clear();
        emailField.sendKeys(email);

        //  Click Next
        WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Next']")));
        nextBtn.click();

        //  Screenshot
        Thread.sleep(1000);
        String screenshotPath = ScreenshotUtil.captureScreenshot("error");
        System.out.println("Screenshot saved at: " + screenshotPath);

    }
}

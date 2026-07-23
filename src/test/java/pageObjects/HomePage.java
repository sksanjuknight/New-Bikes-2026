package pageObjects;

import factory.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    public HomePage() {
        PageFactory.initElements(BaseClass.driver, this);
    }

    public void clickNewBikes() {
        WebDriverWait wait = new WebDriverWait(BaseClass.driver, Duration.ofSeconds(20));
        WebElement newBikes = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='NEW BIKES']")));
        newBikes.click();
    }

    public void clickUpcomingBikes() {
        WebDriverWait wait = new WebDriverWait(BaseClass.driver, Duration.ofSeconds(20));
        WebElement upcoming = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Upcoming Bikes']")));
        ((JavascriptExecutor) BaseClass.driver).executeScript("arguments[0].click();", upcoming);
    }

    public void clickMore() {
        WebDriverWait wait = new WebDriverWait(BaseClass.driver, Duration.ofSeconds(20));
        WebElement more = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='MORE']")));
        more.click();
    }

    public void clickUsedCars() {
        WebDriverWait wait = new WebDriverWait(BaseClass.driver, Duration.ofSeconds(20));
        WebElement usedCars = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Used Cars']")));
        usedCars.click();
    }
}

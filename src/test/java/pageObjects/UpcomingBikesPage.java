package pageObjects;

import factory.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.*;

public class UpcomingBikesPage {
    public UpcomingBikesPage() {
        PageFactory.initElements(BaseClass.driver, this);
    }

    public void selectHonda() {
        WebDriverWait wait = new WebDriverWait(BaseClass.driver, Duration.ofSeconds(10));
        WebElement hondaFilter = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//li[@data-gscr-index='0' and @class='gscr_lslide gscr_active']/child::a[text()='Honda']")));
        ((JavascriptExecutor) BaseClass.driver).executeScript("arguments[0].click();", hondaFilter);
    }

    //  Return only bikes under 4Lac
    public List<List<String>> getHondaBikesUnder4Lac() {
        List<List<String>> data = new ArrayList<>();
        WebDriverWait wait = new WebDriverWait(BaseClass.driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@id='modelList']/child::li")));

        List<WebElement> hlist = BaseClass.driver.findElements(By.xpath("//div[@class='p-15 pt-10 mke-ryt rel']"));

        System.out.println(" ");

        System.out.println("Upcoming Honda Bikes Under 4 Lakhs :");
        System.out.println(" ");
        for (WebElement bike : hlist) {
            WebElement bikeName = bike.findElement(By.xpath(".//a[@data-track-label='model-name']"));
            WebElement bikeDate = bike.findElement(By.cssSelector("div.clr-try.fnt-14"));
            WebElement bikePrice2 = bike.findElement(By.cssSelector("div.b.fnt-15"));

            String bName = bikeName.getAttribute("title");
            String launchDate = bikeDate.getText();
            String priceStr = bikeDate.findElement(By.xpath("./ancestor::li")).getAttribute("data-price");

                int price = Integer.parseInt(priceStr);
                if (price > 0 && price < 400000) {
                    List<String> row = Arrays.asList(bName, bikePrice2.getText(), launchDate);
                    data.add(row);
                    System.out.println(row);
                }


        }
        return data;
    }
}

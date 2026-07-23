package pageObjects;

import factory.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.*;

public class UsedCarsPage {
    @FindBy(xpath = "//a[normalize-space()='Chennai']")
    WebElement cityChennai;

    @FindBy(xpath = "//ul[@class='zw-sr-secLev usedCarMakeModelList popularModels ml-20 mt-10']/child::li")
    List<WebElement> carModels;

    public UsedCarsPage() {
        PageFactory.initElements(BaseClass.driver, this);
    }

    public void selectCity() {
        cityChennai.click();
    }

    //  Return structured data for Excel
    public List<List<String>> getCarModelsData() {
        List<List<String>> data = new ArrayList<>();
        System.out.println(" ");
        System.out.println("Popular Used Cars in Chennai :");
        System.out.println(" ");
        for (WebElement car : carModels) {
            String carName = car.getText();
            List<String> row = Collections.singletonList(carName);
            data.add(row);
            System.out.println(row);
        }
        return data;
    }
}

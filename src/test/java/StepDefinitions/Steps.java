package StepDefinitions;

import factory.BaseClass;
import io.cucumber.java.en.*;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import pageObjects.*;
import utilities.ExcelWriter;

import java.io.File;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;








public class Steps {

    private static final Logger logger = LogManager.getLogger(Steps.class);

    HomePage home = new HomePage();
    UpcomingBikesPage bikes = new UpcomingBikesPage();
    UsedCarsPage cars = new UsedCarsPage();
    LoginPage login = new LoginPage();

    @Given("User is on ZigWheels homepage")
    public void user_on_homepage() {
        logger.info("Navigating to ZigWheels homepage...");
        BaseClass.driver.get("http://zigwheels.com");
        logger.info("Homepage loaded successfully.");
    }

    @When("User navigates to Upcoming Honda Bikes")
    public void user_navigates_upcoming_bikes() {
        home.clickNewBikes();
        home.clickUpcomingBikes();
        bikes.selectHonda();
    }

    @Then("Display Honda bikes under 4Lac")
    public void display_bikes() throws Exception {
        logger.info("Fetching Honda bikes under 4Lac...");
        List<List<String>> bikeData = bikes.getHondaBikesUnder4Lac();
        String filePath = System.getProperty("user.dir") + "/testData/BikeData.xlsx";
        ExcelWriter.writeData(filePath, "HondaBikes", bikeData);
        logger.info("Fetching Honda bikes under 4Lac...");
    }

    @When("User navigates to Used Cars in Chennai")
    public void user_navigates_used_cars() {
        home.clickMore();
        home.clickUsedCars();
        cars.selectCity();
    }

    @Then("Display popular used cars")
    public void display_used_cars() throws Exception {
        logger.info("Fetching popular used cars in Chennai...");
        List<List<String>> carData = cars.getCarModelsData();
        String filePath = System.getProperty("user.dir") + "/testData/CarData.xlsx";
        ExcelWriter.writeData(filePath, "UsedCars", carData);
        logger.info("Car data written to Excel: " + filePath);
    }

    @When("User tries invalid Google login with {string}")
    public void user_invalid_login_excel(String email) throws Exception {
        logger.info("Attempting invalid Google login with email: " + email);
        login.performInvalidLogin(email);
        System.out.println("Attempted login with invalid email: " + email);
        logger.info("Login attempt completed for email: " + email);
    }

    @Then("Error message should be captured")
    public void error_message_should_be_captured() {
        // No conditions — screenshots are already taken in the @When step
        System.out.println("Screenshots captured after each invalid login attempt.");
    }
}

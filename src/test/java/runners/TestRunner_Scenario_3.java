package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/Features/Scenario_3.feature",
        glue = {"StepDefinitions","hooks"},
        plugin = {"pretty","html:reports/cucumber-report.html","json:target/cucumber.json"},
        monochrome = true
)
public class TestRunner_Scenario_3 { }

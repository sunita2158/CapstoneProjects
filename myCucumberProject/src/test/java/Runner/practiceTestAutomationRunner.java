package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\features\\practiceTestAutomation.feature", glue = "stepDefinition")
public class practiceTestAutomationRunner {

}

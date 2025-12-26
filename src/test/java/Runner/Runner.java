package Runner;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		//features = "src\\test\\resources\\Features\\HomePageSpacenet.feature",-- Scenario 1
		//features = "src\\test\\resources\\Features\\SetupGaming.feature",-- Scenario 2
        features = "src\\test\\resources\\Features\\ExampleProduct.feature", //Scenario 3 
        glue = "StepDef",
        plugin = {"pretty","html:target/cucumber-report.html"
        		
        }
        )

public class Runner {

}

package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "C:\\Users\\admin\\IdeaProjects\\Avdhut\\src\\test\\java\\Swag_lab\\Swag.feature",
        glue = {"Hook","Stepf"},
        plugin ={"pretty","html:target/cucumber-report/SwagLabReport.html"}
)
public class Testrunner extends AbstractTestNGCucumberTests {

}

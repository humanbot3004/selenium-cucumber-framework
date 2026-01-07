package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/login_json.feature",
        glue = {"stepdefinitions", "hooks"}
)
public class LoginJsonRunner extends AbstractTestNGCucumberTests {


}

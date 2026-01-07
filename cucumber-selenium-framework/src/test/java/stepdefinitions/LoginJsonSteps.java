package stepdefinitions;

import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.DriverFactory;
import utils.JsonReader;
import org.openqa.selenium.WebDriver;

public class LoginJsonSteps {
    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);

    @When("user logs in using {string} from json")
    public void user_logs_in_using_json(String dataKey) {
        String username = JsonReader.getValue(dataKey, "username");
        String password = JsonReader.getValue(dataKey, "password");
        loginPage.login(username, password);
    }
}

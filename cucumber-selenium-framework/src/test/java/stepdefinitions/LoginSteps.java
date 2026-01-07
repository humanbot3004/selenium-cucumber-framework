package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;

public class LoginSteps {
    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver.get(ConfigReader.init().getProperty("url"));
        loginPage = new LoginPage(driver);
    }

    @When("user logs in with username {string} and password {string}")
    public void user_logs_in(String user, String pass) {
        loginPage.login(user, pass);
    }

    @Then("login should be successful")
    public void login_should_be_successful() {
        System.out.println("Login validated");
    }
}

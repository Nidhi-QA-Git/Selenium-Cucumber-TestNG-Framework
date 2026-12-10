package stepDefinition;

import Pages.Login_Page;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import Base.BaseClass;
import org.openqa.selenium.WebDriver;

public class Login_Steps {

    WebDriver driver;
    Login_Page loginPage;

    @Given("user is on login page")
    public void userIsOnLoginPage() {
        driver = BaseClass.getDriver();
        loginPage = new Login_Page(BaseClass.getDriver());
    }

    @When("user enters valid email {string} and password {string}")
    public void userEntersValidEmailAndPassword(String userEmail, String userPassword) {
       loginPage.enterValidEmailAndPassword(userEmail, userPassword);
    }

    @When("user clicks on login button")
    public void userClicksOnLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("user should be logged in successfully")
    public void userShouldBeLoggedInSuccessfully() {
        loginPage.userNavigateOnHomepage();
    }

}

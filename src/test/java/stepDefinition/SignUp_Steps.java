package stepDefinition;

import Base.BaseClass;
import Pages.Login_Page;
import Pages.SignUp_Page;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class SignUp_Steps {

    WebDriver driver;
    SignUp_Page signup_page;

    @Given("user is on signup page")
    public void userIsOnSignUpPage() {
        driver = BaseClass.getDriver();
        signup_page = new SignUp_Page(BaseClass.getDriver());
    }

    @Then("user able to see {string} on signup page")
    public void isSignUpTextDisplayed(String signupTextMessage) {
        signup_page.signupTextDisplayed(signupTextMessage);
    }

    @When("user enters valid name {string}")
    public void enterValidName(String name){
        signup_page.enterSignupName(name);
    }

    @And("user enters valid email {string}")
    public void enterValidEmail(String email){
        signup_page.enterSignupEmail(email);
    }

    @And("user clicks on signup button")
    public void clickOnSignupButton() throws InterruptedException {
        signup_page.clickSignUpButton();
        Thread.sleep(1000);
    }
    @Then("user should be signup in successfully")
    public void navigateOnSignupPage(){
        signup_page.signUpScreen();
    }

    @And("user should see {string} text")
    public void isAccountInfoTextDisplayed(String accountInfoText){
        signup_page.accountInfoTxt(accountInfoText);
    }

    @When("user selects marital status")
    public void selectMaritalOption(){
        signup_page.maritalCheckBox();
    }

    @And("name field should be pre-filled")
    public void preFilledNameField(){
        String actualNameValue = signup_page.getNameValue();
        Assert.assertEquals(actualNameValue, "Tester" );
    }
    @And("email field should be pre-filled")
    public void preFilledEmailField(){
        String actualEmailValue = signup_page.getEmailValue();
        Assert.assertEquals(actualEmailValue, "Tester06@yopmail.com" );
    }

    @When("user select day {int}, month {int} and year {int}")
    public void selectDateOfBirth(int days, int months, int years){
        signup_page.selectDOB(days, months, years);
    }

    @And("user selects the newsletter checkbox")
    public void selectNewsLetter(){
        signup_page.newsLetterCheckBox();
    }

    @And("user selects the special offers checkbox")
    public void specialOffersCheckBox(){
        signup_page.specialOffersCheckBox();
    }

}

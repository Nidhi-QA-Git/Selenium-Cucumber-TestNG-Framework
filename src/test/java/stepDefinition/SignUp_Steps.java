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

    @And("name field should be pre-filled with {string} name")
    public void preFilledNameField(String prefilledName) {
        String actualNameValue = signup_page.getNameValue();

        System.out.println("Expected Name: " + prefilledName);
        System.out.println("Actual Name: " + actualNameValue);

        Assert.assertEquals(actualNameValue, prefilledName);
    }

    @And("email field should be pre-filled with {string} email")
    public void preFilledEmailField(String prefilledEmail){
        String actualEmailValue = signup_page.getEmailValue();
        Assert.assertEquals(actualEmailValue, prefilledEmail );

    }

    @And("user enters strong password {string}")
    public void enterStrongPassword(String password){
        signup_page.setPassword(password);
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

    @And("user should see {string}")
    public void isAddressTextDisplayed(String addressTxt){
        signup_page.addressText(addressTxt);
    }

    @When("user enter firstname {string}")
    public void enterFirstName(String firstName){
        signup_page.userFirstName(firstName);
    }

    @And("user enter lastname {string}")
    public void enterLastName(String lastName){
        signup_page.userLastName(lastName);
    }

    @And("user enter company name {string}")
    public void enterCompanyName(String companyName){
        signup_page.userCompanyName(companyName);
    }
    @Then("user fill address {string}")
    public void enterUserAddress(String address ){
        signup_page.userAddress(address);
    }

    @And("user select country name {string}")
    public void selectCountry(String countryName){
        signup_page.countryName(countryName);
    }
    @And("user enter state name {string}")
    public void enterState(String state){
        signup_page.stateName(state);
    }
    @And("user enter city name {string}")
    public void enterCityName(String cityName ){
        signup_page.cityName(cityName);
    }
    @And("user enter zipcode {string}")
    public void enterZipCode(String zipcode){
        signup_page.zipCode(zipcode);
    }
    @And("user enter mobile number {string}")
    public void enterMobileNumber(String phoneNumber){
        signup_page.mobileNumber(phoneNumber);
    }
    @Then("user clicks on create account button")
    public void clicksOnCreateButton(){
        signup_page.createAccountBtn();
    }


}

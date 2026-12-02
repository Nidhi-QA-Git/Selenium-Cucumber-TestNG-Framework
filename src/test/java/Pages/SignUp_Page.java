package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class SignUp_Page {

    WebDriver driver;
    public SignUp_Page(WebDriver driver){
        this.driver = driver;
    }

    By signupTxt = By.xpath("//h2[text()='New User Signup!']");
    By signupName = By.xpath("//input[@data-qa = 'signup-name']");
    By signupEmail = By.xpath("//input[@data-qa = 'signup-email']");
    By signupbtn = By.xpath("//button[@data-qa='signup-button']");
    By accountInformationText = By.xpath("//h2[contains(.,'Enter Account Information')]");
    By maritalOption = By.xpath("//div[@id = 'uniform-id_gender2']");
    By nameField = By.id("name");
    By emailField = By.id("email");
    By dayDropdown = By.xpath("//select[@id='days']");
    By monthDropdown = By.xpath("//select[@id='months']");
    By yearDropdown = By.xpath("//select[@id='years']");
    By newsletterChk = By.id("newsletter");
    By specialOffers = By.xpath("//input[@id='optin']");



    public void signupTextDisplayed(String signupTextMessage) {
       String actualTxt =  driver.findElement(signupTxt).getText();
       Assert.assertEquals(actualTxt, signupTextMessage );
    }

    public void enterSignupName(String name){
        driver.findElement(signupName).sendKeys(name);
    }

    public void enterSignupEmail(String email){
        driver.findElement(signupEmail).sendKeys(email);
    }

    public void clickSignUpButton(){
        driver.findElement(signupbtn).click();
    }

    public void signUpScreen(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement accountInfo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(accountInformationText)
        );
        Assert.assertTrue(accountInfo.isDisplayed());
    }

    public void accountInfoTxt(String expectedText) {
        String actualText = driver.findElement(accountInformationText).getText();
        Assert.assertEquals(actualText, expectedText);
    }

    public void maritalCheckBox(){
        driver.findElement(maritalOption).click();
    }

    public String getNameValue() {
        return driver.findElement(nameField).getAttribute("value");
    }

    public String getEmailValue() {
        return driver.findElement(emailField).getAttribute("value");
    }

    public void selectDOB(int day, int month, int year){
        Select selectDay = new Select(driver.findElement(dayDropdown));
        selectDay.selectByValue(String.valueOf(day));

        Select selectMonth = new Select(driver.findElement(monthDropdown));
        selectMonth.selectByValue(String.valueOf(month));

        Select selectYear = new Select(driver.findElement(yearDropdown));
        selectYear.selectByValue(String.valueOf(year));
    }

    public void newsLetterCheckBox(){
        driver.findElement(newsletterChk).click();
    }

    public void specialOffersCheckBox(){
        driver.findElement(specialOffers).click();
    }
}

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Login_Page {

    WebDriver driver;

    public Login_Page(WebDriver driver){
        this.driver = driver;
    }

    By email = By.name("email");
    By password = By.name("password");
    By loginBtn = By.cssSelector("button[data-qa='login-button']");



    public void enterValidEmailAndPassword(String userEmail, String userPassword){
        driver.findElement(email).sendKeys(userEmail);
        driver.findElement(password).sendKeys(userPassword);
    }

    public void clickLoginButton(){
        driver.findElement(loginBtn).click();
    }

    public void userNavigateOnHomepage(){
        String homePageTitle = driver.getTitle();
        System.out.println(homePageTitle);

        Assert.assertEquals(homePageTitle,
                "Automation Exercise");
    }

}

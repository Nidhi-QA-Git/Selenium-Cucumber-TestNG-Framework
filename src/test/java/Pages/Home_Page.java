package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Home_Page {

    WebDriver driver;
    public Home_Page(WebDriver driver){
        this.driver = driver;
    }

    By homeOption = By.cssSelector("a[href='/']");
    By productsOption = By.cssSelector("a[href='/products']");
    By cartOption = By.cssSelector("a[href='/view_cart']");
    By logout = By.cssSelector("a[href='/logout']");
    By deleteAccount = By.cssSelector("a[href='/delete_account']");
    By contactUs = By.cssSelector("a[href='/contact_us']");
    By testcases = By.cssSelector("a[href='/test_cases']");
    By apiTesting = By.cssSelector("a[href='/api_list']");
    By videoTutorial = By.xpath("//a[contains(text(),'Video Tutorials')]");
    By logo = By.xpath("//img[@alt='Website for automation practice']");



    public void verifyApplicationLogo(){
        driver.findElement(logo).isDisplayed();
    }

    public void isAllNavigationLinkDisplayed(){
        driver.findElement(productsOption).isDisplayed();
        driver.findElement(cartOption).isDisplayed();
        driver.findElement(logout).isDisplayed();
        driver.findElement(deleteAccount).isDisplayed();
        driver.findElement(apiTesting).isDisplayed();
        driver.findElement(testcases).isDisplayed();
        driver.findElement(contactUs).isDisplayed();
        driver.findElement(videoTutorial).isDisplayed();
    }

    public void isProductsOptionClickable(){
        boolean products = driver.findElement(productsOption).isDisplayed();
        Assert.assertTrue(products, " Products");
    }

    public void isLogoutOptionClickable(){
        boolean AccountLogout = driver.findElement(logout).isDisplayed();
        Assert.assertTrue(AccountLogout,"Logout");
    }

    public void isDeleteOptionClickable(){
        boolean AccountDelete = driver.findElement(deleteAccount).isDisplayed();
        Assert.assertTrue(AccountDelete,"cart");
    }

    public void isCartOptionClickable(){
        boolean cart = driver.findElement(cartOption).isDisplayed();
        Assert.assertTrue(cart,"cart");
    }

    public void isContactUsOptionClickable(){
        boolean contactus = driver.findElement(contactUs).isDisplayed();
        Assert.assertTrue(contactus,"Contact us");
    }

    public void isTestcasesOptionClickable(){
        boolean testCases = driver.findElement(testcases).isDisplayed();
        Assert.assertTrue(testCases,"Test Cases");
    }

    public void isApiTestingClickable(){
        boolean apitesting = driver.findElement(apiTesting).isDisplayed();
        Assert.assertTrue(apitesting,"Api Testing");
    }

    public void isVideoTutorialOptionClickable(){
        boolean videoTutorials = driver.findElement(videoTutorial).isDisplayed();
        Assert.assertTrue(videoTutorials,"Video Tutorials");
    }


}

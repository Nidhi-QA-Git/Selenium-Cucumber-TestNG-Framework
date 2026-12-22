package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
    By womenCategory = By.xpath("//a[@href='#Women']");
    By topsCategory = By.xpath("//div[@id='Women']//a[@href='/category_products/2']");
    By viewProduct = By.xpath("//div[@class='choose']//a[@href='/product_details/1']");
    By addToCartProduct = By.xpath("//a[@data-product-id = '1']");
    By viewCart = By.xpath("//a[@href = '/view_cart']");
    By menCategory = By.xpath("//a[@href='#Men']");
    By kidsCategory = By.xpath("//a[@href='#Kids']");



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

    public void chooseWomenUnderCategory(){
        driver.findElement(womenCategory).click();
    }

    public void chooseTopsSection(){
        driver.findElement(topsCategory).click();
    }

    public void viewProductDetails(){
        driver.findElement(viewProduct).click();
    }

    public void addToCartProducts(){
        driver.findElement(addToCartProduct).click();
    }

    public void viewCartLink(){
        driver.findElement(viewCart).click();
    }

    public void viewCartPageNavigation(){
        String viewCartPageTitle = driver.getTitle();
        System.out.println(viewCartPageTitle);
    }
}

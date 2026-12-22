package stepDefinition;

import Base.BaseClass;
import Pages.Home_Page;
import Pages.Login_Page;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

public class Home_Steps {
    WebDriver driver;
    BaseClass baseClass;

    Home_Page home_page;
    Login_Page login_page;

    public void initializeHomePage() {
        driver = BaseClass.getDriver();
        System.out.println("Driver: " + driver);

        home_page = new Home_Page(driver);
        login_page = new Login_Page(driver);

        System.out.println("Login Page: " + login_page);
        System.out.println("Home Page: " + home_page);
    }

    @And("user navigate on home page")
    public void UserIsOnHomePage() {
        initializeHomePage();
        login_page.userNavigateOnHomepage();
    }

    @And("user able to see website logo")
    public void IsWebsiteLogoDisplayed(){
        home_page.verifyApplicationLogo();
    }

    @Then("user able to see all navigation menu link")
    public void IsAllNavigationLinkDisplays(){
        home_page.isAllNavigationLinkDisplayed();
    }

    @Then("user able to clicks products navigation menu link")
    public void isProductsOptionClickable(){
        home_page.isProductsOptionClickable();
    }

    @Then("user able to clicks cart navigation menu link")
    public void isCartOptionClickable(){
        home_page.isCartOptionClickable();
    }

    @Then("user able to clicks logout navigation menu link")
    public void isLogoutOptionClickable(){
        home_page.isLogoutOptionClickable();
    }

    @Then("user able to clicks delete account navigation menu link")
    public void isDeleteAccountOptionClickable(){
        home_page.isDeleteOptionClickable();
    }

    @Then("user able to clicks contact us navigation menu link")
    public void IsContactUsLinkWorking(){
        home_page.isContactUsOptionClickable();
    }

    @Then("user able to clicks test cases navigation menu link")
    public void IsTestCasesLinkWorking(){
        home_page.isTestcasesOptionClickable();
    }

    @Then("user able to clicks api testing navigation menu link")
    public void IsApiTestingLinkWorking(){
        home_page.isApiTestingClickable();
    }

    @Then("user able to clicks video tutorials navigation menu link")
    public void IsVideoTutorialsLinkWorking(){
        home_page.isVideoTutorialOptionClickable();
    }

    @Then("user clicks on women option under category section")
    public void chooseWomenCategory(){
        home_page.chooseWomenUnderCategory();
    }

    @And("user clicks on tops field")
    public void clickOnTopsSection(){
        home_page.chooseTopsSection();
    }

    @Then("user clicks on view product option")
    public void viewProductLink(){
        home_page.viewProductDetails();
    }

    @And("user add to cart the products")
    public void addToCartProducts(){
        home_page.addToCartProducts();
    }

    @And("user clicks on view cart link")
    public void clickOnViewCartLink(){
        home_page.viewCartLink();
    }

    @And("user navigate on view cart page")
    public void userIsOnViewCartPage(){
        home_page.viewCartPageNavigation();
    }



}

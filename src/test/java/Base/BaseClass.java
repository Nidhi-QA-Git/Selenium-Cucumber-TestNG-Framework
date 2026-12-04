package Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import static java.lang.reflect.Array.set;

public class BaseClass {

//    public static WebDriver driver;
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

//    @BeforeMethod
    public void setup(){

        driver.set(new ChromeDriver());
        driver.get().manage().window().maximize();
        driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get().get("https://automationexercise.com/login");
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

//    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.get().quit();
            driver.remove();
        }
    }

}

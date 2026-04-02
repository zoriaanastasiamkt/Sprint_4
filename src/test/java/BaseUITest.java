import Pages.MainPage;
import Pages.OrderPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class BaseUITest {
    WebDriver driver;
    MainPage mainPage;
    OrderPage orderPage;

    // Открываем браузер

//    @Before
//    public void setUpBrowser() {
//            driver = new FirefoxDriver();
//            WebDriverManager.firefoxdriver().setup();
//            mainPage = new MainPage(driver);
//            orderPage = new OrderPage(driver);
//        }
    @Before
    public void setUpBrowser() {
        String browser  = System.getProperty("browser", "chrome");
        if (browser.equals("chrome")) {
            setUpBrowserChrome();
        } else if  (browser.equals("firefox")){
            setUpBrowserFirefox();
        }
    }

    public void setUpBrowserChrome() {
        driver = new ChromeDriver();
        WebDriverManager.chromedriver().setup();
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
    }

    public void setUpBrowserFirefox() {
        driver = new FirefoxDriver();
        WebDriverManager.firefoxdriver().setup();
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
    }


    //Закрываем браузер

    @After
    public void tearDownBrowser(){
        driver.quit();

    }
}

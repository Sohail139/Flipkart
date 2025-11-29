package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
         WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

       // System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 
        

        driver = new ChromeDriver(options);
        driver.get("https://www.flipkart.com/");

        driver.manage().window().maximize();
    }
    @Test(enabled = true)
     public void testCase01(){

        System.out.println("Begin the test case 01");
        driver.get("https://www.flipkart.com/");
        WebElement wahingMachineText = driver.findElement(By.xpath("//input[@name='q']"));
        Wrappers.searchBox(driver,wahingMachineText,"Washing Machine");
        WebElement popularitybtn = driver.findElement(By.xpath("//div[contains(text(),'Popularity')]"));
        Wrappers.clickAnElement(driver,popularitybtn);
        List<WebElement> starRatings = driver.findElements(By.xpath("//span[@id='productRating_LSTWMNGATRJH82GPXWZTVEQKP_WMNGATRJH82GPXWZ_']"));
        Wrappers.ratingOfElements(starRatings,4.0);

    }
    @Test(enabled = true)
    public void testCase02(){
        System.out.println("Begin test case 02");
        driver.get("https://www.flipkart.com/");
        WebElement iphoneSearch = driver.findElement(By.xpath("//input[@name='q']"));
        Wrappers.searchBox(driver,iphoneSearch,"iphone");
        List<WebElement> productCard = driver.findElements(By.xpath("//div[@class='tUxRFH']"));
        Wrappers.titleDiscount(productCard,8);

    }
    @Test(enabled = true)
public void testCase03(){
    System.out.println("Begin test case 03");
    driver.get("https://www.flipkart.com/");
    
    // search "Coffee Mug"
    WebElement coffeeMugSearch = driver.findElement(By.xpath("//input[@name='q']"));
    Wrappers.searchBox(driver, coffeeMugSearch, "Coffee Mug");

    // click on 4★ & above filter
    WebElement fourStarFilter = driver.findElement(By.xpath("//div[text()='4★ & above']"));
    Wrappers.clickAnElement(driver, fourStarFilter);

    // wait for products to load
    try { Thread.sleep(3000); } catch (InterruptedException e) {}

    // get all product cards
    List<WebElement> productCards = driver.findElements(By.xpath("//div[@class='_4WELSP']"));

    // create list of product details with reviews
    List<String[]> productDetails = new ArrayList<>();

    for(WebElement product : productCards){
        try{
            String title = product.findElement(By.xpath(".//a[@class='wjcEIp']")).getText();
            String reviewsText = product.findElement(By.xpath(".//span[contains(text(),'Ratings')]")).getText();
            String imgUrl = product.findElement(By.xpath(".//img")).getAttribute("src");

            // extract number of reviews
            int reviews = 0;
            try{
                reviews = Integer.parseInt(reviewsText.replaceAll("[^0-9]", ""));
            } catch(Exception e){}

            productDetails.add(new String[]{title, imgUrl, String.valueOf(reviews)});
        }catch(Exception e){
            // skip if element not found
        }
    }

    // sort by number of reviews descending
    productDetails.sort((a,b) -> Integer.parseInt(b[2]) - Integer.parseInt(a[2]));

    // print top 5
    System.out.println("Top 5 Coffee Mugs (4★ & above) by reviews:");
    for(int i=0; i<Math.min(5, productDetails.size()); i++){
        System.out.println("Title: " + productDetails.get(i)[0]);
        System.out.println("Image URL: " + productDetails.get(i)[1]);
        System.out.println("Reviews: " + productDetails.get(i)[2]);
        System.out.println("---------------------------");
    }
}


    


    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}
package demo;
import org.testng.Assert;
import java.util.logging.Logger;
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
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Level;
import demo.wrappers.Wrappers;

public class TestCases  {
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

       
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }
        @Test 
    public void testCase01() throws InterruptedException{

        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        Thread.sleep(2000);

        WebElement name = driver.findElement(By.xpath("//input[@type='text']"));
        Thread.sleep(2000);

        name.sendKeys("Crio Learner");

        WebElement sc = driver.findElement(By.xpath("//textarea[@class='KHxj8b tL9Q4c']"));
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());

        sc.sendKeys("I want to be the best QA Engineer! " + timestamp.getTime());
       driver.findElement(By.xpath("//*[text()='0 - 2']")).click();
              
driver.findElement(By.xpath("//*[text()='Java']")).click();
driver.findElement(By.xpath("//*[text()='Selenium']")).click();
driver.findElement(By.xpath("//*[text()='TestNG']")).click();

Thread.sleep(1000);

driver.findElement(By.xpath("//div[@role='listbox']")).click();

Thread.sleep(1000);

driver.findElement(By.xpath("(//span[text()='Ms'])[2]")).click();
      
        Thread.sleep(2000);

        LocalDate targetDate = LocalDate.now().minusDays(7);

        String formattedDate = targetDate.getMonthValue() + "/" +
                       targetDate.getDayOfMonth() + "/" +
                       targetDate.getYear();

    WebElement date = driver.findElement(By.xpath("//input[@type='date']"));
    date.sendKeys(formattedDate);

    List<WebElement> time = driver.findElements(By.xpath("//input[@type='number']"));        time.get(0).sendKeys("07");
        time.get(1).sendKeys("30");
               Thread.sleep(2000);


    WebElement sbnbtn = driver.findElement(By.xpath("//span[text()=\"Submit\"]"));
    sbnbtn.click();
    Thread.sleep(2000);
    WebElement sucs = driver.findElement(By.xpath("//div[@class='vHW8K']"));
    String scs= sucs.getText();
    Logger.getLogger(TestCases.class.getName()).info(scs);
    Assert.assertTrue(scs.contains("Thanks for your response, Automation Wizard!"));        
    }


    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}
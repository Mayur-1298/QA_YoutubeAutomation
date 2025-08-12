package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.google.common.base.Strings;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider { // Lets us read the data
        ChromeDriver driver;

        // @Test(priority=1,enabled=true)
        // public void testCase01() throws InterruptedException{
        // driver.get("https://www.youtube.com/");
        // String currentURL= driver.getCurrentUrl();
        // Assert.assertTrue(currentURL.contains("youtube"), "URL does not match");
        // WebElement aboutElement =
        // driver.findElement(By.xpath("//a[contains(text(),'About')]"));
        // // aboutElement.click();
        // Wrappers.clickOnElement(driver, aboutElement);
        // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // WebElement aboutTextElement = wait.until(
        // ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Our
        // mission')]")));

        // String aboutText = aboutTextElement.getText();
        // System.out.println("About Text: " + aboutText);
        // //String aboutText= driver.findElement(By.xpath("//p[contains(text(),'Our
        // mission')]")).getText();

        // Assert.assertTrue(aboutText.contains("Our mission is to give everyone a voice
        // and show them the world"),
        // "Expected text does not match the actual text");

        // System.out.println("About Text: " + aboutText);

        // }

        @Test(priority = 1, enabled = true)
        public void testCase01() {
                driver.get("https://www.youtube.com/"); // Ensure we start on homepage

                String currentURL = driver.getCurrentUrl();
                Assert.assertTrue(currentURL.contains("youtube"), "URL does not match");

                WebElement aboutElement = driver.findElement(By.xpath("//a[contains(text(),'About')]"));
                aboutElement.click(); // Use direct click here for testing
                
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("ytabout__content")));
                // Scrolling the page till the message is visible
                driver.executeScript("arguments[0].scrollIntoView(true)", driver.findElement(By.className("ytabout__content")));
                //Fetching the message from page.
                WebElement message = driver.findElement(By.className("ytabout__content"));
                //Printing the About message
                System.out.println("Message on About Page:-");
                System.out.println(message.getText());

                // Wait for navigation to About page
                
                wait.until(ExpectedConditions.urlContains("about"));

                WebElement aboutTextElement = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                By.xpath("//p[contains(text(),'Our mission')]")));

                String aboutText = aboutTextElement.getText();
                System.out.println("About Text: " + aboutText);

                Assert.assertTrue(
                                aboutText.contains("Our mission is to give everyone a voice and show them the world"),
                                "Expected text does not match the actual text");
        }

        @Test(priority = 2, enabled = true)
        public void testCase02() throws InterruptedException {

                Thread.sleep(3000);
                // WebElement moviesEle= driver.findElement(By.xpath("//a[@title='Movies']"));
                // Wrappers.clickOnElement(driver, moviesEle);
                // Thread.sleep(3000);
                Wrappers.selectExplore(driver, "Movies");
                WebElement scrollNext = driver.findElement(By.xpath("//button[@aria-label='Next']"));
                int maxCount = 10;
                for (int i = 0; i < maxCount; i++) {
                        if (scrollNext.isDisplayed())
                                // Wrappers.clickOnElement(driver, scrollNext);
                                scrollNext.click();
                        else
                                break;
                }
                Thread.sleep(3000);
                WebElement lastElementP = driver.findElement(By.xpath("(//ytd-grid-movie-renderer[last()])"));
                String movieCategory = lastElementP
                                .findElement(By.xpath(".//span[contains(@class,'grid-movie-renderer-metadata')]"))
                                .getText();
                String adultCriteria = lastElementP.findElement(By.xpath(".//div[contains(@aria-label,'A')]"))
                                .getText();
                System.out.println(movieCategory + adultCriteria);
                SoftAssert softassert = new SoftAssert();

                softassert.assertTrue(adultCriteria.contains("A") || adultCriteria.contains("U/A"),
                                "Different Rating found: " + adultCriteria);
                softassert.assertTrue(movieCategory.contains("Comedy")
                                || movieCategory.contains("Animation")
                                || movieCategory.contains("Drama"), "None of the category matches: " + movieCategory);

        }

        @Test(priority = 3, enabled = true)
        public void testCase03() throws InterruptedException {

                Wrappers.selectExplore(driver, "Music");
                WebElement album = driver.findElement(By.xpath(
                                "//span[contains(text(),\"India's Biggest Hits\")]/ancestor::div[@id='dismissible']//ytd-rich-item-renderer[4]"));
                System.out.println(album.getText());
                String totalSongs = album.findElement(By.xpath(".//div[@class='badge-shape-wiz__text']")).getText()
                                .replaceAll("[^0-9]", "");
                int totalSongsNos = Integer.parseInt(totalSongs);
                SoftAssert softAssert = new SoftAssert();
                softAssert.assertTrue(totalSongsNos <= 51, "Total songs are greater than 50: " + totalSongs);
                softAssert.assertAll();
                System.out.println("End Testcase03");

        }

        @Test(priority = 4, enabled = true)
        public void testCase04() throws InterruptedException {

                Wrappers.selectExplore(driver, "News");
                List<WebElement> titlesAndHeaders = driver.findElements(By.xpath(
                                "//span[contains(text(),'Latest news posts')]/ancestor::div[@id='dismissible']//ytd-rich-item-renderer"));
                int sum = 0;
                for (int i = 0; i < 3; i++) {
                        WebElement req = titlesAndHeaders.get(i);
                        WebElement header = req.findElement(By.xpath(".//div[@id='author']"));
                        WebElement body = req.findElement(By.xpath(".//div[@id='post-text']"));
                        System.out.println("Header: " + header.getText());
                        System.out.println("Body: " + body.getText());
                        int likes = Integer.parseInt(
                                        req.findElement(By.xpath(".//span[@id='vote-count-middle']")).getText());
                        sum += likes;
                }
                System.out.println("LikeSum: " + sum);
        }

        @Test(priority = 5, enabled = true)
        public void testCase05() throws InterruptedException {

                List<String> searchList = new ArrayList<>();
                searchList.add("Movies");
                searchList.add("Music");
                searchList.add("Games");
                searchList.add("India");
                searchList.add("UK");
                Thread.sleep(2000);
                WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Search']"));
                Thread.sleep(2000);
                for (String s : searchList) {
                        long sum = 0;
                        searchBox.sendKeys(s);
                        Actions actions = new Actions(driver);
                        actions.sendKeys(Keys.ENTER).perform();
                        Thread.sleep(3000);
                        List<WebElement> videoList = driver
                                        .findElements(By.xpath("//div[@id='contents']//ytd-video-renderer"));
                        System.out.print(s);
                        int videoCount = 0;
                        for (WebElement wb : videoList) {
                                String viewCount = wb
                                                .findElement(By.xpath(".//span[contains(@class,'inline-metadata')][1]"))
                                                .getText();
                                long viewCounts = Wrappers.addCountViews(viewCount);
                                sum += viewCounts;
                                videoCount++;
                                if (sum > 100000000) {
                                        System.out.println(" :Total sum of views greater than 10Cr: " + sum);
                                        System.out.println("videoCount: " + videoCount);
                                        break;

                                }
                        }
                        searchBox.clear();
                }

        }

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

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

        @BeforeMethod
        public void goToHomePage() {
                driver.get("https://www.youtube.com/");
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}
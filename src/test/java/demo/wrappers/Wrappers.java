package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public static void clickOnElement(ChromeDriver driver, WebElement element){
        try{
            WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(element));
            JavascriptExecutor js= (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);

        }catch(Exception e){
            e.printStackTrace();
        }
    } 

    public static long addCountViews(String s) {
       
       if (s == null || s.isEmpty()) {
        return 0;
    }

    // Remove the word "views" and trim extra spaces
     String value = s.toUpperCase().replace("VIEWS", "").trim();

    try {
        if (value.endsWith("M")) {
            return (long) (Double.parseDouble(value.replace("M", "").trim()) * 1_000_000);
        } else if (value.endsWith("K")) {
            return (long) (Double.parseDouble(value.replace("K", "").trim()) * 1_000);
        } else {
            // Remove commas for plain numbers
            return Long.parseLong(value.replace(",", "").trim());
        }
    } catch (NumberFormatException e) {
        System.out.println("Could not parse view count: " + value);
        return 0;
    }


    }

    public static void selectExplore(ChromeDriver driver,String title) throws InterruptedException{
        Thread.sleep(2000);
        List<WebElement> list= driver.findElements(By.xpath(
            "//yt-formatted-string[contains(text(),'Explore')]/following::ytd-guide-entry-renderer//a"));
            for(WebElement required:list){
                String actualTitle=required.getAttribute("title");
                if(title.equalsIgnoreCase(actualTitle)){
                    required.click();
                    Thread.sleep(3000);
                    System.out.println("Title matches the actual value");
                }
                 
            }
    }
}

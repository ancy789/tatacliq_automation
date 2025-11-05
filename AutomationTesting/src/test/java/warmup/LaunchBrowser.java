package warmup;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.Set;
import java.util.concurrent.TimeUnit;
//import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchBrowser {

	public static void main(String[] args) {
		
		//WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.tatacliq.com/");
		String url = driver.getCurrentUrl();
		System.out.println("Page url is : "+ url);
		String title = driver.getTitle();
		System.out.println("Page Title is : "+ title);
		//String pageSource = driver.getPageSource();
		//System.out.println("Page source : "+ pageSource);
		try {
            
            By noThanksButtonLocator = By.xpath("//*[@id=\"moe-dontallow_button\"]"); 
            WebElement noThanksButton = wait.until(
                ExpectedConditions.elementToBeClickable(noThanksButtonLocator)
            );
            noThanksButton.click();
            System.out.println("Clicked 'No, Thanks' to dismiss the subscription popup.");

        } 
		catch (Exception e)
		{
          
            System.out.println("Subscription popup was not found or could not be dismissed: " + e.getMessage());
        }
    
		WebElement searchelement = driver.findElement(By.xpath("//*[@id=\"search-text-input\"]"));
		searchelement.sendKeys("watches");	
		searchelement.sendKeys(Keys.ENTER);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));
		
		WebElement watchelement = driver.findElement(By.xpath("//*[@id=\"ProductModule-MP000000026546356\"]/a/div"));
		watchelement.click();
		
		String parentWindow = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();

        // Loop through handles and switch to the new one
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);
                System.out.println("Switched to new window: " + driver.getTitle());
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 800)");
		
	    WebElement buyelement = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div/div[1]/div[2]/div[8]/div[1]/div/div"));
		buyelement.click();
		//driver.quit();

	}
        }
	}
}
        



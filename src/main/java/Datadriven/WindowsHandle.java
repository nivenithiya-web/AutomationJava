package Datadriven;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowsHandle {

    public static void main(String[] args) {

    	System.setProperty("webdriver.chrome.Driver", "C:\\Users\\nivethitha\\Desktop\\selenium\\driver.exe");
    	WebDriver driver= new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Step 1: Go to URL
        driver.get("https://the-internet.herokuapp.com");

        // Save the original parent window
        String originalParent = driver.getWindowHandle();
        System.out.println(" originalParent Text: " + originalParent);

        // Step 2: Click "Multiple Windows"
        driver.findElement(By.linkText("Multiple Windows")).click();

        // Save the window where "Click Here" button is present
        String clickHereWindow = driver.getWindowHandle();
        System.out.println("clickHereWindow Window Text: " + clickHereWindow);
        // Step 3: Click "Click Here" (opens child window)
        driver.findElement(By.linkText("Click Here")).click();

        // Step 4: Switch to child window and get text
        Set<String> allWindows = driver.getWindowHandles();
        for (String w : allWindows) {
            if (!w.equals(originalParent) && !w.equals(clickHereWindow)) {
                driver.switchTo().window(w);
                String childText = driver.findElement(By.cssSelector(".example h3")).getText();
                System.out.println("Child Window Text: " + childText);
            }
        }

        // Step 5: Switch back to window where "Click Here" was present
        driver.switchTo().window(clickHereWindow);
        String clickHerePageText = driver.findElement(By.cssSelector(".example h3")).getText();
        System.out.println("Click-Here Page Text: " + clickHerePageText);

        // Step 6: Switch back to original parent window & get title
        driver.navigate().back();
   
        

        
    }
}

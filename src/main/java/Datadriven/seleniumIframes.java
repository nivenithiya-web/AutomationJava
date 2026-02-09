package Datadriven;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumIframes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.Driver", "C:\\Users\\nivethitha\\Desktop\\selenium\\driver.exe");
    	WebDriver driver= new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Step 1: Go to URL
        driver.get("https://www.tutorialspoint.com/selenium/practice/frames.php");
      WebElement frame1=  driver.findElement(By.xpath("(//iframe[@src='new-tab-sample.php'])[1]"));
      driver.switchTo().frame(frame1);
     String text= driver.findElement(By.tagName("h1")).getText();
     
      //  driver.findElement(By.linkText("Selenium Tutorial")).click();
    System.out.println("textprint:"+ text );
        driver.switchTo().defaultContent();
        WebElement frame2=  driver.findElement(By.xpath("(//iframe[@src='new-tab-sample.php'])[2]"));
        driver.switchTo().frame(frame2);
        String text2= driver.findElement(By.tagName("h2")).getText();
        System.out.println("frame2text:"+ text2);
        		
	}

}

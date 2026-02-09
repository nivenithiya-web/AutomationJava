package Datadriven;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouseactions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.Driver", "C:\\Users\\nivethitha\\Desktop\\selenium\\driver.exe");
    	WebDriver driver= new ChromeDriver();
    	driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    
    
    	 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
    	 Actions action =new Actions(driver);
    WebElement	mouse = driver.findElement(By.id("mousehover"));
    JavascriptExecutor js = (JavascriptExecutor)driver;
	 js.executeScript("arguments[0].scrollIntoView(true);", mouse);
	 Thread.sleep(5000);
	 
    	 action.moveToElement(mouse).perform();
    	 WebElement	childmenu = driver.findElement(By.linkText("Reload"));
    	 action.moveToElement(childmenu).click().build().perform();
    	 
    	

	}

}

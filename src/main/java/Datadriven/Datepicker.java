package Datadriven;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Datepicker {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.Driver", "C:\\Users\\nivethitha\\Desktop\\selenium\\driver.exe");
    	WebDriver driver= new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html?m=1");
    	driver.findElement(By.id("datepicker")).click();
    	
    	String expectedMonthYear = "August 2026";
    	String expecteddate = "28";
    	
    
    	while(true) 
    	{
    	WebElement Next= driver.findElement(By.xpath("//a[@title='Next']"));
    	Thread.sleep(30);
    	Next.click();
    	String MonthandYear= driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
    	if(MonthandYear.equals(expectedMonthYear))
    	{
    		break;
    	}
    	}
    List<WebElement> alldate = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
 
    for(WebElement date: alldate)
    {
    	if (date.getText().equalsIgnoreCase(expecteddate))
    			{
    				date.click();
    			}
    }
    	
    	
    
    	
	}

	

}

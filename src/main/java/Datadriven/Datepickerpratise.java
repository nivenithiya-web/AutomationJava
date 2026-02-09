package Datadriven;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Datepickerpratise {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.Driver", "C:\\Users\\nivethitha\\Desktop\\selenium\\driver.exe");
    	WebDriver driver= new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	driver.get("https://www.tutorialspoint.com/selenium/practice/date-picker.php");
    	driver.findElement(By.id("datetimepicker1")).click();
    	
    	String expectedYear = "2024";
    	String expecteddate = "10";
    	WebElement Monthdropdown= driver.findElement(By.xpath("(//select[@aria-label='Month'])[1]"));
    	Monthdropdown.click();
    	Select select =new Select(Monthdropdown);
    	select.selectByVisibleText("December");
    while(true)
    	{
    	WebElement Yearselection=driver.findElement(By.xpath("(//span[@class='arrowDown'])[1]"));

    	Yearselection.click();
    	//driver.findElement(By.xpath("(/html/body/div[2]/div[1]/div/div/div/input"));
  
    	WebElement YearDispalyed =driver.findElement(By.xpath("(//input[@aria-label='Year'])[1]"));
    	
    	String StringYearDispalyed=YearDispalyed.getAttribute("value");
    	 System.out.println(" originalParent Text: " + StringYearDispalyed);	 
    	
    	if(StringYearDispalyed.equalsIgnoreCase(expectedYear))
    	{
    		break;
    	}
    	}
    	List<WebElement>allDate =driver.findElements(By.xpath("(//div[@class='dayContainer'])[1]//span[@class='flatpickr-day']"));
    	
    	for (WebElement date: allDate)
    	{
    		if(date.getText().equalsIgnoreCase(expecteddate))
    		{
    			Thread.sleep(10);
        		date.click();
    		}
    		
    	}
    	
    	

	

}

	
	
}

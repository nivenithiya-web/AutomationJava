package Datadriven;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.Driver", "C:\\Users\\nivethitha\\Desktop\\selenium\\driver.exe");
    	WebDriver driver= new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    
    
    	 driver.get("https://the-internet.herokuapp.com/iframe");
    	 WebElement frame1=  driver.findElement(By.id("mce_0_ifr"));
    	 driver.switchTo().frame(frame1);
    	 driver.findElement(By.xpath("//body[@id='tinymce']")).sendKeys("Hello");
    	 
    	 
	}
	

}

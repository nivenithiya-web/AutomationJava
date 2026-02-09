package Datadriven;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {
	 public static void main(String[] args) {
	
	
	System.setProperty("webdriver.chrome.Driver", "C:\\Users\\nivethitha\\Desktop\\selenium\\driver.exe");
	WebDriver driver= new ChromeDriver();
	
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	
	
	
	
	
	driver.get("https://rahulshettyacademy.com/loginpagePractise");
	
	driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
	driver.findElement(By.id("password")).sendKeys("learning");
	driver.findElement(By.cssSelector("input[value='user']")).click();
	WebElement popup=driver.findElement(By.cssSelector("button[id='okayBtn']"));
	wait.until(ExpectedConditions.visibilityOf(popup));
			popup.click();
	
	
	WebElement dropdown=driver.findElement(By.cssSelector("select[class='form-control']"));
	dropdown.click();
	Select select= new Select(dropdown);
	select.selectByVisibleText("Consultant");
	
	driver.findElement(By.cssSelector("input[value='terms']")).click();
	driver.findElement(By.cssSelector("input[type='submit']")).click();

	
	
	
	 }

}

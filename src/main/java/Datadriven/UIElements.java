package Datadriven;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UIElements {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.Driver", "C:\\Users\\nivethitha\\Desktop\\selenium\\driver.exe");
    	WebDriver driver= new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    
    driver.get("https://rahulshettyacademy.com/AutomationPractice");
    
   WebElement checkboxselected=  driver.findElement(By.cssSelector("input[id='checkBoxOption3']"));
    checkboxselected.click();
    WebElement optionselected=  driver.findElement(By.cssSelector("label[for=honda]"));
	 String option =optionselected.getText();
	 System.out.println("Option selected" +option);
	 WebElement dropdown= driver.findElement(By.cssSelector("#dropdown-class-example"));
	 dropdown.click();
	 Select select= new Select(dropdown);
	 select.selectByVisibleText(option);
	 WebElement Textbox=  driver.findElement(By.cssSelector(" input[name='enter-name']"));
	 
	 Textbox.sendKeys(option);
	 WebElement Alert= driver.findElement(By.cssSelector("#alertbtn"));
	 Alert.click();
	String message= driver.switchTo().alert().getText();
	 System.out.println("Message Alert" +message);
	if(message.contains(option))
	{
		 System.out.println("Message contains" +option);
	}
	 WebElement autodropdown= driver.findElement(By.cssSelector("#autocomplete"));
	 autodropdown.sendKeys("ind");
	 
	List<WebElement> dropdownlists= driver.findElements(By.cssSelector(".ui-menu-item"));
	 System.out.println("dropdownlists" +dropdownlists);
	for(WebElement list: dropdownlists)
	{
		if(list.getText().equalsIgnoreCase("India"))
				
		{
			list.click();
			
			
			
			
		}
	}
	
	
	
	
	driver.quit();
	}
	

}

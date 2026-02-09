package Datadriven;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {

	public static void main(String[] args) {
		
	System.setProperty("webdriver.chrome.Driver", "C:\\Users\\nivethitha\\Desktop\\selenium\\driver.exe");
    WebDriver driver= new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    
    driver.get("https://rahulshettyacademy.com/AutomationPractice");
    
    JavascriptExecutor js= (JavascriptExecutor)driver;
    js.executeScript("window.scrollBy(0,500)");
   // js.executeScript("document.queryselector('.table-display').scrollTop=5000");
    
    
	List <WebElement> row= driver.findElements(By.xpath("//table[@class=\"table-display\"]//tbody/tr"));
	int rowsize=row.size();
	System.out.println("rowsize"+rowsize);
	
	List <WebElement> col= driver.findElements(By.xpath("//table[@class=\"table-display\"]//tbody//th"));
	int colsize=col.size();
	System.out.println("colsize"+colsize);
	
	String Rowtext=driver.findElement(By.xpath("//table[@class=\"table-display\"]//tbody//tr[3]")).getText();
	System.out.println("printing second row"+Rowtext);

	driver.close();
	}

	
	

}

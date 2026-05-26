import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleMavenProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();
		
		
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("parthi@gmail.com");
		
		WebElement pass = driver.findElement(By.id("pass"));
		pass.sendKeys("pass");
		
		WebElement login = driver.findElement(By.xpath("(//button[@type='submit'])[1]"));
		login.click();
		
		driver.quit();
		
		
	}

}

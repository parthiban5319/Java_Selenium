package org.day13_task;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {

	public static void main(String[] args) {
			
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();
		
			
		
		WebElement email = driver.findElement(By.id("email"));
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','Parthi@gmail.com')", email);
		
		WebElement pass = driver.findElement(By.id("pass"));
		js.executeScript("arguments[0].setAttribute('value', 'Parthi@1997')", pass);
		
		WebElement login = driver.findElement(By.xpath("//button[text()='Login']"));
		js.executeScript("arguments[0].click()",login);
		

	}

}

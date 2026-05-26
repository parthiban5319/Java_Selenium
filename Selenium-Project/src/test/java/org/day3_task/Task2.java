package org.day3_task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task2 {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement courses = driver.findElement(By.xpath("//a[text()='Courses ']"));
		
		Actions a = new Actions(driver);
		a.moveToElement(courses).perform();
		
		WebElement selenium = driver.findElement(By.xpath("(//a[text()='Selenium'])[1]"));
		a.moveToElement(selenium).click().perform();
		
		
	    driver.findElement(By.id("email")).sendKeys("parthi@gmail.com");
	    driver.findElement(By.id("pass")).sendKeys("parthi@1997");
	    driver.findElement(By.xpath("//button[text()='Login']")).click();
	    
	    driver.quit();
	}

}

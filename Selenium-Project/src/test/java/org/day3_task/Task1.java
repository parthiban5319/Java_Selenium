package org.day3_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Task1 {
	
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
		driver.manage().window().maximize();
		
		
		
	/*	
		FluentWait<WebDriver> f = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(1))
				.ignoring(Throwable.class);

		f.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@class='button button-orange'])[2]]")));
		
		*/
		
	
		WebElement source1 = driver.findElement(By.xpath("(//a[@class='button button-orange'])[5]"));
		WebElement destination1 = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
		
		Actions a = new Actions(driver);
		a.dragAndDrop(source1, destination1).perform();
		
		


		
		WebElement source2 = driver.findElement(By.xpath("(//a[@class='button button-orange'])[2]"));
		WebElement destination2 = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
		a.dragAndDrop(source2, destination2).perform();
		

		
		  WebElement source3 = driver.findElement(By.xpath("(//a[@class='button button-orange'])[4]"));
		  WebElement destination3 = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
		  a.dragAndDrop(source3, destination3).perform();
		  

		  
		  WebElement source4 =
		  driver.findElement(By.xpath("(//a[@class='button button-orange'])[6]"));
		  WebElement destination4 =
		  driver.findElement(By.xpath("//li[@class='placeholder']"));
		  a.dragAndDrop(source4, destination4).perform();
		 
		  	driver.quit();

	}

}

package org.day3_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Task5 {
	
	public static void main (String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.meesho.com/");
		driver.manage().window().maximize();
	
		
	/*	
		
		WebElement homeAndKitchen = driver.findElement(By.xpath("//span[text()='Home & Kitchen']"));
		
		Actions a = new Actions(driver);
		a.moveToElement(homeAndKitchen).perform();
		
		FluentWait<WebDriver>  f = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(20))
				.pollingEvery(Duration.ofSeconds(4))
				.ignoring(Throwable.class);
	f.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Home & Kitchen']")));
		
		
		
		f.until(ExpectedConditions.elementToBeClickable(By.xpath("(//p[text()='View All'])[1]")));

	
		
		WebElement viewAll = driver.findElement(By.xpath("(//p[text()='View All'])[1]"));
		a.moveToElement(viewAll).click().perform();
		
		*/
		
	}

}

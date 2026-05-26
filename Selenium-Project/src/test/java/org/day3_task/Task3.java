package org.day3_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		FluentWait<WebDriver> f1 = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(Throwable.class);
	f1.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Prime']")));
		
		WebElement prime = driver.findElement(By.xpath("//span[text()='Prime']"));
		Actions a = new Actions(driver);
		a.moveToElement(prime).perform();
		
		
		FluentWait<WebDriver> f2 = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(Throwable.class);
	f2.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='a-button-text']")));

		
		WebElement joinPrimeNow = driver.findElement(By.xpath("//a[@class='a-button-text']"));
		a.moveToElement(joinPrimeNow).click().perform();
		
		String title = driver.getTitle();
		System.out.println(title);
		
		
		
	}

}

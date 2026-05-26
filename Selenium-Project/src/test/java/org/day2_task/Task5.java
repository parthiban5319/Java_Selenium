package org.day2_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.icici.bank.in/");
			driver.manage().window().maximize();
			
			
			FluentWait<WebDriver> f = new FluentWait<WebDriver>(driver)
											.withTimeout(Duration.ofSeconds(20))
											.pollingEvery(Duration.ofSeconds(1))
											.ignoring(Throwable.class);
			
									f.until(ExpectedConditions.elementToBeClickable(By.className("input-content")));
									
			
			
			
			
			WebElement searchText = driver.findElement(By.className("input-content"));
			searchText.sendKeys("Education Loan");
			
			//incomplete
			
			
			
			
			
	}

}

package org.day3_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		FluentWait<WebDriver> f1 = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(1))
				.ignoring(Throwable.class);
	f1.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='b3wTlE']")));
		
		WebElement closePopUp= driver.findElement(By.xpath("//span[@class='b3wTlE']"));
		closePopUp.click();
		
		WebElement login = driver.findElement(By.xpath("//span[text()='Login']"));
		login.click();
		
		WebElement menTab = driver.findElement(By.xpath("//span[text()='Men']"));
		Actions a = new Actions(driver);
		a.moveToElement(menTab).click().perform();
		
		
		
		f1.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='Jeans']")));
		
		WebElement Jeans = driver.findElement(By.xpath("//a[@title='Jeans']"));
		a.moveToElement(Jeans).click().perform();
		
		
		

	}

}

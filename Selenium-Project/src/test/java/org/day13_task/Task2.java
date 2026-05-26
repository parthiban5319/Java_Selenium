package org.day13_task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://traininginomr.co.in/");
		driver.manage().window().maximize();
		
		FluentWait<WebDriver> f = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(1))
				.ignoring(Throwable.class);
		
		f.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Selenium Java']")));
		
		
		
		WebElement seleniumJavaText = driver.findElement(By.xpath("//span[text()='Selenium Java']"));

		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(false)",seleniumJavaText);
		Object value = js.executeScript("return arguments[0].innerText",seleniumJavaText);
		String text = (String)value;
		System.out.println(text);
		
		driver.quit();


		
		
	}

}

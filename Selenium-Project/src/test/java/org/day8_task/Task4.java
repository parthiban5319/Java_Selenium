package org.day8_task;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Task4 {

	public static void main(String[] args) throws AWTException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		FluentWait<WebDriver>  f = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(4))
				.ignoring(Throwable.class);
	f.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Hello, sign in']")));
		
		WebElement helloSignIn = driver.findElement(By.xpath("//span[text()='Hello, sign in']"));
		Actions a = new Actions(driver);
		a.moveToElement(helloSignIn).perform();
		
	
	f.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Sign in']")));
	
	
	WebElement signIn = driver.findElement(By.xpath("//span[text()='Sign in']"));
	signIn.click();
	
	
	f.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='ap_email_login']")));

	WebElement email = driver.findElement(By.xpath("//input[@id='ap_email_login']"));
	a.sendKeys(email,"parthi@gmail.com");
	
	Robot r = new Robot();
	r.keyPress(KeyEvent.VK_TAB);
	r.keyRelease(KeyEvent.VK_TAB);
	
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);

	
	
	
		
		
		
	}

}

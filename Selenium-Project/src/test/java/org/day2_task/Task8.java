package org.day2_task;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		
		WebElement email = driver.findElement(By.xpath("//input[@id='_R_1h6kqsqppb6amH1_']"));
	    email.sendKeys("parthi@gmail.com");
	 //   email.sendKeys(Keys.TAB);
		
		WebElement pass = driver.findElement(By.xpath("//input[@id='_R_1hmkqsqppb6amH1_']"));
		pass.sendKeys("Parthi@1997");

	}

}

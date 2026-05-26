package org.day8_task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		driver.manage().window().maximize();
			
		WebElement seeFuture = driver.findElement(By.xpath("//button[text()='Double click to see future date']"));
		Actions a = new Actions(driver);
		a.doubleClick(seeFuture).perform();
		
		driver.quit();
	}

}

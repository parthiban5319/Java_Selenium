package org_day11_task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/guru99home");
		driver.manage().window().maximize();
		
		/*
		// 1. finding the frame using xpath
		WebElement image = driver.findElement(By.xpath("(//iframe)[2]"));
		driver.switchTo().frame(image);
		
		// 2. finding the frame using id
		driver.switchTo().frame("a077aa5e");
		
		*/
		
		// 2. finding the frame using name
		driver.switchTo().frame("a077aa5e");

		
		
	//	4. finding the frame using index. not working
	//	 driver.switchTo().frame(2);
		
		
		
		WebElement img = driver.findElement(By.xpath("//img[@src='Jmeter720.png']"));
		img.click();
		
		
		
	}

}

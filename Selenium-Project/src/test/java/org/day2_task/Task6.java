package org.day2_task;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
		
		
		
		WebElement from = driver.findElement(By.xpath("(//input[@class='inputField___862dea'])[1]"));
		from.sendKeys("Bangalore");
		
		WebElement to = driver.findElement(By.xpath("(//input[@class='inputField___862dea'])[2]"));
		to.sendKeys("Chennai");
		from.click();
		
		//inclomplete
		
	
	}

}



















package org.day8_task;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement pastDate = driver.findElement(By.xpath("//button[text()='Right click to enter past date']"));
		Actions a = new Actions(driver);
		a.contextClick(pastDate).perform();

	
		Alert al = driver.switchTo().alert();
		al.sendKeys("21-05-2026");
		al.accept();
		

	}

}

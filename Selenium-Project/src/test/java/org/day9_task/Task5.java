package org.day9_task;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement pasteDate = driver.findElement(By.xpath("//button[text()='Right click to enter past date']"));
		Actions a = new Actions(driver);
		a.contextClick(pasteDate).perform();
		
		
		  Alert al = driver.switchTo().alert(); 
		  al.sendKeys("24-05-2026");
		  
		  
		  String text = al.getText();
		  System.out.println(text); 
		 
		  al.accept();

		  driver.quit();
		 
		
	
		
	}

}

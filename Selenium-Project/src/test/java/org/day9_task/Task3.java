package org.day9_task;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement currentDateBox = driver.findElement(By.xpath("//button[text()='Click to see current date']"));
		currentDateBox.click();
		
		
		Thread.sleep(1000);
		Alert a= driver.switchTo().alert();
		String text = a.getText();
		System.out.println(text);
		a.accept();
		
	
		
	
		
		
	}

}

package org.day9_task;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement futureDate = driver.findElement(By.xpath("//button[text()='Double click to see future date']"));
		
		Actions a = new Actions(driver);
		a.doubleClick(futureDate).perform();
		
		
		Alert al = driver.switchTo().alert();
		String text = al.getText();
		System.out.println(text);
		al.dismiss();
		
		driver.quit();
		
		
		
		
		
		

	}

}

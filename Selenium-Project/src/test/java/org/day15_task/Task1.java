package org.day15_task;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {

	public static void main(String[] args) throws AWTException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.snapdeal.com/");
		driver.manage().window().maximize();
		
		WebElement searchBox = driver.findElement(By.xpath("//input[@id='search-box-input']"));
		searchBox.sendKeys("hand sanitizer");
		
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		WebElement sanitiser = driver.findElement(By.xpath("//p[text()='Mirah Belle - Hand Sanitizer Gel 50 mL (Pack of 8)']"));
		sanitiser.click();
		
	//	how to switch into child window
		
		String parentId = driver.getWindowHandle();  //assume 1A
		System.out.println(parentId);
		
		Set<String> allWindows = driver.getWindowHandles(); //assume 1A, 2B
		System.out.println(allWindows);
	
		
		/*
		for (String eachId : allWindows) {
			
//			//	1A !=1A
//			//  2B !=1A
			 if(!eachId.equals(parentId)) {
				 driver.switchTo().window(eachId);
			 }
			
		}
		
	*/
		
		
		List<String> l = new ArrayList<String>();
		l.addAll(allWindows);
		
	   driver.switchTo().window(l.get(1));
		
		
		
		WebElement addToCart = driver.findElement(By.xpath("//p[text()='Help Center']"));
		addToCart.click();
		
		
		
	}

}

package org_day16_task;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {
	

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			WebDriver driver = new ChromeDriver();
			
			driver.get("https://www.w3schools.com/html/html_tables.asp");
			driver.manage().window().maximize();
			
			
		    //finding a table 
		//	WebElement tab1 = driver.findElement(By.id("customers"));
			
			WebElement tab1 = driver.findElement(By.xpath("(//table)[1]"));
			
	
			
			
			//finding the tr
			List<WebElement> rows = tab1.findElements(By.tagName("tr"));
			
			//finding the td
			for (int i = 0; i <rows.size(); i++) {    // 7 rows
				 WebElement row = rows.get(i); 
				 
				 
			   List<WebElement> headings = row.findElements(By.tagName("th"));
				 	
			   	for (int j = 0; j < headings.size(); j++) {
					 WebElement heading = headings.get(j);
					 
					 String text = heading.getText();
					 System.out.println(text);
				}
				 
				}
			  
		}

	}

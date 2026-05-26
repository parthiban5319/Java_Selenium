package org_day16_task;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		driver.manage().window().maximize();
		
		
		WebElement tableId = driver.findElement(By.id("customers"));
		
		List<WebElement> rows = tableId.findElements(By.tagName("tr"));
		
		
		for (int i = 0; i < rows.size(); i++) {
			WebElement row = rows.get(i);
			
			
	   List<WebElement> data = row.findElements(By.tagName("td"));		
			
			for (int j = 0; j < data.size(); j++) {
				WebElement tableData = data.get(j);
				
				String text = tableData.getText();
				System.err.println(text);
				
			}
			
		}
		
		
		
	
	
	}

}

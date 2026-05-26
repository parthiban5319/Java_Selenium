package org.day14_task;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/javatraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement element = driver.findElement(By.xpath("//p[contains(text()='We undertake )']"));
		
		//captures the full browser screen using TakesScreenshot
		//TakesScreenshot tk = (TakesScreenshot)driver;
		
		// Take screenshot of only the element
		File source = element.getScreenshotAs(OutputType.FILE);
		
		File destination = new File("C:\\Users\\parth\\OneDrive\\Documents\\Selenium-Workspace\\Selenium-Project\\screenshots\\paragraph.png");
		FileUtils.copyFile(source, destination);
	
	}

}

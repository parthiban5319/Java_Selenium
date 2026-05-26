package org.day14_task;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Task3 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
		driver.manage().window().maximize();
		
		
			
		
		WebElement source1 = driver.findElement(By.xpath("//a[text()=' String '] "));
		WebElement destination1 = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));

		

		
		WebElement source2 = driver.findElement(By.xpath("//a[text()=' List ']"));
		WebElement destination2 = driver.findElement(By.xpath("(//li[@class='placeholder'])[2]"));


			
		WebElement source3 = driver.findElement(By.xpath("//a[text()=' Actions ']"));
		WebElement destination3 = driver.findElement(By.xpath("(//li[@class='placeholder'])[3]"));
		
		

		
		WebElement source4 = driver.findElement(By.xpath("//a[text()=' Webdriver ']"));
		WebElement destination4 = driver.findElement(By.xpath("(//li[@class='placeholder'])[4]"));
		
		
		Actions a = new Actions(driver);
		a.dragAndDrop(source1, destination1).perform();
		a.dragAndDrop(source2, destination2).perform();
		a.dragAndDrop(source3, destination3).perform();
		a.dragAndDrop(source4, destination4).perform();
		
		
		TakesScreenshot tk =(TakesScreenshot)driver;
		File source = tk.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\parth\\OneDrive\\Documents\\Selenium-Workspace\\Selenium-Project\\screenshots\\dragAndDropScreenshot.png");
		FileUtils.copyFile(source, destination);
	}

}

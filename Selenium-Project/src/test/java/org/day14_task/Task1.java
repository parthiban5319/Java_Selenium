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

public class Task1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();
		
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("78712363@gmail.com");
		
		WebElement pass = driver.findElement(By.id("pass"));
		pass.sendKeys("7871236344");
		
		
		WebElement login = driver.findElement(By.xpath("//button[text()='Login']"));
		login.click();
		
		TakesScreenshot tk =(TakesScreenshot)driver;
		
		File source = tk.getScreenshotAs(OutputType.FILE);
		
		File destination = new File("C:\\Users\\parth\\OneDrive\\Documents\\Selenium-Workspace\\Selenium-Project\\screenshots\\greens.png");
		
		FileUtils.copyFile(source, destination);
	}

}

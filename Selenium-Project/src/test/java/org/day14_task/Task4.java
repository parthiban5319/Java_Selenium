package org.day14_task;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task4 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");		
		driver.manage().window().maximize();
		
		WebElement firstName = driver.findElement(By.id("first_name"));
		firstName.sendKeys("Parthiban");
		
		WebElement lastName = driver.findElement(By.id("last_name"));
		lastName.sendKeys("A");
		
		WebElement address = driver.findElement(By.xpath("//textarea[@class='form-control address']"));
		address.sendKeys("7/299, Mariamman koil street, pasumpon nagar,perumbakkkam, chennai");
		
		WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("parthi@gamil.com");
		
		WebElement phone = driver.findElement(By.xpath("//input[@id='phone']"));
		phone.sendKeys("2733273272");
		
		WebElement gender = driver.findElement(By.xpath("//label[text()='Male']"));
		gender.click();
		
		WebElement hobbies1 = driver.findElement(By.xpath("(//label[@class='form-check-label'])[3]"));
		hobbies1.click();
		
		WebElement hobbies2= driver.findElement(By.xpath("(//label[@class='form-check-label'])[4]"));
		hobbies2.click();
		
		WebElement language = driver.findElement(By.xpath("//textarea[@class='select2-search__field']"));
		language.sendKeys("English");
		language.sendKeys(Keys.ENTER);

		language.sendKeys(Keys.TAB);
		
		WebElement skills = driver.findElement(By.xpath("//select[@id='skills']"));
		Select s = new Select(skills);
		s.selectByIndex(0);
		s.selectByIndex(1);
		s.selectByIndex(2);

		
		WebElement country = driver.findElement(By.xpath("//select[@id='country-list']"));
		Select s1 = new Select(country);
		s1.selectByVisibleText("India");

		
		WebElement year = driver.findElement(By.xpath("//select[@id='dob']"));
		Select s2 = new Select(year);		
		s2.selectByVisibleText("1997");
		
		
		WebElement month = driver.findElement(By.xpath("//select[@id='months']"));
		Select s3 = new Select(month);	
		s3.selectByVisibleText("September");
		
		
		WebElement day = driver.findElement(By.xpath("//select[@id='days']"));
		Select s4 = new Select(day);	
		s4.selectByVisibleText("12");
		
		WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("Parthi@1997");
		
		WebElement confirmPassword = driver.findElement(By.xpath("//input[@id='confirm-password']"));
		confirmPassword.sendKeys("Parthi@1997");
		
		
		TakesScreenshot tk = (TakesScreenshot)driver;
		File source = tk.getScreenshotAs(OutputType.FILE);
		
		File Destination = new File("C:\\Users\\parth\\OneDrive\\Documents\\Selenium-Workspace\\Selenium-Project\\screenshots\\studentRegister.png");
		FileUtils.copyFile(source, Destination);
		

		
		
				
	}

}

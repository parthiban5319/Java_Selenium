package org.day2_task;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
		driver.manage().window().maximize();
		
		
		WebElement firstName = driver.findElement(By.xpath("//input[@id='first_name']"));
		firstName.sendKeys("Parthiban");
		
		WebElement lastName = driver.findElement(By.xpath("//input[@id='last_name']"));
		lastName.sendKeys("A");
		
		WebElement address = driver.findElement(By.xpath("//textarea[@class='form-control address']"));
		address.sendKeys("7/299, Mariamman Koil st, Pasumpon Nagar, Perumbakkam, chennai: 600100");
		
		WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("Parthi@gamil.com");
		
		WebElement phoneNumber = driver.findElement(By.xpath("//input[@id='phone']"));
		phoneNumber.sendKeys("7871362086");
		
		WebElement gender = driver.findElement(By.xpath("//label[text()='Male']"));
		gender.click();
		
		WebElement hobbies = driver.findElement(By.xpath("//label[@for='checkbox-movie']"));
		hobbies.click();
		
		WebElement language = driver.findElement(By.xpath("//textarea[@class='select2-search__field']"));
		language.sendKeys("English");
		language.sendKeys(Keys.ENTER);
		language.sendKeys(Keys.TAB);
		
		
		WebElement skills = driver.findElement(By.xpath("//select[@class='form-select s-height']"));
		Select s = new Select(skills);
		s.selectByVisibleText("Adobe InDesign");
		s.selectByVisibleText("Adobe Photoshop");
		s.selectByVisibleText("Analytics");
		
		
		WebElement country = driver.findElement(By.xpath("//select[@id='country-list']"));
		Select s1 = new Select(country);
		s1.selectByVisibleText("India");
		
		
		
		WebElement dobYear= driver.findElement(By.xpath("//select[@id='dob']"));
		Select s2 = new Select(dobYear);
		s2.selectByVisibleText("1997");	
		
		WebElement dobMonths = driver.findElement(By.xpath("//select[@id='months']"));
		Select s3 = new Select(dobMonths);
		s3.selectByVisibleText("September");
		
		WebElement dobDay = driver.findElement(By.xpath("//select[@id='days']"));
		Select s4 = new Select(dobDay);
		s4.selectByVisibleText("12");
		
		WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("Pathi@1997");
		
		WebElement confirmPassword = driver.findElement(By.xpath("//input[@id='confirm-password']"));
		confirmPassword.sendKeys("Pathi@1997");
		
		driver.quit();
		
		
		
		
		
		
		
	}

}

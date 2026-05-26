package org.day2_task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://now.hdfc.bank.in/auth/realms/retail/protocol/openid-connect/auth?response_type=code&client_id=bb-web-client&state=QjVzbU95SXZnTGt2d2ExZUtySWEyMldQR252OHp5QUc3OEdGbkRNU1JBdVFo&redirect_uri=https%3A%2F%2Fnow.hdfc.bank.in%2Fretail-app%2Fselect-context&scope=openid&code_challenge=thsmyX8JJIjQbzaXvknoT__1AhVXxG_CW-O8s7Vg3d0&code_challenge_method=S256&nonce=QjVzbU95SXZnTGt2d2ExZUtySWEyMldQR252OHp5QUc3OEdGbkRNU1JBdVFo");
		driver.manage().window().maximize();
		
		
		// incomplete

	}

}

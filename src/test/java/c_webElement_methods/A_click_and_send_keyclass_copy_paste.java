package c_webElement_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A_click_and_send_keyclass_copy_paste {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		WebElement d = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		d.sendKeys("standard_user");
		
		Thread.sleep(2000);
		
		d.sendKeys(Keys.CONTROL+"a");				// ---> this are key class
		
		Thread.sleep(2000);
		
		d.sendKeys(Keys.CONTROL+"c");				// ---> this are key class
		
		Thread.sleep(2000);
		 
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(Keys.CONTROL+"v");	// ---> this are key class
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@class='submit-button btn_action']")).sendKeys(Keys.ENTER); // ---> this are key class
		
		Thread.sleep(2000);
		
		driver.close();
		
		

	}

}

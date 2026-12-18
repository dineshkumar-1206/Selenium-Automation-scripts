package c_webElement_methods;

import java.awt.AWTException;
import java.awt.RenderingHints.Key;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class A_click_and_send_Robotclass {

	public static void main(String[] args) throws AWTException, InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("standard_user");
		
		Thread.sleep(2000);
		
		Robot d = new Robot();
		
		d.keyPress(KeyEvent.VK_CONTROL);
		d.keyPress(KeyEvent.VK_A);
		d.keyRelease(KeyEvent.VK_CONTROL);
		d.keyRelease(KeyEvent.VK_A);
		
		Thread.sleep(2000);
		
		d.keyPress(KeyEvent.VK_CONTROL);
		d.keyPress(KeyEvent.VK_C);
		d.keyRelease(KeyEvent.VK_CONTROL);
		d.keyRelease(KeyEvent.VK_C);
		
		Thread.sleep(2000);
		
		d.keyPress(KeyEvent.VK_TAB);
		d.keyRelease(KeyEvent.VK_TAB);
		
		Thread.sleep(2000);
		
		d.keyPress(KeyEvent.VK_CONTROL);
		d.keyPress(KeyEvent.VK_V);
		d.keyRelease(KeyEvent.VK_CONTROL);
		d.keyRelease(KeyEvent.VK_V);
		
		Thread.sleep(2000);
		
		d.keyPress(KeyEvent.VK_TAB);
		d.keyRelease(KeyEvent.VK_TAB);
		
		Thread.sleep(2000);
		
		d.keyPress(KeyEvent.VK_ENTER);
		d.keyRelease(KeyEvent.VK_ENTER);
		
		
		

	}

}

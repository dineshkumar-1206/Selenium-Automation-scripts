package a_webDriver_methods;

import org.openqa.selenium.Dimension;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_6_setsize {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
		Dimension d = new Dimension(800, 600);
		driver.manage().window().setSize(d);
		
		System.out.println(driver.manage().window().getSize());  //---------------> to print newly setted window's setSize
		
		Thread.sleep(2000);
		
									//------  Another way for setSize
		
		driver.manage().window().setSize(new Dimension(1000, 900));
		
	}

}

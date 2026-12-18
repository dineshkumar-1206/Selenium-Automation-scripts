package a_webDriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_4_getsize {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		
		//--------> Before window's maximization we use the below script to getSize
		 
		 Dimension d = driver.manage().window().getSize();
		 System.out.println(d);
		 System.out.println(d.getHeight());
		 System.out.println(d.getWidth());
		 
		
		driver.manage().window().maximize();
		
		//-------> After window's maximization we use the below script to getSize
		
		System.out.println(driver.manage().window().getSize());
		System.out.println(driver.manage().window().getSize().getHeight());
		System.out.println(driver.manage().window().getSize().getWidth());
		
	

	}

}

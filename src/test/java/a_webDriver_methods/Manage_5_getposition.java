package a_webDriver_methods;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_5_getposition {

	public static void main(String[] args) 
	{
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		
		//-------> Before window's maximization we use the below script to getPosition
		
		 Point d = driver.manage().window().getPosition();
		 System.out.println(d);
		 System.out.println(d.getX());
		 System.out.println(d.getY());
		
		//-------> After window's maximization we use the below script to getPosition
		
		driver.manage().window().maximize();
		System.out.println(driver.manage().window().getPosition());
		System.out.println(driver.manage().window().getPosition().getX());
		System.out.println(driver.manage().window().getPosition().getY());

	}

}

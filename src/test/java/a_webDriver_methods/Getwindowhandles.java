package a_webDriver_methods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getwindowhandles {

	public static void main(String[] args) throws InterruptedException 
	{
		 
		  WebDriver driver = new ChromeDriver(); 
		  driver.manage().window().maximize(); 
		  
		  driver.get("https://www.naukri.com/"); 
		  
		  Thread.sleep(3000); 
		  
		  driver.findElement(By.id("login_Layer")).click(); 
		  
		  Thread.sleep(3000); 
		  
		  driver.findElement(By.xpath("//span[text()='Sign in with Google']")).click(); 
		   
		  //Usage of getwindowHandles() 
		  Set<String> allids = driver.getWindowHandles(); 
		  System.out.println(allids); 
		  
		  Thread.sleep(2000);	
		  
		  //close browser 
		  driver.close(); 
		  
		  /*The major use of windowHandles is to switch automation focus between multiple open browser tabs or pop-up windows.
			• Identify new windows: Compares all open window IDs against the original parent window ID to find the newly opened tab.
			• Switch focus: Lets you direct commands (clicks, typing, assertions) to a secondary window or pop-up.
			• Return to parent: Allows your script to switch back to the main Demo Web Shop tab after closing or finishing with the new window. 
		 */
		 

	}

}

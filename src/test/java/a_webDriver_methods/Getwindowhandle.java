package a_webDriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getwindowhandle {

	public static void main(String[] args) 
	{
		
		  WebDriver driver = new ChromeDriver(); 
		    
		  driver.manage().window().maximize(); 
		   	
		  driver.get("https://www.naukri.com/"); 
		   	 
		  String parentId = driver.getWindowHandle(); 
		  System.out.println(parentId); 
		   
		  driver.close(); 
		  
		  //Major purpose of window Handle
		  
		  /*Its major purpose is to keep each browser tab or window separate 
	    	so your actions in one window do not interfere with or overwrite another.*/
		

	}

}

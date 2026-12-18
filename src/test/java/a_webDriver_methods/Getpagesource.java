package a_webDriver_methods;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getpagesource {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com/");
		
		
		String d = driver.getPageSource();			//-------------> to get the source of the web page - to get codes of that web page
		System.out.println(d);

	}

}

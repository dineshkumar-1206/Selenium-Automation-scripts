package a_webDriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Close {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		
		WebDriver driver1 = new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver1.close();
		
		driver.close();

	}

}

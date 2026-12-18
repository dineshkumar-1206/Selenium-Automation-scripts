package a_webDriver_methods;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_7_setposition {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		Point d = new Point(80,60);
		driver.manage().window().setPosition(d);
		
		System.out.println(driver.manage().window().getPosition());  //--------------> get new getPosition of window
		
							//--------- Another way for setPosition -------------
		
		Thread.sleep(2000);
		
		driver.manage().window().setPosition(new Point(100, 80));

	}

}

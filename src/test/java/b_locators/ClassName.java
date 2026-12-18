package b_locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.className("nw1UBF")).sendKeys("s26 ultra");
		
		
		driver.findElement(By.className("XFwMiH")).click();
		

	}

}

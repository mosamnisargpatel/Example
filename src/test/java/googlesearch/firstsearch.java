package googlesearch;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class firstsearch {
	WebDriver d1;
	@BeforeTest
	public void productsearch()
	{
		d1 = new ChromeDriver();
		d1.manage().window().maximize();
		d1.get("https://www.google.com/");	
	}
	
	@Test
	public void searchproduct() throws InterruptedException
	{
		d1.findElement(By.xpath("//*[@title=\"Search\"]")).sendKeys("Home");
		Thread.sleep(2000);
	
	}
	
	@AfterTest
	public void closebrowser()
	{
		d1.quit();
	}

}

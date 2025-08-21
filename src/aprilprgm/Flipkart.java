package aprilprgm;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Preethi\\Selenium\\Webdriver\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
	   driver.manage().window().maximize();
	   
	   driver.findElement(By.name("q")).sendKeys("MOBILES");
	   driver.findElement(By.linkText("Search Icon")).click();

	}

}

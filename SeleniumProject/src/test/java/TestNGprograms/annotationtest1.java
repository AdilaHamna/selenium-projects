package TestNGprograms;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class annotationtest1 {
	public String baseUrl = "https://www.browserstack.com/";
	public WebDriver driver;
	@BeforeTest
	public void launchBrowser() {
		System.out.println("Launching Chromebrowser");
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void verifyHomepageTitle() {
	String expectedTitle = "Most Reliable App & Cross Browser Testing Platform | BrowserStack";
	String actualTitle = driver.getTitle();
	assertEquals(actualTitle,expectedTitle);
	}
	@AfterTest
	public void terminateBrowser() {
		driver.close();
	}
}
	
	
	

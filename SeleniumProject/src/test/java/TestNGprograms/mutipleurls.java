package TestNGprograms;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class mutipleurls {
	WebDriver driver1, driver2, driver3, driver4;
	@Test
	public void test1() {
		WebDriverManager.chromedriver().setup();
		driver1 = new ChromeDriver();
		driver1.manage().window().maximize();
		driver1.get("https://www.google.co.in");
		driver1.findElement(By.name("q")).sendKeys("flowers");
		driver1.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		driver1.findElement(By.name("btnK")).click();
		driver1.close();
		
	}
	@Test
	public void test2() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver2 = new ChromeDriver();
		driver2.get("https://www.google.com/");
		driver2.manage().window().maximize();
		Thread.sleep(2000);
		driver2.manage().window().minimize();
		Thread.sleep(2000);
		driver2.manage().window().fullscreen();
		Thread.sleep(2000);
		driver2.close();
	}
	@Test
	public void test3() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver3 = new ChromeDriver();
		driver3.get("https://www.google.com/");
		driver3.navigate().to("https://mail.google.com/mail/u/0/#inbox");
		Thread.sleep(2000);
		driver3.navigate().back();
		Thread.sleep(2000);
		driver3.navigate().forward();
		Thread.sleep(2000);
		driver3.navigate().refresh();
		driver3.close();
		}


	@Test
	public void test4() {
		WebDriverManager.chromedriver().setup();
		driver4 = new ChromeDriver();
		driver4.manage().window().maximize();
		driver4.get("http://43.225.54.129/medlab/demo/");
		driver4.findElement(By.id("user_name")).sendKeys("demo");
		driver4.findElement(By.id("password")).sendKeys("demo1212");
		driver4.findElement(By.name("Login")).click();
		driver4.close();
	}
}

package script;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import pom.pom1;

public class script1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		ChromeOptions Options = new ChromeOptions();
		driver.get("https://www.google.com/");
		pom1.search(driver).sendKeys("flowers");
		pom1.searchbutton(driver).click();
		Thread.sleep(50000);
		driver.close();
	}

}

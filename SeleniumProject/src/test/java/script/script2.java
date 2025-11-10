package script;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import pom.pom2;

public class script2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		//ChromeOptions options = new ChromeOptions();
		driver.get("https://www.saucedemo.com/v1/");
		pom2.username(driver).sendKeys("standard_user");
		pom2.password(driver).sendKeys("secret_sauce");
		pom2.loginbutton(driver).click();
		Thread.sleep(5000);
		driver.close();
		}

}

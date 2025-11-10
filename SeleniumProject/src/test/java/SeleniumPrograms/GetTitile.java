package SeleniumPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetTitile {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/V1/");
		
		String title = driver.getTitle();
		System.out.println("The title of the page is "+ title);
		String currentUrl = driver.getCurrentUrl();
		System.out.println("The current URL of the site is "+ currentUrl);
		String sourcecode = driver.getPageSource();
		System.out.println("The source code of the site is" + sourcecode);
		Thread.sleep(2000);
		driver.close();
		
	}

}

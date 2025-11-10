package SeleniumPrograms;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class multiplewindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("http://omayo.blogspot.com/");
		driver.manage().window().maximize();
		String parentWindowHandle = driver.getWindowHandle();
		System.out.println("Parent window's handles-> " +parentWindowHandle);
		WebElement clickElement = driver.findElement(By.xpath("//a[text() = 'Open a popup window']"));
		clickElement.click();
		Set<String> windowHandles = driver.getWindowHandles();
		Iterator<String> iterator = windowHandles.iterator();
		while(iterator.hasNext()) {
			String childWindow = iterator.next();
			if(!parentWindowHandle.equals(childWindow)) {
				driver.switchTo().window(childWindow);
				System.out.println("Child Window Title:" +driver.getTitle());
				driver.close();
			}
		}
		driver.switchTo().window(parentWindowHandle);
	}

}

package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom1 {
	public static WebElement search(WebDriver driver) {
		WebElement Web1 = driver.findElement(By.name("q"));
		return Web1;
	}
	public static WebElement searchbutton(WebDriver driver) {
		WebElement Web2 = driver.findElement(By.name("btnK"));
		return Web2;
	}
}

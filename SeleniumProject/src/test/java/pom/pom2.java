package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom2 {
	public static WebElement username(WebDriver driver) {
		WebElement web1 = driver.findElement(By.name("user-name"));
		return web1;
	}
	public static WebElement password(WebDriver driver) {
		WebElement web2 = driver.findElement(By.name("password"));
		return web2;
	}
	public static WebElement loginbutton(WebDriver driver) {
		WebElement web3 = driver.findElement(By.id("login-button"));
		return web3;
	}
}

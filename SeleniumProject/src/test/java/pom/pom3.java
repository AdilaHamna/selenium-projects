package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom3 {
	public static WebElement search(WebDriver driver) {
		WebElement web1 = driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/div[1]/form/input"));
		return web1;
	}
	public static WebElement searchbutton(WebDriver driver) {
		WebElement web2 = driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/button/span/span/div"));
		return web2;
	}
	public static WebElement thumbnail(WebDriver driver) {
		WebElement web3 = driver.findElement(By.xpath("//*[@id=\"video-title\"]/yt-formatted-string"));
		return web3;
	}
}

package playsong;

import org.openqa.selenium.WebDriver;

import pom.pom3;

public class song {
	public static void playsong(WebDriver driver) {
		pom3.search(driver).sendKeys("saiyara song");
		pom3.searchbutton(driver).click();
		pom3.thumbnail(driver).click();
	}
}

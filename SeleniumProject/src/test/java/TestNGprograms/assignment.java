package TestNGprograms;

import static org.testng.Assert.assertEquals;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class assignment {
    public WebDriver driver;

    @BeforeTest
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://live.techpanda.org/");
    }

    @Test(priority = 1)
    public void verifyHomepageTitle() {
        String actualTitle = driver.getTitle();
        assertEquals(actualTitle, "Home page", "Title does not match!");
        System.out.println("✅ Title of the page is: " + actualTitle);
    }

    @Test(priority = 2)
    public void clickMobile() {
        WebElement clickable = driver.findElement(By.xpath("//a[text()='Mobile']"));
        clickable.click();
        System.out.println("✅ Clicked on Mobile menu");
    }

    @Test(priority = 3)
    public void selectName() {
        Select select = new Select(driver.findElement(By.cssSelector(".sorter select[title='Sort By']")));
        select.selectByVisibleText("Name");

        List<WebElement> options = select.getOptions();
        System.out.println("✅ Available sort options:");
        for (WebElement option : options) {
            System.out.println(" " + option.getText());
        }
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Browser closed");
        }
    }
}

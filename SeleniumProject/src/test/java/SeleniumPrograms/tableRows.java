package SeleniumPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.sun.tools.javac.util.List;

import io.github.bonigarcia.wdm.WebDriverManager;

public class tableRows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/DELL/Desktop/WebTable.html");
		java.util.List<WebElement>allrows = driver.findElements(By.xpath("//tr"));
		int totalRows = allrows.size();
		System.out.println("Total number of the rows is present in the table is " +totalRows);
		
		java.util.List<WebElement>allcolumns = driver.findElements(By.xpath("//th"));
		int totalcolumns = allcolumns.size();
		System.out.println("Total number of the column is present in the table is " +totalcolumns);
		
		java.util.List<WebElement>allcells = driver.findElements(By.xpath("//th|//td"));
		int totalcells = allcells.size();
		System.out.println("Total number of the cells is present in the table is " +totalcells);
		
		int sum = 0;
		int countervalue = 0;
		for(WebElement cell:allcells) {
			String cellvalue = cell.getText();
			try {
				int number = Integer.parseInt(cellvalue);
				System.out.println("" +number);
				countervalue++;
				sum= sum+number;
				
			}
			catch(Exception e) {
		}
		}	
		System.out.println("the count of numeric value is" +countervalue);
		System.out.println("the sum of all numeric values are" +sum);
	}


}
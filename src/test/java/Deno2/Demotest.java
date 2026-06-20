package Deno2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Demotest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://qaplayground.com/practice/dropdowns?utm_source=chatgpt.com");

		WebElement dropdown = driver.findElement(By.xpath("//span[text()='Select Fruit']"));
		Select sel = new Select(dropdown);
		sel.selectByVisibleText("india");
		
	}

}

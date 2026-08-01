package Com.tka;


	

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassTest {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new EdgeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://practice-automation.com/form-fields/");
		
		WebElement dropdown = driver.findElement(By.id("automation"));
		
		Select ss = new Select(dropdown);
		Thread.sleep(1000);
		ss.selectByVisibleText("Undecided");
		 Thread.sleep(1000);
		ss.selectByVisibleText("Yes");

		Thread.sleep(1000);
		
		System.out.println(ss.getFirstSelectedOption().getText());

}}

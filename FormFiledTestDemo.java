package Com.tka;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FormFiledTestDemo {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		
		driver.manage().window().maximize();
		
 driver.get("https://practice-automation.com/form-fields/");
 
	WebElement name= driver.findElement(By.id("name-input"));
	name.sendKeys("Ashish jadhav ");
	
	Thread.sleep(1000);
	
	WebElement password = driver.findElement(By.xpath("//*[@id=\"feedbackForm\"]/label[2]/input"));
	password.sendKeys("12345678");
	
	Thread.sleep(1000);
	
	driver.findElement(By.xpath("//*[@id=\"feedbackForm\"]/label[3]")).getText();
	
    System.out.println("What is your favorite drink?");
    
    driver.findElement(By.id("drink1")).click();
	
    driver.findElement(By.id("drink2")).click();
	
    driver.findElement(By.id("drink4")).click();
	
    driver.findElement(By.id("drink5")).click();
    
    Thread.sleep(1000);
    System.out.println( "Favorite Drink is clickeble" );
    
	driver.findElement(By.xpath("//*[@id=\"feedbackForm\"]/label[9]")).getText();
    System.out.println("What is your favorite color?");
    
//    driver.findElement(By.id("color1")).click();
//       
//    driver.findElement(By.id("color3")).click();
//    
//    driver.findElement(By.id("automation")).click();
    
    WebElement dropdown = driver.findElement(By.id("automation"));
    
    Select ss = new Select(dropdown);
	
	ss.selectByVisibleText("Yes");
    
	Thread.sleep(1000);
	System.out.println("Dropdown is run Successfully");
	
	WebElement email = driver.findElement(By.id("email"));

	email.sendKeys("ashishjadhav@gmail.com");

	Thread.sleep(1000);


	WebElement data = driver.findElement(By.id("message"));

	data.sendKeys("The application form is filled with details.");

	System.out.println("Message entered successfully");

	Thread.sleep(1000);


driver.findElements(By.xpath("//*[@id=\"submit-btn\"]"));

	System.out.println("Form submitted successfully");

	Thread.sleep(2000);

	driver.quit();
	}}

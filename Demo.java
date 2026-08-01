
	package Com.tka;

	import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;

	public class Demo {

		public static void main(String[] args) throws InterruptedException {

			WebDriver driver = new ChromeDriver();

			driver.manage().window().maximize();

			driver.get("https://practice-automation.com/form-fields/");

			// Name field
			WebElement name = driver.findElement(By.id("name-input"));
			name.sendKeys("Ashish Jadhav");

			Thread.sleep(1000);

			// Password field
			WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
			password.sendKeys("12345678");

			Thread.sleep(1000);

			// Favorite Drink
			System.out.println("What is your favorite drink?");

			driver.findElement(By.id("drink1")).click();
			driver.findElement(By.id("drink2")).click();
			driver.findElement(By.id("drink4")).click();
			driver.findElement(By.id("drink5")).click();

			Thread.sleep(1000);

			System.out.println("Favorite drinks selected successfully");

			// Favorite Color
			System.out.println("What is your favorite color?");

			//driver.findElement(By.id("color2")).click();
//			driver.findElement(By.id("color3")).click();
//			driver.findElement(By.id("color5")).click();

			Thread.sleep(1000);

			System.out.println("Favorite colors selected successfully");

	
			WebElement dropdown = driver.findElement(By.id("automation"));

			Select ss = new Select(dropdown);

			ss.selectByVisibleText("Yes");

			Thread.sleep(1000);

			System.out.println("Dropdown executed successfully");
			
			WebElement Email = driver.findElement(By.id("email"));
			Email.sendKeys("ashishjadhav@gmail.com");
			
			WebElement massage = driver.findElement(By.id("message"));
			massage.sendKeys("Thank you");
		
			
			WebElement button = driver.findElement(By.cssSelector("#submit-btn"));
//			button.click();
			Thread.sleep(1000);

//		Alert al = driver.switchTo().alert();
//		System.out.println(al.getText());
//		al.accept();

			// Close browser
			driver.quit();
		}
	
}

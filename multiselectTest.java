package Com.tka;


	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.support.ui.Select;

	public class multiselectTest {
		public static void main(String[] args) {
			WebDriver driver = new EdgeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");

			WebElement dp = driver.findElement(By.id("ide"));

			Select ss = new Select(dp);

			if (ss.isMultiple()) {
				ss.selectByVisibleText("NetBeans");
				ss.selectByContainsVisibleText("Ecl");
				ss.selectByValue("ij");
			}

			List<WebElement> ids = ss.getAllSelectedOptions(); // selected options only
			// List<WebElement> ids= ss.getOptions(); // all options from dropdown

			System.out.println("---------------Before Deselect------------");
			for (WebElement ee : ids) {
				System.out.println(ee.getText());
			}

			ss.deselectByVisibleText("NetBeans");

			List<WebElement> ids1 = ss.getAllSelectedOptions();

			System.out.println("--------------After Deselect---------");
			for (WebElement ee1 : ids1) {
				System.out.println(ee1.getText());
			}
	        
		}

	}




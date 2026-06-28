package automationPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class ScrollAction {

		public static void main(String[] args) throws InterruptedException {
			 WebDriver driver = new ChromeDriver();
			 driver.get("https://www.amazon.in/");
		     driver.manage().window().maximize();
		     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		     Actions act = new Actions(driver);
		     WebElement ele = driver.findElement(By.className("navFooterBackToTop"));
		    // act.scrollToElement(ele).perform();
		     ScrollOrigin sc=ScrollOrigin.fromElement(ele);
		     act.scrollFromOrigin(sc, 0, 1000).perform();
		   
		     
	}

}

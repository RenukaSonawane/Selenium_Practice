package automationPractice;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class ScrollJS {

	public static void main(String[] args) throws InterruptedException {
	 WebDriver driver = new ChromeDriver();
	 driver.get("https://www.amazon.in/");
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     //WebElement ele = driver.findElement(By.xpath("//span[contains(text(),'Cookware')]"));
    //  WebElement ele1 = driver.findElement(By.xpath(".//span[contains(text(),'Cookware')]/ancestor::div[@id='main-content']//a[text()='See all']"));
     JavascriptExecutor js = (JavascriptExecutor)driver;
    // js.executeScript("arguments[0].scrollIntoView(true);",ele1);
     //js.executeScript("window.scrollBy(0,-200)");
     //js.executeScript("arguments[0].scrollIntoView({block:'center'});", ele1);
     // ele1.click();
      //js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
     // Thread.sleep(2000);
     js.executeScript("window.scrollBy(0,4000)");
     js.executeScript("window.scrollBy(0,-2000)");
     Thread.sleep(2000);
     String s = driver.getTitle();
     System.out.println(s);
     //driver.quit();
	}

	
		
	}




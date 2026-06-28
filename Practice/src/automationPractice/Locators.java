package automationPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement ele = driver.findElement(By.cssSelector("#twotabsearchtextbox"));
		ele.sendKeys("iphone17"+Keys.ENTER);
		WebElement product=driver.findElement(By.xpath("//span[contains(text(),'iPhone 17e 256 GB')]"));
		WebElement parent=product.findElement(By.xpath("./ancestor::div[@data-component-type='s-search-result']"));
		WebElement addCartBtn=parent.findElement(By.xpath(".//button[@name='submit.addToCart']"));
		addCartBtn.click();
		WebElement cartIcon = driver.findElement(By.id("nav-cart"));
		cartIcon.click();
		driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']")).click();
	}

}

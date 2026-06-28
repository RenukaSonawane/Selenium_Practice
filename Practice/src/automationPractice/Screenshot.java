package automationPractice;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
public class Screenshot {

	public static void main(String[] args) throws IOException {
		 //WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://www.google.com/");
		 TakesScreenshot ts = (TakesScreenshot)driver;
		 File src = ts.getScreenshotAs(OutputType.FILE);
		 String dateTime = new Date().toString().replace(":","-");
		 //LocalDateTime now = LocalDateTime.now();
		 File dest = new File("./ss/img.png" + dateTime);
		FileHandler.copy(src, dest);
		// driver.close();

	}

}

package promptpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Frames {


		public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub
			System.setProperty("webdriver.gecko.driver", "C:\\Users\\raji\\geckodriver.exe");
			WebDriver driver=new FirefoxDriver();
			driver.get("https://demo.automationtesting.in/Frames.html");
			Thread.sleep(2000);
			WebElement frame=driver.findElement(By.id("singleframe"));
			driver.switchTo().frame(frame);
			driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("hello i am Raji");
			Thread.sleep(2000);
			driver.switchTo().defaultContent();
			driver.close();


	}

}

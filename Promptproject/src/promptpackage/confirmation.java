package promptpackage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class confirmation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver", "C:\\Users\\raji\\geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(2000);
		WebElement submit=driver.findElement(By.xpath("/html/body/div[2]/div/div/ul/li[2]/button"));
		submit.click();
		Thread.sleep(2000);
		
		
		Alert alert=driver.switchTo().alert();
		alert.dismiss();//for cancel//alert.accept() for ok
		Thread.sleep(2000);
		driver.quit();

	}

}

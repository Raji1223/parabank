package promptpackage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.firefox.FirefoxDriver;

public class Alert2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("geckodriver.firefox.driver","C:\\Users\\raji\\geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		WebElement submit=driver.findElement(By.xpath("/html/body/div[2]/div/div/ul/li[3]/button"));
		submit.click();
		Alert alert=driver.switchTo().alert();
		System.out.println("Alert text: " + alert.getText());
		

		alert.sendKeys("Raji");
		Thread.sleep(1000);
		alert.accept();
		Thread.sleep(1000);
		
	
		driver.quit();
	}
		
}

	



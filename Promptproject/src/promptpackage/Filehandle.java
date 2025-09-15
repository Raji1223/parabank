package promptpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.firefox.FirefoxDriver;


public class Filehandle {

	public static void main(String[] args)  throws InterruptedException{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver","C:\\Users\\raji\\geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		WebElement choose=driver.findElement(By.id("uploadfile_0"));
		
		
		
		choose.sendKeys("C:\\Users\\hp\\Documents\\alby.txt");
		WebElement check=driver.findElement(By.id("terms"));
		
		check.click();
		WebElement submit=driver.findElement(By.id("submitbutton"));
		
		submit.click();
		
		Thread.sleep(2000);
		
		driver.quit();

	}

}

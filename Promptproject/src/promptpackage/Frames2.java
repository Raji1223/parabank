package promptpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdrver.chrome.driver","C:\\Users\\raji\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://jqueryui.com/selectable/");
		driver.manage().window().maximize();
		WebElement frame1=driver.findElement(By.xpath("/html/body/div/div[2]/div/div[1]/iframe"));
		driver.switchTo().frame(frame1);
		WebElement item1=driver.findElement(By.xpath("/html/body/ol/li[4]"));
		item1.click();
		Thread.sleep(2000);
		driver.close();
		

	}

}

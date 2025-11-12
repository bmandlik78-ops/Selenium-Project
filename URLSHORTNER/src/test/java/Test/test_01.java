package Test;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class test_01 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:/Program Files/ChromeDriver/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.naukri.com/");
		driver.manage().window().maximize();
	 WebElement LogIn = driver.findElement(By.id("//a[@id='login_Layer']"));
	 LogIn.click();

	}

}

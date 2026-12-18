package selenium2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assignment {
	
	public static void main(String [] args ) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		 driver .get("https://rahulshettyacademy.com/angularpractice/");
		 driver.manage().window().maximize();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("(//input[@name='name'])[1]")).sendKeys("urbim");
		 driver.findElement(By.xpath("//input[@class=\"form-control ng-untouched ng-pristine ng-invalid\"]")).sendKeys("urbimtushar123@gmail.com");
		 driver.findElement(By.xpath("//input[@placeholder=\'Password\']")).sendKeys("Alok0987654321");
		 driver.findElement(By.id("exampleCheck1")).isSelected();
		WebElement options= driver.findElement(By.xpath("//select[@class='form-control']"));
		driver.findElement(By.id("inlineRadio1")).click();
		System.out.println(driver.findElement(By.id("inlineRadio1")).isSelected());
		driver.findElement(By.xpath("(//input[@class=\"form-control\"])[2]")).sendKeys("05-01-2000");
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
		System.out.println(driver.findElement(By.xpath("//input[@type='submit']")).getText());
		driver.findElement(By.xpath("//div[@class=\"alert alert-success alert-dismissible\"]")).getText();
		System.out.println(driver.findElement(By.xpath("//div[@class=\"alert alert-success alert-dismissible\"]")).getText());
		Assert.assertTrue(driver.findElement(By.xpath("//div[@class=\"alert alert-success alert-dismissible\"]")).isDisplayed());
		
		
	

		 
				 
		 
				 
				 
				 
		 
		 
		
				
	}
	

}

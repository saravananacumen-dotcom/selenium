package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class winow {
	
	public static void main(String args[]) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver","C:\\\\Users\\\\Saravanan\\\\eclipse-workspace\\\\selenium\\\\target\\\\dr\\\\msedgedriver.exe");
		WebDriver dr=new EdgeDriver(); 

		String ur="https://www.flipkart.com/";
		dr.navigate().to(ur);
		dr.manage().window();
		Actions actions = new Actions(dr);
		dr.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("vivo",Keys.ENTER);
	dr.findElement(By.className("KzD1HZ")).click();	
//		dr.findElement(By.xpath("(//div[@class=\"KzD1HZ\"])[3]")).click().perform();
//		dr.findElement(By.xpath("(//div[@class=\"KzD1HZ\"])[5]")).click().perform();
	}

}

package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class xpath {

	public static void main(String args[]) throws  InterruptedException {
		System.setProperty("webdriver.edge.driver","C:\\Users\\Saravanan\\eclipse-workspace\\selenium\\target\\dr\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		
		String ur ="https://www.facebook.com/";
		
		driver.navigate().to(ur);
		driver.manage().window().maximize();
	
		  WebElement src=driver.findElement(By.xpath("//input[@type=\"text\"]"));
		     src.sendKeys("Saravanan");
		     
		     WebElement psw=driver.findElement(By.name("password"));
		     psw.sendKeys("Sub");
	

		     WebElement ps=driver.findElement(By.name("login"));
		 ps.click();
	}
}

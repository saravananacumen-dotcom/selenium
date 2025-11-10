package selenium;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
public class action {

	public static void main(String args[]) throws InterruptedException {
		
System.setProperty("webdriver.edge.driver","C:\\\\Users\\\\Saravanan\\\\eclipse-workspace\\\\selenium\\\\target\\\\dr\\\\msedgedriver.exe");
WebDriver dr=new EdgeDriver(); 

String ur="https://www.instagram.com/";
dr.navigate().to(ur);
dr.manage().window().maximize();

	WebElement ov=dr.findElement(By.name("username"));
	Actions s=new Actions(dr);
	s.sendKeys(ov,"saravana").perform();
	}
}

package selenium;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class robot {
	
	public static void main(String args[]) throws InterruptedException,AWTException {
		
		System.setProperty("webdriver.edge.driver","C:\\\\Users\\\\Saravanan\\\\eclipse-workspace\\\\selenium\\\\target\\\\dr\\\\msedgedriver.exe");
		WebDriver dr=new EdgeDriver(); 

		String ur="https://www.instagram.com/";
		dr.navigate().to(ur);
		dr.manage().window().maximize();

			WebElement ov=dr.findElement(By.name("username"));
			Actions s=new Actions(dr);
			s.sendKeys(ov,"saravana").perform();
			s.doubleClick(ov).build().perform();
			s.contextClick(ov).build().perform();
			Robot r=new Robot();
			r.keyPress(KeyEvent.VK_DOWN);
			r.keyRelease(KeyEvent.VK_DOWN);
			r.keyPress(KeyEvent.VK_DOWN);
			r.keyRelease(KeyEvent.VK_DOWN);
			r.keyPress(KeyEvent.VK_DOWN);
			r.keyRelease(KeyEvent.VK_DOWN);
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);
			r.keyPress(KeyEvent.VK_TAB);
			r.keyPress(KeyEvent.VK_CONTROL);
			r.keyPress(KeyEvent.VK_V);
			s.click(ov).build().perform();
			
			
			
	}
}

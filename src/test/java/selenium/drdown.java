package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class drdown {
	
	public static void main(String args[]) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver","C:\\\\Users\\\\Saravanan\\\\eclipse-workspace\\\\selenium\\\\target\\\\dr\\\\msedgedriver.exe");
		WebDriver dr=new EdgeDriver(); 

		String ur="https://www.globalsqa.com/demo-site/select-dropdown-menu/";
		dr.navigate().to(ur);
		dr.manage().window().maximize();
		
	WebElement d=dr.findElement(By.tagName("select"));
	Select s=new Select(d);
	
//	index
	s.selectByIndex(3);
	Thread.sleep(2000);
	
//	value
	s.selectByValue("GRL");
	Thread.sleep(2000);
	
	
	}

}

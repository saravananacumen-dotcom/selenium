package selenium;

import java.awt.AWTException;
import java.awt.Robot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class drop {

public static void main(String args[]) throws InterruptedException,AWTException {
		
		System.setProperty("webdriver.edge.driver","C:\\\\Users\\\\Saravanan\\\\eclipse-workspace\\\\selenium\\\\target\\\\dr\\\\msedgedriver.exe");
		WebDriver dr=new EdgeDriver(); 

		String ur="https://demo.guru99.com/test/drag_drop.html";
		dr.navigate().to(ur);
		dr.manage().window().maximize();

			WebElement a=dr.findElement(By.xpath("(//a[@class='button button-orange'])[5]"));
			WebElement b=dr.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
			
			WebElement c=dr.findElement(By.xpath("(//a[@class='button button-orange'])[2]"));
			WebElement d=dr.findElement(By.xpath("(//li[@class='placeholder'])[2]"));
			
			WebElement e=dr.findElement(By.xpath("(//a[@class='button button-orange'])[6]"));
			WebElement v=dr.findElement(By.xpath("(//li[@class='placeholder'])[3]"));
						
			WebElement k=dr.findElement(By.xpath("(//a[@class='button button-orange'])[4]"));
			
			Actions s=new Actions(dr);
			
			s.dragAndDrop(a, b).build().perform();
			s.dragAndDrop(c, d).perform();
			s.dragAndDrop(e, v).perform();
			
//			s.dragAndDrop(k, i).perform();
			

}
}

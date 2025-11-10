package selenium;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class id {

	public static void main(String args[]) throws  InterruptedException {
		System.setProperty("webdriver.edge.driver","C:\\Users\\Saravanan\\eclipse-workspace\\selenium\\target\\dr\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		
		String ur ="https://www.google.com/?zx=1761293132656&no_sw_cr=1";
		
		driver.navigate().to(ur);
		driver.manage().window().maximize();
		WebElement se= driver.findElement(By.id("APjFqb"));
		se.sendKeys("Blackpink");
		
		WebElement bt= driver.findElement(By.name("btnK"));
		bt.click();
		
	}
}

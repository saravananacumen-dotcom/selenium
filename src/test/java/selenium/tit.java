package selenium;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;
public class tit {

	public static void main(String args[]) throws  InterruptedException {
		System.setProperty("webdriver.edge.driver","C:\\Users\\Saravanan\\eclipse-workspace\\selenium\\target\\dr\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		
		String ur ="https://www.bing.com/images/search?q=sasuke+uchiha&form=HDRSC3&first=1";
		
		driver.manage().window().maximize();
		
		
	driver.navigate().to(ur);
	driver.navigate().back();
	Thread.sleep(2000);
	driver.navigate().forward();	
	Thread.sleep(2000);

	
	
	}
}

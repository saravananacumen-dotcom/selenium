package selenium;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;
public class newTab {
	
	public static void main(String args[]) throws  InterruptedException {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\Saravanan\\eclipse-workspace\\selenium\\target\\dr\\msedgedriver.exe");
	WebDriver driver=new EdgeDriver();
	
	driver.get("https://www.bing.com/images/search?q=sasuke+uchiha&form=HDRSC3&first=1");
	
	driver.manage().window().maximize();
	driver.switchTo().newWindow(WindowType.TAB);
	Thread.sleep(12000);
	driver.close();
	}

}

package selenium;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class get {
	
	public static void main(String args[]) {
		System.setProperty("webdriver.edge.driver","C:\\Users\\Saravanan\\eclipse-workspace\\selenium\\target\\dr\\msedgedriver.exe");
	
	WebDriver driver=new EdgeDriver();
	driver.get("https://www.instagram.com/");
	}

}

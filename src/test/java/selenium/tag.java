package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import java.util.List;

public class tag {
	
	public static void main(String args[]) throws  InterruptedException {
		System.setProperty("webdriver.edge.driver","C:\\Users\\Saravanan\\eclipse-workspace\\selenium\\target\\dr\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		
		String ur ="https://www.instagram.com/";
		
		driver.navigate().to(ur);
		driver.manage().window().maximize();
     
		List<WebElement> a=driver.findElements(By.tagName("a"));
for(int i=0;i<a.size();i++) {
	WebElement b=a.get(i);
	String c=b.getText();
	System.out.println(c);
	
}
	}

}

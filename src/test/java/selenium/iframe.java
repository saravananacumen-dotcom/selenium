package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;



public class iframe {

	public static void main(String args[]) {
		System.setProperty("webdriver.edge.driver","C:\\\\\\\\Users\\\\\\\\Saravanan\\\\\\\\eclipse-workspace\\\\\\\\selenium\\\\\\\\target\\\\\\\\dr\\\\\\\\msedgedriver.exe");
		WebDriver dr=new EdgeDriver(); 
			String ur="https://demo.guru99.com/test/guru99home/";
		dr.navigate().to(ur);
		dr.manage().window();
		
	List<WebElement> v=dr.findElements(By.tagName("iframe"));
		for(int i=0;i<v.size();i++) {
			try {
		
dr.switchTo().frame(i);
WebElement image = dr.findElement(By.xpath("//img[contains(@src,'Jmeter720.png')]"));

    // Click on the image
    image.click();
			}
			catch(Exception e) {
				dr.switchTo().parentFrame();
			}
		}
	}
}

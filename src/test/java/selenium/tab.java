package selenium;

import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class tab {

public static void main(String args[]) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver","C:\\\\Users\\\\Saravanan\\\\eclipse-workspace\\\\selenium\\\\target\\\\dr\\\\msedgedriver.exe");
		WebDriver dr=new EdgeDriver(); 

		String ur="https://demo.guru99.com/test/web-table-element.php";
		dr.navigate().to(ur);
		dr.manage().window();

		WebElement ta=dr.findElement(By.tagName("table"));
		WebElement tb=ta.findElement(By.tagName("tbody"));
		List<WebElement> tr=tb.findElements(By.tagName("tr"));
		WebElement r=tr.get(3);
		List<WebElement> td=tb.findElements(By.tagName("td"));
		for(int i=0;i<td.size();i++) {
			String v =td.get(i).getText();
		System.out.println(v);
		}
		

}
}

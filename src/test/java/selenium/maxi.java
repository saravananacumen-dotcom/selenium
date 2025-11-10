package selenium;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class maxi {
	
	public static void main(String args[]) {
		System.setProperty("webdriver.edge.driver", "C:\\\\Users\\\\Saravanan\\\\eclipse-workspace\\\\selenium\\\\target\\\\dr\\\\msedgedriver.exe");
	
	WebDriver driver= new EdgeDriver();
	driver.get("https://www.google.com/search?q=sasuke+uchiha&client=firefox-b-d&sca_esv=1b51b421767d5001&udm=2&ei=Frr4aI-PLPaRnesPj4K8uAY&oq=sasuke+&gs_lp=Egtnd3Mtd2l6LWltZyIHc2FzdWtlICoCCAAyCBAAGIAEGLEDMggQABiABBixAzIIEAAYgAQYsQMyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAEMgUQABiABDIFEAAYgAQyCBAAGIAEGLEDSMRLUO0CWPA8cAh4AJABA5gBlAegAbUrqgELMC43LjQuMy42LTO4AQPIAQD4AQGYAhSgAp0aqAIAwgINEAAYgAQYsQMYQxiKBcICBhAAGAcYHsICChAAGIAEGEMYigXCAg4QABiABBixAxiDARiKBcICCxAAGIAEGLEDGIMBmAMGiAYBkgcHNi42LjQuNKAHg1ayBwcwLjYuNC40uAeWGcIHBjMtMTUuNcgH6AI&sclient=gws-wiz-img");
driver.manage().window().maximize();
	}

}

package seleniumframework;

import javax.swing.text.html.parser.Element;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class testing extends baseclass{
	
	@Test
	void testing() {
		
		setup("https://www.lets-code.co.in/");
		WebElement signin=element(baseenum.xpath, ("/html/body/nav/div/div/div[2]/div/button"));
		click(signin);
		System.out.println(driver.getTitle());
		}
     @AfterMethod
	void signin() {
		
    	 WebElement username=element(baseenum.id,("identifier-field"));
    	 enter(username, "rajeshtony3108@gmail.com", Keys.ENTER);
    	 WebElement pass=element(baseenum.xpath
    			 , ("/html/body/div[1]/div/div/div/div/div[1]/div[2]/form/div/div/div[1]/div[2]/input"));
    	 enter(pass,"rajeshtony3108",Keys.ENTER); 
	}
     
     @Override
    public void quit() {
    	// TODO Auto-generated method stub
    	super.quit();
    }
     
	}

	
	



	
	



package seleniumframework;

import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.bytebuddy.asm.Advice.Return;

public class baseclass implements basemethod {
    long timeout=25;
	long maxwaittime=15;   
    
    
    
	RemoteWebDriver driver=null;
    WebDriverWait wait=null;
	
	
	public void setup(String url) {
		
	  driver=new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
	  driver.get(url);
	   wait=new WebDriverWait(driver, Duration.ofSeconds(maxwaittime));
	}

	
	public void setup(browser broswername, String url) {
	     switch (broswername) {
		case CHROME:
			driver=new ChromeDriver();
			break;
		case EDGE:
			driver=new EdgeDriver();
			break;

		default:
			System.out.println("broswer is not defined");
			break;
		}	
	      driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
		  driver.get(url);
		  wait=new WebDriverWait(driver, Duration.ofSeconds(maxwaittime));
	}

	
	public void close() {
		
		driver.close();
		
	}

	
	public void quit() {
		driver.quit();
		
	}

	
	public WebElement element(baseenum type , String value) {
		  switch (type) {
		case id:
			return driver.findElement(By.id(value));
			
		case xpath:
			return driver.findElement(By.xpath(value));	
			
		case Name:
			return driver.findElement(By.name(value));	
			
		//case linkText:
			//return driver.findElement(By.linkText(value));	
			
		//case partialLinkText:
			//return driver.findElement(By.partialLinkText(value));	
			
		//case "className":
			//return driver.findElement(By.className(value));		
			
		default:
			break;
		}
		return null;
	}

	
	public void switchtowindow(int i) {
		List<String> windows = new ArrayList<>(driver.getWindowHandles());
	    driver.switchTo().window(windows.get(i));
		
	}

	
	public void selectbypostion(WebElement ele, String text) {
		
		Select s = new Select(ele);
	    s.selectByVisibleText(text);
	}

	
	public void selectbyindex(WebElement ele, String index) {
		Select s = new Select(ele);
	    s.selectByVisibleText(index);
		
	}

	
	public void selectbyvalue(WebElement ele, String value) {
		Select s = new Select(ele);
	    s.selectByValue(value);
		
		
	}

	
	public void click(WebElement ele) {

		WebElement element=wait.until(ExpectedConditions.elementToBeClickable(ele));
		element.click();
		
	}

	
	public void type(WebElement ele, String testdata) {
		WebElement element=wait.until(ExpectedConditions.visibilityOf(ele));
		element.clear();
		element.sendKeys(testdata);
		}
		
		public void typedata(WebElement ele , String testData, Keys keys) {
			WebElement element = wait.until(ExpectedConditions.visibilityOf(ele));
			element.clear();
			element.sendKeys(testData, keys);
		
	}

		public void enter(WebElement ele,String testData, Keys keys) {
			WebElement element = wait.until(ExpectedConditions.visibilityOf(ele));
			element.sendKeys(testData,keys);
		}
		
		
	
	public void appendtext(WebElement ele) {
		
		
	}

	
	public String geturl() {
		
		return driver.getCurrentUrl();
	}

	
	public String gettitle() {
		
		return driver.getTitle();
	}

	
	public boolean isdisplayed() {
		
		return false;
	}

	
	public boolean isenabled() {
		
		return false;
	}

	
	public boolean isselected() {
		
		return false;
	}


	@Override
	public void setup(baseenum broswername, String url) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public <string> void type(WebElement ele, string testdata) {
		// TODO Auto-generated method stub
		
	}




	@Override
	public void type(WebElement ele, String testData, Keys keys) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void typedata1(WebElement ele, String testData, Keys keys) {
		// TODO Auto-generated method stub
		
	}


	
	

	
	



		
	}


	

	



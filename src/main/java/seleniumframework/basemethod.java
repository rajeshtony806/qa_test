package seleniumframework;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public interface basemethod{
	

	void setup(String url);
	
	void setup(baseenum broswername,String url);
	
	void close();
	
	void quit();
	
	WebElement element(baseenum type,String value );
	
	void switchtowindow(int i);
	
	void selectbypostion(WebElement ele, String postion);
	
	void selectbyindex(WebElement ele, String index);
	
	void selectbyvalue(WebElement ele, String value);
	
	void click(WebElement ele);
	
	<string> void type(WebElement ele,string testdata);
	
	void type(WebElement ele, String testData, Keys keys);
	
	void appendtext(WebElement ele);
	
	String geturl();
	
	String gettitle();
	
	boolean isdisplayed();
	
	boolean isenabled();
	
	boolean isselected();

	void typedata1(WebElement ele, String testData, Keys keys);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}

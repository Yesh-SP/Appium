package PracApp;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Prc01_03 {
	
public static void main(String[] args) throws MalformedURLException{
		
		UiAutomator2Options options = new UiAutomator2Options();
		
		options.setAutomationName("UiAutomator2");
		options.setPlatformName("Android");
		options.setDeviceName("emulator-5554 ");
		
		options.setAppPackage("com.trouper");
		options.setAppActivity("MainActivity");
		options.setNoReset(true);
		
		URL url= new URL(" http://127.0.0.1:4723/");
		
		AndroidDriver driver= new AndroidDriver(url,options);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		WebElement menu = driver.findElement(By.xpath("//*[@content-desc='Menu']"));
		menu.click();
		
		WebElement dog= driver.findElement(By.xpath("//*[contains(@text,'Dog')]"));
		dog.click();
		
		
		driver.findElement(By.xpath("//*[contains(@text,'Shop All Food')]")).click();
		
		driver.findElement(
			    AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true))"+ ".scrollIntoView(new UiSelector().description(\"Add To Cart\"));"));
		
		
		WebElement AddToCart= driver.findElement(By.xpath("(//*[@content-desc='Add To Cart'])[1]"));
		
		AddToCart.click();
		
		
		//driver.findElements(By.xpath("//*[@class='android.widget.ImageView']")).get(0).click();\
		
		//driver.findElements(AppiumBy.className("android.widget.ImageView")).get(1).click();
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(8)")).click();
		
		
}

}
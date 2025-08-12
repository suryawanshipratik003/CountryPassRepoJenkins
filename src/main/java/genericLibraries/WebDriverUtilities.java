package genericLibraries;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtilities {
	
	public void dropDown(WebElement dropdown,String text) {
		Select s = new Select(dropdown);
		s.selectByVisibleText(text);
	}
   
	
	 public void mouseHover(WebDriver driver,WebElement ele) {
		 Actions a =  new Actions(driver);
		 a.moveToElement(ele).perform();
		 
	 }
	 
	 public void rightClick(WebDriver driver,WebElement ele) {
		 Actions a = new Actions(driver);
		 a.contextClick().perform();
	 }
	 
	 public void doubleClick(WebDriver driver,WebElement ele) {
		 Actions a = new Actions(driver);
		 a.doubleClick().perform();
	 }
	 
	 public void dragnDrop(WebDriver driver,WebElement src,WebElement desc) {
		 Actions a = new Actions(driver);
		 a.dragAndDrop(src,desc);
	 }
	 
	 public void switchFrame(WebDriver driver,int index) {
		 driver.switchTo().frame(index);
	 }
	 
	 public void backToFrame(WebDriver driver) {
		 driver.switchTo().defaultContent();
	 }
	 public void acceptAlert(WebDriver driver) {
		 driver.switchTo().alert().accept();
	 }
	 
	 public void dismissAlert(WebDriver driver) {
		 driver.switchTo().alert().dismiss();
	 }
	 
	 public void scroll(WebDriver driver,WebElement ele) {
		 JavascriptExecutor jse = (JavascriptExecutor)driver;
		 jse.executeScript("arguments[0].scrollIntoView();",ele);
	 }
	 

}

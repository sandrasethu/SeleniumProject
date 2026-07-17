package utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {

	public void dropDownVisibleText(WebElement elementname, String visibletext) {
		Select select = new Select(elementname);
		select.selectByVisibleText(visibletext);
	}

	public void clickUsingJavaScript(WebDriver driver, WebElement element) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}

	public void dropDownByValue(WebElement elementname, String value) {
		Select select = new Select(elementname);
		select.selectByValue(value);

	}

	public void dropDownByValue(WebElement elementname, int index) {
		Select select = new Select(elementname);
		select.selectByIndex(index);

	}

	public void dragAndDrop(WebDriver driver, WebElement source, WebElement target) {
		Actions a = new Actions(driver);
		a.dragAndDrop(source, target).perform();
	}

	public void rightClick(WebDriver driver, WebElement elementname) {
		Actions a = new Actions(driver);
		a.contextClick(elementname).perform();
	}

	public void mouseHover(WebDriver driver, WebElement elementname) {
		Actions a = new Actions(driver);
		a.moveToElement(elementname).perform();

	}

	public void doubleClick(WebDriver driver, WebElement elementname) {
		Actions a = new Actions(driver);
		a.doubleClick(elementname).perform();
	}

	public void click(WebDriver driver, WebElement elementname) {
		Actions a = new Actions(driver);
		a.click(elementname).perform();
	}

	public void inputUsingJavaScript(WebDriver driver, WebElement elementname, String value) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].value='SANDRA';", elementname);
		elementname.sendKeys(value);
	}

	public void pageScroll(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,150)", "");// scrowl down
		js.executeScript("window.scrollBy(0,-150)", "");// scrowl up
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)", "");

	}

}

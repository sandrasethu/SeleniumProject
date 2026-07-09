package utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	
	public void dropDownVisibleText(WebElement elementname,String visibletext)
	{
		Select select = new Select(elementname);
		select.selectByVisibleText(visibletext);
	}
	

    public void clickUsingJavaScript(WebDriver driver, WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }
	
}

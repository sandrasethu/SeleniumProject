package utilities;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebElement;

public class FileUplaodUtility {
	
	public void fileUploadUsingSendKeys(WebElement elementname,String filepath)
	{
		elementname.sendKeys(filepath);
		
	}
	
	public void fileUploadUsingRobotClass(WebElement elementname,String filepath) throws AWTException
	{
		StringSelection obj = new StringSelection("C:\\Users\\LENOVO\\Downloads\\Screenshot 2026-07-06 073916.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(obj,null);
		Robot r = new Robot();
		r.delay(2000);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

}

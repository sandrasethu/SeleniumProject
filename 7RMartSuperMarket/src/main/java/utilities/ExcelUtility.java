package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class ExcelUtility {
	static FileInputStream f;
	static XSSFWorkbook w;
	static XSSFSheet s;
	
	public static String getStringData(int a ,int b,String sheet) throws IOException
	{
		f=new FileInputStream(Constant.TESTDATA);
		w=new XSSFWorkbook(f);
		s=w.getSheet(sheet);
		XSSFRow r = s.getRow(a);
		XSSFCell c = r.getCell(b);
		return c.getStringCellValue();
		
	}
	 /*public static String getCellData(int a, int b, String sheet) throws IOException
	 {
		 f = new FileInputStream(Constant.TESTDATA);
		    w = new XSSFWorkbook(f);
		    s = w.getSheet(sheet);

		    XSSFRow r = s.getRow(a);
		    XSSFCell c = r.getCell(b);

		    return c.getStringCellValue();
	
	 }*/
	public static int getIntegerData(int a,int b,String sheet) throws IOException
	{
		f=new FileInputStream(Constant.TESTDATA);
		w=new XSSFWorkbook(f);
		s=w.getSheet(sheet);
		XSSFRow r = s.getRow(a);
		XSSFCell c = r.getCell(b);
		int x = (int) c.getNumericCellValue();
		return x;
		
	}
	public static double getDoubleData(int row,int cell,String sheet) throws IOException
	{
	    f = new FileInputStream(Constant.TESTDATA);
	    w = new XSSFWorkbook(f);

	    s = w.getSheet(sheet);

	    XSSFRow r = s.getRow(row);
	    XSSFCell c = r.getCell(cell);

	    return c.getNumericCellValue();
	}
	

}

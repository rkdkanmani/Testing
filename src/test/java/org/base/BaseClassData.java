package org.base;
import java.awt.AWTException;
import java.awt.GraphicsDevice;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.AcceptPendingException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.crypto.Data;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class BaseClassData
{
	private static ThreadLocal<WebDriver> tdriver=new ThreadLocal<>();
	
	public static void browserLaunch() {
		WebDriver driver=new ChromeDriver();
		tdriver.set(driver) ;

	}
	public static WebDriver getDriver()
	{
		return tdriver.get();
	}
		
public static void launchurl(String url) {
		
		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
		getDriver().get(url);
		
	}
	
	
	
	public static void send(WebElement r,String i)
	{
	r.sendKeys(i);	

	}


	public static void click(WebElement n) {
		n.click();

	}
	public static void launchUrl(String url) {
        getDriver().manage().window().maximize();
        getDriver().manage().deleteAllCookies();
        getDriver().get(url);
    }
	
	}

	
	//public static void screenshot(String img) throws IOException {
		//TakesScreenshot ts=(TakesScreenshot)driver;
		//File src=ts.getScreenshotAs(OutputType.FILE);
		
		//File des=new File("C:\\Users\\hp\\Documents\\SampleMaven3\\target\\"+img+".jpeg");
		//FileUtils.copyFile(src, des);

	//}

	//public static    String readsingleData(String Workbook,String sheetname,int rowno,int cellno) throws IOException
	//{
		//File f= new File("C:\\Users\\hp\\Documents\\SampleMaven3\\ExternalFiles\\"+Workbook+".xlsx");
		//FileInputStream fin=new FileInputStream(f);
	//Workbook book = new XSSFWorkbook(fin);
	//Sheet sheet=book.getSheet(sheetname);
	//Row row=sheet.getRow(rowno);
	//Cell cell=row.getCell(cellno);
	//int type=cell.getCellType();
	//String value = "";
	//if(type==1)
	//{
		//value=cell.getStringCellValue();
		
	//}
	//else if(DateUtil.isCellDateFormatted(cell))
	//{
		//Date date=cell.getDateCellValue();
		//System.out.println(date);
		//SimpleDateFormat s= new SimpleDateFormat("dd-MM-yyyy");
		//value =s.format(date);
			
		
	//}
	//else
	//{
		//double d=cell.getNumericCellValue();
		//long l=(long)d;
		//value=String.valueOf(l);
	//}
	//return value;
	//}

	
	


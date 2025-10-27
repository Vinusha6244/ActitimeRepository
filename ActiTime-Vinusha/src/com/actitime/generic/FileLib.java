package com.actitime.generic;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileLib {
	public String readPropertyData(String  key) throws IOException
	{
		FileInputStream fis=new FileInputStream("./data/commandata.properties");
		Properties p=new Properties();
		p.load(fis);
		String data=p.getProperty(key);
		return data;	
	}
	public String readExcelData(String  sheetName, int roww, int cell) throws EncryptedDocumentException, IOException, InterruptedException 
	{
		FileInputStream fis=new FileInputStream("./data/actitime_testscript.xlsx");
	
		Workbook wb=WorkbookFactory.create(fis);
		String data=wb.getSheet(sheetName).getRow(roww).getCell(cell).getStringCellValue();
		return data;	
	}
	
	public void writeDataIntoExcel(String  sheetName, int roww, int cell,String value) throws EncryptedDocumentException, IOException 
	{
		FileInputStream fis=new FileInputStream("./data/actitime_testscript.xlsx");
	
		Workbook wb=WorkbookFactory.create(fis);
		wb.getSheet(sheetName).getRow(roww).createCell(cell).setCellValue(value);
		
		FileOutputStream fos=new FileOutputStream("./data/actitime_testscript.xlsx");
		wb.write(fos);
		wb.close();
		
	}
	
}

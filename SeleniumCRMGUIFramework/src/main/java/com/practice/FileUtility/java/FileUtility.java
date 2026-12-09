package com.practice.FileUtility.java;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	//METHOD TO GET DATA FROM PROPERTY FILE 
public String get_Data_from_property_file(String filepath,String key) throws Throwable {
	FileInputStream fis = new FileInputStream(filepath);
	Properties pobj = new Properties();
	pobj.load(fis);
	String value = pobj.getProperty(key);
	return value;
}
//METHOD TO GET DATA FROM EXCEL FILE 
public String get_data_from_excel_file(String filepath,String sheetname,int row1 ,int cell) throws Throwable {
	FileInputStream fis = new FileInputStream(filepath);
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet(sheetname);
	Row row = sh.getRow(row1);
	Cell cel = row.getCell(cell);
	String val = cel.getStringCellValue();
	wb.close();
	return val;
}
///METHOD TO GET THE LASTROW COUNT 
public int get_last_row_count(String filepath,String sheetname) throws Throwable {
	FileInputStream fis = new FileInputStream(filepath);
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh =wb.getSheet(sheetname);
	int rowcount=sh.getLastRowNum();
	
	return rowcount;
}
}

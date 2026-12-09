package practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import java.io.File;
public class get_data_from_excel {
public static void main(String[] args) throws Throwable, IOException {
	FileInputStream fis = new FileInputStream("C:\\\\Users\\\\Lenovo\\\\Desktop\\\\data\\\\eg_1.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet1");
Row r=	sh.getRow(1);
 Cell cel=r.getCell(1);
String data= cel.getStringCellValue();
System.out.println(data);
wb.close();
}
}

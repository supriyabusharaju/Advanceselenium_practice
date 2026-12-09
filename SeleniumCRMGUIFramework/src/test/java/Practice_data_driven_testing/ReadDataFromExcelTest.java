package Practice_data_driven_testing;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelTest{
public static void main(String[] args) throws Throwable,IOException {
	//get location of excel path location and java object of the physical file 
	FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\Desktop\\data\\testscriptdata.xlsx");
	//open workbook in read mode 
    Workbook wb=	WorkbookFactory.create(fis);
	//get the control of the organization sheet 
    Sheet sh = wb.getSheet("org");
    //get the control of the 1st row 
    Row row =sh.getRow(0);
    //get the control of the 2nd cell 
    Cell cel = row.getCell(1);
    String data = cel.getStringCellValue();
    System.out.println(data);
	}
}

package Practice_data_driven_testing;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Write_data_back_to_excel {
public static void main(String[] args) throws Throwable {
	FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\Desktop\\data\\testscriptdata.xlsx");
    Workbook wb = WorkbookFactory.create(fis);
  Sheet sh=wb.getSheet("org");
  Row row=sh.getRow(1);
  Cell cel = row.createCell(5);
  cel.setCellType(CellType.STRING);
  cel.setCellValue("fail");
  System.out.println("'above lines are exccetued ");
  //saving the excel sheet 
  FileOutputStream fos = new FileOutputStream("C:/Users/Lenovo/Desktop/data/testscriptdata.xlsx");
  wb.write(fos);
  wb.close();
  System.out.println("program is excuted completely ");
}
}

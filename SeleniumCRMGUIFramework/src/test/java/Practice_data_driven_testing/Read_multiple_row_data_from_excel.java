package Practice_data_driven_testing;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class Read_multiple_row_data_from_excel {
public static void main(String[] args) throws Throwable, IOException {
FileInputStream fis = new FileInputStream("C:\\\\Users\\\\Lenovo\\\\Desktop\\\\data\\\\ts_1.xlsx");
Workbook wb = WorkbookFactory.create(fis);
Sheet sh = wb.getSheet("Sheet1");
int row_count = sh.getLastRowNum();
for(int i =1;i<=row_count;i++) {

Row r=sh.getRow(i);
	String column_1_data = r.getCell(0).toString();
	String column_2_data = r.getCell(1).toString();
	System.out.println(column_1_data +"\t" + column_2_data);
}
	
	
	wb.close();
	
}
}

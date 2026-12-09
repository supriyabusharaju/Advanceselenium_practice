package practice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import java.util.Scanner;
public class write_data_back_to_excel {
public static void main(String[] args) throws Throwable {
	Scanner sc= new Scanner(System.in);
	FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\Desktop\\data\\eg_1.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh =wb.getSheet("Sheet1");
	int row_last_count =sh.getLastRowNum();
	for(int i=0;i<=row_last_count;i++) {
		Row row=sh.getRow(i);
		int cell_last_count= row.getLastCellNum();
		System.out.println(cell_last_count);
		for(int j=0;j<=cell_last_count;j++) {
			Cell cel=row.getCell(j);
			cel.setCellType(CellType.STRING);
			if(cel!=null) {
		  if(j==1) {
				System.out.println("enter cel 1 data ");
				String cell_1 = sc.next();
				 cel.setCellValue(cell_1);
			}
		  if(j==2) {
				System.out.println("enter cel 2 data ");
				String cell_2 = sc.next();
				 cel.setCellValue(cell_2);
			}
		  if(j==3) {
				System.out.println("enter cel 3 data ");
				String cell_3 = sc.next();
				 cel.setCellValue(cell_3);
			}
			}
		 }	
	}
	

 FileOutputStream fos = new FileOutputStream("C:\\Users\\Lenovo\\Desktop\\data\\eg_1.xlsx");
 wb.write(fos);
 wb.close();
}
}

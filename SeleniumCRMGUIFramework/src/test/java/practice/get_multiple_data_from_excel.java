package practice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class get_multiple_data_from_excel {
public static void main(String[] args) throws Throwable {
String expected_name = "priya";
	String name="";
	String data1="";
	String data2="";
	String data3="";
FileInputStream fis = new FileInputStream("C:\\\\Users\\\\Lenovo\\\\Desktop\\\\data\\\\eg_1.xlsx");
Workbook wb = WorkbookFactory.create(fis);
Sheet sh =wb.getSheet("Sheet1");
int row_count =sh.getLastRowNum();
for(int i =0;i<=row_count;i++) {
name = sh.getRow(i).getCell(0).toString();
System.out.println("Checking name: " + name);
	if(name.equals(expected_name)) {
		data1 = sh.getRow(i).getCell(0).toString();
		data2 = sh.getRow(i).getCell(1).toString();
		data3 = sh.getRow(i).getCell(2).toString();
System.out.println(data1+"\t"+data2+"\t"+data3);
	}
}
wb.close();

}
}

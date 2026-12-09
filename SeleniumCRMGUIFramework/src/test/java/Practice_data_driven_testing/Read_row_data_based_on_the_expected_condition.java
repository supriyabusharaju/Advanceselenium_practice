package Practice_data_driven_testing;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Read_row_data_based_on_the_expected_condition {
public static void main(String[] args) throws Throwable {
	String data_1="";
	String data_2="";
	String data_3="";
	String data_4="";
	String expected_data = "tc_02";
	//get location of excel path location and java object of the physical file 
		FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\Desktop\\data\\testscriptdata.xlsx");
		//open workbook in read mode 
	    Workbook wb=	WorkbookFactory.create(fis);
		//get the control of the organization sheet 
	    Sheet sh = wb.getSheet("org");
	    int row_count = sh.getLastRowNum();
	    System.out.println(row_count);
	    for(int i=0;i<=row_count;i++) {
	    	String data="";
	    	try {
	    		data= sh.getRow(i).getCell(0).toString();
	    		if(data.equals(expected_data)) {
	    			data_1= sh.getRow(i).getCell(1).toString();
	    			data_2= sh.getRow(i).getCell(2).toString();
	    			data_3= sh.getRow(i).getCell(3).toString();
	    			data_4= sh.getRow(i).getCell(4).toString();
	    		}
	    	}
	    	catch(Exception e){} }
	    	System.out.println(data_1);
	    	System.out.println(data_2);
	    	System.out.println(data_3);
	    	System.out.println(data_4);
	    
}
}

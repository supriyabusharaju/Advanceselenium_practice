package Practice_data_driven_testing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class Woring_on_jdbc_1 {
public static void main(String[] args) throws Throwable {
	//STEP-1 LOAD THE DATABASE
		Driver driver_ref = new Driver();
		DriverManager.registerDriver(driver_ref);
		
		//STEP-2 CONNECT TO THE DATABASE 
		Connection conn=DriverManager.getConnection("jdbc:MySQL://Localhost:3306/world", "root","root");
		System.out.println("done");
		
		//STEP-3 CREATE SQL STATMENT
	     Statement stat=	conn.createStatement();
	     
		//STEP-4 EXCUTE SELECT QUERY AND GET RESULT 
		 int result =stat.executeUpdate("sqlQuery");
		 System.out.println(result);
		 
		 //STEP-5 CLOSE THE CONNECTION 
		 conn.close();
		 
		
		
}
}

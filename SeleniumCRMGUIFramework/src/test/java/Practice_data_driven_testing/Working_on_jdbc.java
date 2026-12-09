package Practice_data_driven_testing;
//PROGRAM TO EXECUTE SELECT QUERY 

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;

import com.mysql.jdbc.Driver;
public class Working_on_jdbc {
public static void main(String[] args) throws Throwable {
	String expected_city_name="Gaza";
	Boolean flag =false;
	Connection conn=null;
	try {
	//STEP-1 LOAD THE DATABASE
	Driver driver_ref = new Driver();
	DriverManager.registerDriver(driver_ref);
	
	//STEP-2 CONNECT TO THE DATABASE 
 conn=DriverManager.getConnection("jdbc:MySQL://Localhost:3306/world", "root","root");
	System.out.println("done");
	
	//STEP-3 CREATE SQL STATMENT
     Statement stat=	conn.createStatement();
     
	//STEP-4 EXCUTE SELECT QUERY AND GET RESULT 
	 ResultSet result =  stat.executeQuery("SELECT * FROM city");
	 //TO ITERATE 
	
	 while(result.next()) {
		 String  acutal_city_name=result.getString(2);
		 if(expected_city_name.equals(acutal_city_name)) {
			flag=true;
			 System.out.println(expected_city_name+ " is available");
		 }
		 if(flag=false)
			 System.out.println(expected_city_name+"  is not available ");
		//Assert.fail();
			 
	 }
	}
	catch(Exception e) {
		System.out.println("exceptin is handled ");
	}
	 //STEP-5 CLOSE THE CONNECTION 
	finally {
	 conn.close();
	 System.out.println("close the connection ");
	}
	
	
}
}

package com.practice.DataBaseUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class Data_base_utility {
	Statement stat;
	Connection conn;
public void connect_to_data_base(String url,String usn,String pwd) throws Throwable {
	Driver driver = new Driver();
	DriverManager.registerDriver(driver);
	conn = DriverManager.getConnection(url,usn,pwd);
	
}
public ResultSet get_data_from_database(String query) throws Throwable {
	stat= conn.createStatement();
	ResultSet result = stat.executeQuery(query);
	return result;
}

}

package com.CRUD_Opearations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MysqlDml_Commands {
	
	public static void main(String[] args) throws SQLException {
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/automationtesting", "root", "root");
		
		Statement stmt = conn.createStatement();
		 
		String s = "INSERT INTO employee_details "
		        + "(first_name, last_name, phone_no, email_id, company) VALUES "
		        + "('aman', 'rai', '6573957399', 'rai@example.com', 'infosys'),"
		        + "('ram', 'kumar', '6793573999', 'ram@gmail.com', 'infosys'),"
		        + "('ayush', 'sharma', '9749923021', 'ayush@gmail.com', 'amazon'),"
		        + "('ranjan', 'rai', '6573957399', 'ranjan@example.com', 'google'),"
		        + "('samyak', 's', '6573957399', 'samyak@example.com', 'deloitte');";
		
		stmt.execute(s);
		conn.close();
		System.out.println("Statement excuted : Inserted value Sucessfully");
	
		
	}
}

package com.coforge.MySql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class OrderBy {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER="root";
	static final String PASS ="root";
	static final String QUERY= "SELECT ename FROM EMP ORDER BY ename";





	public static void main(String[] args) throws SQLException {
	
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
				Statement stmt = conn.createStatement();
			 ResultSet rs = stmt.executeQuery(QUERY);){
		while (rs.next()) {
			System.out.println("orderby name: " + rs.getString("ename"));
			
			
		}
	}
		

	}

}

package com.CRUD_Opearations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DMl_Update_Commands {
	public static void main(String[] args) throws Exception {
		
		Connection con = DriverManager.getConnection("jdbc:mysql://127.0.1.3306/seleniumtestdata","root","raghuBN@123");
		
		Statement stmt = con.createStatement();
		String s = "update book_detl Set author = 'Testing' where author = 'RaguChaithu'";
		stmt.execute(s);
		con.close();
		System.out.println("Statement is Exceuted: Value Updated Sucessfully");
		
		
	}
}

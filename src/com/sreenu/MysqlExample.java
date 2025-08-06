package com.sreenu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MysqlExample {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");

		
		 Connection cn = DriverManager
				 .getConnection("jdbc:mysql://localhost:3306/players"
				 		+ "","root","Susmitha@123");
		 
		 System.out.println("Creation Connection");
		 
	}

}

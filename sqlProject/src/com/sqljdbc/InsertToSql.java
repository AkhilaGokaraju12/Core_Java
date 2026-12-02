package com.sqljdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertToSql {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		/// 1.Loading the Driver

		Class.forName("com.mysql.cj.jdbc.Driver");//for this we do some install mysql-connector
		System.out.println("Driver class loaded successfully");
		
		/// 2.Establish the connection
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch61","root","root");
		System.out.println("database connection successfully created");
		
		///3.create a statement
	Statement stmt=con.createStatement();
	int n=stmt.executeUpdate("insert into course values(234,'gani',9,20000),(196,'chai',7,12223)");
if(n>0) {
	System.out.println(n+"inserted");
}
	
	}

}

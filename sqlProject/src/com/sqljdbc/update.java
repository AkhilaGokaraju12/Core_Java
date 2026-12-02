package com.sqljdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class update {

	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");//for this we do some install mysql-connector
		System.out.println("Driver class loaded successfully");
		
		/// 2.Establish the connection
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch61","root","root");
		System.out.println("database connection successfully created");
		///	int n=stmt.executeUpdate("insert into course values(39,'gani',9,20000),(56,'chai',7,12223)");
		PreparedStatement smst=con.prepareStatement("update course set duration=? where duration=?");
		smst.setInt(1,6);
		smst.setInt(2,3);
		int n=smst.executeUpdate();
		if(n>0) {
			System.out.println("updated succesfully");
		}
		
	}

}

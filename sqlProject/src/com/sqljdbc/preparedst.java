package com.sqljdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class preparedst {

	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");//for this we do some install mysql-connector
		System.out.println("Driver class loaded successfully");
		
		/// 2.Establish the connection
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch61","root","root");
		System.out.println("database connection successfully created");
		///	int n=stmt.executeUpdate("insert into course values(39,'gani',9,20000),(56,'chai',7,12223)");
		PreparedStatement smst=con.prepareStatement("insert into course values(?,?,?,?)");
		smst.setInt(1,111);
		smst.setString(2,"ok");
		smst.setInt(3,6);
		smst.setInt(4,2222);
		int n=smst.executeUpdate();
		if(n>0) {
			System.out.println(n+"row inserted");
		}
	
	}

}

//smst.setInt(1,103);
//smst.setString(2,"ok");
//smst.setInt(3,6);
//smst.setInt(4,2222);
//smst.addBatch();
//smst.setInt(1,104);
//smst.setString(2,"ok");
//smst.setInt(3,6);
//smst.setInt(4,2222);
//smst.addBatch();
//int[] n=smst.executeBatch();
//int c=0;
//for(int i=1;i<=n.length;i++) {
//
//	System.out.println(i+"row inserted");
//}

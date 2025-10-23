package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectAllRows {
	static final String driver_name="com.mysql.cj.jdbc.Driver";
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_Url, userName, password);
				Statement statement=connection.createStatement()){
		String selectQuery="select *from Employee";	
		ResultSet rs=statement.executeQuery(selectQuery);
		System.out.println("ENo\tEName\tESal\tEAddress");
		System.out.println("=====================================");
		while(rs.next()) {
			int ENo=rs.getInt(1);
			String EName=rs.getString(2);
			double ESal=rs.getDouble(3);
			String EAddress=rs.getString(4);
			System.out.println(ENo+"\t"+EName+"\t"+ESal+"\t"+EAddress);
		}
		}catch(SQLException e) {
			e.printStackTrace();
		}


	}

}

package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DropTableExample {
	static final String driver_name="com.mysql.cj.jdbc.Driver";
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbc_Url,userName,password);
				Statement statement=connection.createStatement()){
			String sql="drop table if exists Employee";
			statement.executeUpdate(sql);
			System.out.println("Table Deleted Successfully....");
		}catch(SQLException e) {
			e.printStackTrace();
		}
		

	}

}

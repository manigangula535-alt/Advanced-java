package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
	static final String driver_name="com.mysql.cj.jdbc.Driver";
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		Connection connection=null;
		Statement statement=null;
		//steps to prepare jdbc application
		try {
			//1. load and register the driver
			Class.forName(driver_name);
			//2. Establish connection to database.
			connection=DriverManager.getConnection(jdbc_Url,userName,password);
			//3. create statement object
			statement=connection.createStatement();
		
			String sqlQuery="create table if not exists Employee("
					+"ENO int auto_increment primary key,"
						+"ENAME varchar(100),"
							+"ESAL decimal(10,2),"
								+"EADDR varchar(50)" + ")";
			//4. send our sql query to the database.
			statement.execute(sqlQuery);
			System.out.println("Table Created Successfully");
			
			
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
			
		}catch(SQLException e) {
			e.printStackTrace();
			
		}
		finally {
			if(statement!=null) {
				try {
					statement.close();
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
			if(connection!=null) {
				try {
					connection.close();
					
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
		}
		

	}

}

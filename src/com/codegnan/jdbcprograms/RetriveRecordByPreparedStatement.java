package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RetriveRecordByPreparedStatement {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		String sqlQuery="select*from employee where eno=?";
		try(Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);
				PreparedStatement pst=connection.prepareStatement(sqlQuery)) {
			pst.setInt(1, 111);
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
				System.out.println("Employee details");
				System.out.println("Employee Number:"+rs.getInt(1));
				System.out.println("Employee Name:"+rs.getString(2));
				System.out.println("Employee Salary:"+rs.getDouble(3));
				System.out.println("Employee Address:"+rs.getString(4));
				
			}else {
				System.out.println("no record found for employee number 111");
			}
			
			
			
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}

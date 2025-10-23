package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertTableRecords {
	static final String driver_name="com.mysql.cj.jdbc.Driver";
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbc_Url,userName,password);
				Statement statement=connection.createStatement()){
			Scanner scanner=new Scanner(System.in);
			System.out.println("Enter number of records to insert: ");
			int numberofRecords=scanner.nextInt();			
			for(int i=0;i<=numberofRecords;i++){
				System.out.println("Enter details of Record: "+(i+1));
			System.out.println("enter employee number:");
			int eno=scanner.nextInt();
			System.out.println("Enter employee name:");
			String ename=scanner.next();
			System.out.println("Enter employee salary:");
			double esal=scanner.nextDouble();
			System.out.println("Enter employee address:");
			String eaddr=scanner.next();
			
			String insertSql="insert into employee(eno,ename,esal,eaddr)"
					+ "values("+eno+",'"+ename+"',"+esal+",'"+eaddr+"')";
			int rowsAffected=statement.executeUpdate(insertSql);
			if(rowsAffected==1) {
				System.out.println("Record "+(i+1)+" Inserted Successfully....");
				//System.out.println("Record inserted successfully");
			}else {
				System.out.println("Failed to insert record");
			}
			}
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
			
		
		

	}

}

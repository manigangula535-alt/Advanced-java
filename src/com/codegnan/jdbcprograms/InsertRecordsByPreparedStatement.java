package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertRecordsByPreparedStatement {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs30_32";
    static final String userName = "root";
    static final String password = "root";


	public static void main(String[] args) {
		  String sqlQuery = "INSERT INTO employee (ENo, EName, ESal, EAddr) VALUES (?, ?, ?, ?)";
	        
	        try (
	            Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
	            PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery);
	            Scanner sc = new Scanner(System.in)
	        ) {
	            // Prompt before reading number of records
	            System.out.print("Enter number of records to insert: ");
	            int numberOfRecords = sc.nextInt();

	            for (int i = 0; i < numberOfRecords; i++) {
	                System.out.println("\n--- Enter details for Employee " + (i + 1) + " ---");

	                System.out.print("Enter Employee Number: ");
	                int ENo = sc.nextInt();

	                System.out.print("Enter Employee Name: ");
	                String EName = sc.next();

	                System.out.print("Enter Employee Salary: ");
	                double ESal = sc.nextDouble();

	                System.out.print("Enter Employee Address: ");
	                String EAddress = sc.next();

	                // Set parameters
	                preparedStatement.setInt(1, ENo);
	                preparedStatement.setString(2, EName);
	                preparedStatement.setDouble(3, ESal);
	                preparedStatement.setString(4, EAddress);

	                int rowsAffected = preparedStatement.executeUpdate();
	                if (rowsAffected == 1) {
	                    System.out.println("Record " + (i + 1) + " inserted successfully!");
	                } else {
	                    System.out.println("Failed to insert record " + (i + 1));
	                }
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
		

	}

}
